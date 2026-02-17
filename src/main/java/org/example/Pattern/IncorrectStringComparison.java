package org.example.Pattern;

// Importing necessary classes from the Spoon library and other utility classes.
import org.example.Util.ModelUtil;
import spoon.reflect.CtModel;
import spoon.reflect.code.*;
import spoon.reflect.visitor.filter.TypeFilter;

import java.util.List;

/**
 * A custom static analysis rule that checks for empty method clauses in Java source code.
 * It extends Spoon's AbstractPattern to process CtMethod elements in the Abstract Syntax Tree (AST).
 */
public class IncorrectStringComparison extends AbstractPattern {

    // Log message that will be used for the Incorrect String Comparison blocks.
    String logMessage = "Incorrect String Comparison";

    // The CtModel object that contains the entire abstract syntax tree of the parsed Java code.
    CtModel model;

    // Constructor that takes a ModelUtil object and initializes the CtModel field.
    public IncorrectStringComparison(ModelUtil model){
        this.model = model.getModel(); // Retrieves the CtModel from the ModelUtil.
    }

    /**
     * Processes the CtModel to find incorrect string comparison and add them to the 'elements' list.
     */
    @Override
    public void process() {
        //TODO
        // Get all binary operator (CtBinaryOperator) in the CtModel.
        List<CtBinaryOperator> binaryOperators = model.getElements(new TypeFilter<>(CtBinaryOperator.class));

        // Iterate through each binary operator found.
        for (CtBinaryOperator b : binaryOperators) {
            // Check if the operator is "==" or "!=" and if either operand is a string
            if(b.getKind() == BinaryOperatorKind.EQ || b.getKind() == BinaryOperatorKind.NE) {
                // Check if either the left-hand operand or the right-hand operand is of type String
                CtExpression<?> left = b.getLeftHandOperand();
                CtExpression<?> right = b.getRightHandOperand();

                if (isStringExpr(left) || isStringExpr(right)) {
                    // If it is an incorrect string comparison, add it to the 'elements' list
                    elements.add(new elementSchema(
                            logMessage,                         // Message indicating the issue.
                            b.getPosition().getFile().getName(), // File name where the incorrect string comparison is located.
                            b.getPosition().getLine(),          // Start line of the binary operator.
                            b.getPosition().getEndLine(),      // End line of the binary operator.
                            b.toString()                       // String representation of the binary operator (or relevant code).
                    ));
                }
            }
        }
    }

    private boolean isStringExpr(CtExpression<?> expression){
        if(expression == null) return false;

        if(expression.getType() != null){
            return expression.getType().getSimpleName().equals("String");
        }

        if(expression instanceof CtLiteral<?> lit){
            return lit.getValue() instanceof String;
        }

        return false;
    }
}
