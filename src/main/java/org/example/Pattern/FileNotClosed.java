package org.example.Pattern;

// Importing necessary classes from the Spoon library and other utility classes.
import org.example.Util.ModelUtil;
import spoon.reflect.CtModel;
import spoon.reflect.code.CtResource;
import spoon.reflect.code.CtTry;
import spoon.reflect.visitor.filter.TypeFilter;

import java.util.List;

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

    /**
     * Processes the CtModel to find File Not Closed and add them to the 'elements' list.
     */
    @Override
    public void process() {
        /**
        //TODO
        // Get all the try blocks (CtTry) in the CtModel
        List<CtTry> tryBlocks = model.getElements(new TypeFilter<>(CtTry.class));

        // Iterate through each try block found
        for (CtTry tryBlock : tryBlocks) {
            // Check if the try block contains a resource that is not closed
            List<CtResource> resources = tryBlock.getResources();
            for (CtResource resource : resources) {
                // Check if the resource is an instance of a file and if it is not closed
                if (resource.getType().getSimpleName().equals("File") && !isClosed(resource)) {
                    // If the file is not closed, add it to the 'elements' list
                    elements.add(new elementSchema(
                            logMessage,                         // Message indicating the issue.
                            tryBlock.getPosition().getFile().getName(), // File name where the file not closed is located.
                            tryBlock.getPosition().getLine(),          // Start line of the try block.
                            tryBlock.getPosition().getEndLine(),      // End line of the try block.
                            tryBlock.toString()                       // String representation of the try block (or relevant code).
                    ));
                }
            }
        }*/
    }
}
