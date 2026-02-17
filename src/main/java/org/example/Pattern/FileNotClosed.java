package org.example.Pattern;

// Importing necessary classes from the Spoon library and other utility classes.
import org.example.Util.ModelUtil;
import spoon.reflect.CtModel;
import spoon.reflect.code.*;
import spoon.reflect.declaration.CtMethod;
import spoon.reflect.reference.CtTypeReference;
import spoon.reflect.visitor.filter.TypeFilter;

import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * A custom static analysis rule that checks for empty method clauses in Java source code.
 * It extends Spoon's AbstractPattern to process CtMethod elements in the Abstract Syntax Tree (AST).
 */
public class FileNotClosed extends AbstractPattern {

    // Log message that will be used for the File Not Closed blocks.
    String logMessage = "File Not Closed";

    // The CtModel object that contains the entire abstract syntax tree of the parsed Java code.
    CtModel model;

    // Constructor that takes a ModelUtil object and initializes the CtModel field.
    public FileNotClosed(ModelUtil model){
        this.model = model.getModel(); // Retrieves the CtModel from the ModelUtil.
    }

    // Define the types of files we can open
    final Set<String> FILE_OPEN_TYPES = Set.of(
            "java.io.FileReader",
            "java.io.FileWriter",
            "java.io.FileInputStream",
            "java.io.FileOutputStream",
            "java.io.BufferedReader"
    );

    /**
     * Processes the CtModel to find File Not Closed and add them to the 'elements' list.
     */
    @Override
    public void process() {
        //TODO
        // Get all the try blocks (CtTry) in the CtModel
        List<CtTry> tryBlocks = model.getElements(new TypeFilter<>(CtTry.class));

        // Iterate through each try block found
        for(CtTry t : tryBlocks){
            // Get all constructor calls
            List<CtConstructorCall<?>> constructors =  t.getBody().getElements(new TypeFilter<>(CtConstructorCall.class));

            // Get all constructor types as a string list
            List<String> constructorTypes = constructors.stream().map(CtConstructorCall::getType)
                    .filter(Objects::nonNull).map(CtTypeReference::getQualifiedName).toList();

            // Check if a file open type is in the constructorTypes
            if(constructorTypes.stream().anyMatch(FILE_OPEN_TYPES::contains)){
                // is it tryWithResources
                boolean isTryWithResources = (t instanceof CtTryWithResource) && !((CtTryWithResource) t).getResources().isEmpty();

                // is the opened file closed
                List<CtInvocation<?>> methods = t.getBody().getElements(new TypeFilter<>(CtInvocation.class));
                boolean isClosed = false;

                // Is there a close statement
                for(CtInvocation<?> m : methods){
                    if(m.getExecutable().getSimpleName().equals("close")){
                        isClosed = true;
                    }
                }

                if(!isTryWithResources && !isClosed){
                    // If it ist not try with resources and the file is not closed, log it
                    elements.add(new elementSchema(
                            logMessage,                         // Message indicating the issue.
                            t.getPosition().getFile().getName(), // File name where the incorrect string comparison is located.
                            t.getPosition().getLine(),          // Start line of the binary operator.
                            t.getPosition().getEndLine(),      // End line of the binary operator.
                            t.toString()                       // String representation of the binary operator (or relevant code).
                    ));
                }
            }
        }
    }
}
