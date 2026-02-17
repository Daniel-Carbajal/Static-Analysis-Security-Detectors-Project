package org.example.Pattern;


import org.eclipse.jdt.core.dom.Assignment;
import org.example.Util.ModelUtil;
import spoon.reflect.CtModel;
import spoon.reflect.code.*;
import spoon.reflect.visitor.filter.TypeFilter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * A custom static analysis rule that checks for hard coded plaintext string literal password assignment
 * Goal: Expose hardcoded credential vulnerabilities in variables named like password/secret/key/token.
 */
public class HardcodedPassword extends AbstractPattern{
    // Log message that will be used for the Division By Zero blocks.
    String logMessage = "Hard Coded Sensitive Data as String literal";

    // The CtModel object that contains the entire abstract syntax tree of the parsed Java code.
    CtModel model;

    // Constructor that takes a ModelUtil object and initializes the CtModel field.
    public HardcodedPassword(ModelUtil model){
        this.model = model.getModel(); // Retrieves the CtModel from the ModelUtil.
    }

    private final List<String> SENSITIVE_DATA =
            new ArrayList<>(Arrays.asList("password", "key", "token","secret"));

    /**
     * Processes the CtModel to find hard coded credential/sensitive data
     */
    @Override
    public void process() {
        // Get all the assignment blocks (CtCatch) in the CtModel.
        List<CtAssignment<?, ?>> assignments = model.getElements(new TypeFilter<>(CtAssignment.class));

        // Iterate all assignment blocks
        for(CtAssignment<?, ?> a : assignments){
            // Check if the lhs(variable) is a local var write or a class field write
            String lhs = null;
            if(a.getAssigned() instanceof CtVariableWrite){
                // if local variable assignment
                lhs = ((CtVariableWrite<?>) a.getAssigned()).getVariable().getSimpleName().toLowerCase();
            } else if (a.getAssigned() instanceof CtFieldWrite){
                // if field variable assignment
                lhs = ((CtFieldWrite<?>) a.getAssigned()).getVariable().getSimpleName().toLowerCase();
            } else {
                continue;
            }

            // is the variable a sensitive name
            boolean isSensitive = SENSITIVE_DATA.stream().anyMatch(lhs::contains);
            if(isSensitive){

                // Check right hand side for hardcoded string literal
                if(a.getAssignment() instanceof CtLiteral){
                    Object val = ((CtLiteral<?>) a.getAssignment()).getValue();

                    if(val instanceof String){
                        String s = (String) val;

                        if(!s.isBlank()){
                            // If the right hand side is a string literal of a sensitive named var, log it
                            elements.add(new elementSchema(
                                    logMessage,                         // Message indicating the issue.
                                    a.getPosition().getFile().getName(), // File name where the incorrect string comparison is located.
                                    a.getPosition().getLine(),          // Start line of the binary operator.
                                    a.getPosition().getEndLine(),      // End line of the binary operator.
                                    a.toString()                       // String representation of the binary operator (or relevant code).
                            ));
                        }
                    }
                }
            }
        }

        // Get all of the local variables
        List<CtLocalVariable<?>> locals = model.getElements(new TypeFilter<>(CtLocalVariable.class));

        // Iterate through local vars
        for(CtLocalVariable<?> var : locals){
            // name for var to normalized lowercase string
            String name = var.getSimpleName().toLowerCase();
            boolean isSensitive = SENSITIVE_DATA.stream().anyMatch(name::contains); // is it a sensitive name

            if(isSensitive){
                // Check if it is a literal
                if(var.getDefaultExpression() instanceof CtLiteral){
                    Object val = ((CtLiteral<?>) var.getDefaultExpression()).getValue();
                    // Check string literal
                    if(val instanceof String s && !s.isBlank()){
                        // If the val is a string literal of a sensitive named var, log it
                        elements.add(new elementSchema(
                                logMessage,                         // Message indicating the issue.
                                var.getPosition().getFile().getName(), // File name where the incorrect string comparison is located.
                                var.getPosition().getLine(),          // Start line of the binary operator.
                                var.getPosition().getEndLine(),      // End line of the binary operator.
                                var.toString()                       // String representation of the binary operator (or relevant code).
                        ));
                    }
                }
            }
        }
    }
}
