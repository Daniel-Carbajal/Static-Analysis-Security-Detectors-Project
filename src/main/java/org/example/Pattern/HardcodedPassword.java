package org.example.Pattern;


import org.eclipse.jdt.core.dom.Assignment;
import org.example.Util.ModelUtil;
import spoon.reflect.CtModel;
import spoon.reflect.code.CtAssignment;
import spoon.reflect.code.CtCatch;
import spoon.reflect.code.CtLiteral;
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
    String logMessage = "Sensitive Data Hard Coded as String literal";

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
        // Get all the catch blocks (CtCatch) in the CtModel.
        List<CtAssignment> catches = model.getElements(new TypeFilter<>(CtAssignment.class));


    }
}
