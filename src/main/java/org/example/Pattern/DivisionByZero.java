package org.example.Pattern;

// Importing necessary classes from the Spoon library and other utility classes.
import org.example.Util.ModelUtil;
import spoon.reflect.CtModel;
import spoon.reflect.code.*;
import spoon.reflect.declaration.CtMethod;
import spoon.reflect.declaration.CtVariable;
import spoon.reflect.reference.CtVariableReference;
import spoon.reflect.visitor.filter.TypeFilter;

import java.util.List;

/**
 * A custom static analysis rule that checks for empty method clauses in Java source code.
 * It extends Spoon's AbstractPattern to process CtMethod elements in the Abstract Syntax Tree (AST).
 */
public class DivisionByZero extends AbstractPattern {

    // Log message that will be used for the Division By Zero blocks.
    String logMessage = "Division By Zero";

    // The CtModel object that contains the entire abstract syntax tree of the parsed Java code.
    CtModel model;

    // Constructor that takes a ModelUtil object and initializes the CtModel field.
    public DivisionByZero(ModelUtil model){
        this.model = model.getModel(); // Retrieves the CtModel from the ModelUtil.
    }

    /**
     * Processes the CtModel to find Division By Zero and add them to the 'elements' list.
     */
    @Override
    public void process() {
        //TODO
        // Get all the division operations (CtBinaryOperator) in the CtModel.
        List<CtBinaryOperator<?>> divisions = model.getElements(new TypeFilter<>(CtBinaryOperator.class));

        // Iterate through each division operation found
        for (CtBinaryOperator<?> d : divisions){
            // Check if the operator is a division
            if(d.getKind() == BinaryOperatorKind.DIV){
                // Check if the right-hand operand is zero
                CtExpression<?> rhs = d.getRightHandOperand();
                if(isZero(rhs)){
                    // If it is a division by zero, add it to the 'elements' list
                    elements.add(new elementSchema(
                            logMessage,                         // Message indicating the issue.
                            d.getPosition().getFile().getName(), // File name where the division by zero is located.
                            d.getPosition().getLine(),          // Start line of the division operation.
                            d.getPosition().getEndLine(),      // End line of the division operation.
                            d.toString()                       // String representation of the division operation (or relevant code).
                    ));
                }
            }

        }
    }

    private boolean isZero(CtExpression<?> expression){
        // Literal zero case
        if(expression instanceof CtLiteral<?> lit){
            return "0".equals(lit.getValue().toString());
        }

        // Variable zero case
        if(expression instanceof CtVariableRead<?> var){
            CtVariableReference<?> r = var.getVariable();
            CtVariable<?> decl = r.getDeclaration();

            if(decl != null && decl.getDefaultExpression() instanceof CtLiteral<?> lit){
                return "0".equals(lit.getValue().toString());
            }
        }

        return false;
    }
}
