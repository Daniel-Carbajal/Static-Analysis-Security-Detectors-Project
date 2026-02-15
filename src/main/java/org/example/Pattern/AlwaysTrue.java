package org.example.Pattern;

// Importing necessary classes from the Spoon library and other utility classes.
import org.example.Util.ModelUtil;
import spoon.reflect.CtModel;
import spoon.reflect.code.CtIf;
import spoon.reflect.declaration.CtMethod;
import spoon.reflect.visitor.filter.TypeFilter;

import java.util.List;

/**
 * A custom static analysis rule that checks for empty method clauses in Java source code.
 * It extends Spoon's AbstractPattern to process CtMethod elements in the Abstract Syntax Tree (AST).
 */
public class AlwaysTrue extends AbstractPattern {

    // Log message that will be used for the Division By Zero blocks.
    String logMessage = "Always Evaluate to TrueAlways Evaluate to True";

    // The CtModel object that contains the entire abstract syntax tree of the parsed Java code.
    CtModel model;

    // Constructor that takes a ModelUtil object and initializes the CtModel field.
    public AlwaysTrue(ModelUtil model){
        this.model = model.getModel(); // Retrieves the CtModel from the ModelUtil.
    }

    /**
     * Processes the CtModel to find always evalutes to true and add them to the 'elements' list.
     */
    @Override
    public void process() {
        //TODO
        // Get all the if blocks (CtIf) in the CtModel.
        List<CtIf> ifBlocks = model.getElements(new TypeFilter<>(CtIf.class));

        // Iterate through each if block found.
        for (CtIf ifBlock : ifBlocks) {
            // Check if the condition of the if block is always true (i.e., "true").
            if (ifBlock.getCondition().toString().equals("true")) {
                // If the condition is always true, add it to the 'elements' list.
                elements.add(new elementSchema(
                        logMessage,                         // Message indicating the issue.
                        ifBlock.getPosition().getFile().getName(), // File name where the always true condition is located.
                        ifBlock.getPosition().getLine(),          // Start line of the if block.
                        ifBlock.getPosition().getEndLine(),      // End line of the if block.
                        ifBlock.toString()                       // String representation of the if block (or relevant code).
                ));
            }
        }
    }
}
