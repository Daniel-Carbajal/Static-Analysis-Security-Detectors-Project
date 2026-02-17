package org.example.Pattern;

import org.example.Util.ModelUtil;
import spoon.reflect.CtModel;
import spoon.reflect.code.CtExpression;
import spoon.reflect.code.CtInvocation;
import spoon.reflect.code.CtLiteral;
import spoon.reflect.visitor.filter.TypeFilter;

import java.util.List;

/**
 * A custom static analysis rule that checks for hard coded plaintext string literal password assignment
 * Goal: Expose hardcoded credential vulnerabilities in variables named like password/secret/key/token.
 */
public class InsecureHash extends AbstractPattern{
    // Log message that will be used for the Insecure Hash Algorithms
    String logMessage = "Insecure Hash Algorithm used";

    // The CtModel object that contains the entire abstract syntax tree of the parsed Java code.
    CtModel model;

    // Constructor that takes a ModelUtil object and initializes the CtModel field.
    public InsecureHash(ModelUtil model){
        this.model = model.getModel(); // Retrieves the CtModel from the ModelUtil.
    }

    /**
     * Processes the CtModel to find uses of insecure hash algorithms
     */
    @Override
    public void process() {
        // Get all invocations
        List<CtInvocation<?>> invocations = model.getElements(new TypeFilter<>(CtInvocation.class));

        // Iterate through all invocations
        for(CtInvocation<?> i : invocations){
            // Check if i is getInstance
            if(i.getExecutable().getSimpleName().equals("getInstance")){
                // Get the methods argument (hashing algorithm)
                var args = i.getArguments();
                if(args.isEmpty() || args == null) continue;
                CtExpression<?> first = args.get(0);

                // Check if arg is a String Literal of a bad hash alg
                if(first instanceof CtLiteral<?>){
                    String algorithm = ((CtLiteral<?>) first).getValue().toString();

                    if(algorithm.equals("MD5") || algorithm.equals("SHA-1")){
                        // If the algorithm is one of the cryptographically broken hashing algorithms(MD5 or SHA-1), log it
                        elements.add(new elementSchema(
                                logMessage,                         // Message indicating the issue.
                                i.getPosition().getFile().getName(), // File name where the incorrect string comparison is located.
                                i.getPosition().getLine(),          // Start line of the binary operator.
                                i.getPosition().getEndLine(),      // End line of the binary operator.
                                i.toString()                       // String representation of the binary operator (or relevant code).
                        ));
                    }
                }
            }
        }
    }
}
