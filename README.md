[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/RPWZOM_h)
<h1>Assignment 3 Write Up</h1>

<h2>Description</h2>
<h5>🛡 My Contribution</h5>
<p>
This project was completed as part of a static analysis assignment using the Spoon AST framework for Java.
The base analysis framework and infrastructure were provided.
The code I personally designed and implemented includes:</p>
<ul>
    <li>All detectors in the Pattern/ directory (Excluding AbstractPattern.java, EmptyMethod.java, and EmptyCatch.java)</li>
    <li>The logic in main.java to register and execute my detectors</li>
    <li>Two original, security-focused detection rules in Pattern/ directory (Hardcoded Passwords and Insecure Hash)</li>
</ul>

<h3>Security-Focused Static Analysis Rules I Designed</h3>
<h4>1️⃣<a href="https://github.com/Daniel-Carbajal/Static-Analysis-Security-Detectors/blob/main/src/main/java/org/example/Pattern/HardcodedPassword.java">Hardcoded Credential / Secret Detector</a></h4>
<strong>Purpose:</strong>
<p>Detects hardcoded sensitive values (e.g., API keys, passwords, tokens) embedded directly in source code.</p>
<strong>Why this matters?:</strong>
<p>Hardcoded secrets</p>
<ul>
    <li>Can be extracted directly from source code</li>
    <li>increased risk of credential leakage</li>
    <li>Violates secure configuration best practices (OWASP)</li>
</ul>

<h4>2️⃣<a href="https://github.com/Daniel-Carbajal/Static-Analysis-Security-Detectors/blob/main/src/main/java/org/example/Pattern/InsecureHash.java">Weak or Insecure Hash Algorithm Use</a></h4>
<strong>Purpose:</strong>
<p>Identifies usage of cryptographically broken or weak hashing algorithms such as MD5 and SHA-1</p>
<strong>Why this matters?:</strong>
<p>Weak hash algorithms</p>
<ul>
    <li>Are vulnerable to collision attacks</li>
    <li>Can enable password cracking</li>
    <li>Are explicitly discouraged by modern security standards (e.g., OWASP, NIST)</li>
</ul>

<h2>Summary</h2>
<p>From running these detectors on real-repositories to evaulate real-world impact, findings revealed:</p>
<ul>
    <li>instances of hardcoded values in source file</li>
    <li>uses of deprecated hash algorithms</li>
    <li>potential further vulnerabilities as results of these</li>
</ul>
<strong>What the findings mean?</strong>
<p>These findings (in full below) demonstrate how static analysis can proactively identify security risks and that developers often unintentionally introduce insecure patterns.</p>
<p>💡This assignment demonstrates the ability to: </p>
<ul>
    <li>Think defensively about insecure coding practices</li>
    <li>Translate security policies into automated detection logic</li>
    <li>Perform static code analysis on real-world codebases</li>
    <li>Contribute to secure development processes</li>
</ul>

<h2>📊Rules and Findings in <a href="https://github.com/WebGoat/WebGoat">WebGoat</a></h2>
<ol>
    <li><h3><a href="https://github.com/Daniel-Carbajal/Static-Analysis-Security-Detectors/blob/main/src/main/java/org/example/Pattern/AlwaysTrue.java">Always True</a></h3>
        <ul>
            <li>Rule: Checks for conditions that always equal true</li>
            <li>Spoon AST Nodes: CtIf</li>
            <li>Findings: 
                <ol>
                    <li>Not Detected in WebGoat</li>
                    <li>Not Detected in WebGoat</li>
                </ol></li>
    </ul></li>
    <li><h3><a href="https://github.com/Daniel-Carbajal/Static-Analysis-Security-Detectors/blob/main/src/main/java/org/example/Pattern/DivisionByZero.java">Division By Zero</a></h3><ul>
            <li>Rule: Checks for operations that divide by a value of 0</li>
            <li>Spoon AST Nodes: CtBinaryOperator, CtExpression</li>
            <li>Findings: <ol>
                    <li>Not Detected in WebGoat</li>
                    <li>Not Detected in WebGoat</li>
                </ol></li>
    </ul></li>
    <li><h3>EmptyCatch</h3><ul>
            <li>Rule: Checks for empty catch blocks in try/catch statements</li>
            <li>Spoon AST Nodes: CtCatch</li>
            <li>Findings: <ol>
                    <li><a href="https://github.com/WebGoat/WebGoat/blob/main/src/main/java/org/owasp/webgoat/lessons/passwordreset/ResetLinkAssignmentForgotPassword.java">True Positive [93:95]</a>: Catch block only contains a comment that says "Dont care"</li>
                    <li><a href="https://github.com/WebGoat/WebGoat/blob/main/src/main/java/org/owasp/webgoat/lessons/sqlinjection/introduction/SqlInjectionLesson5.java">True Positive [48:50]</a>: Another comment in catch black with no handling that says "user already exists, continue"</li>
                </ol></li>
    </ul></li>
    <li><h3>EmptyMethod</h3><ul>
            <li>Rule: Checks for empty method blocks</li>
            <li>Spoon AST Nodes: CtMethod, CtBlock</li>
            <li>Findings: <ol>
                    <li><a href="https://github.com/WebGoat/WebGoat/blob/main/src/main/java/org/owasp/webgoat/lessons/insecurelogin/InsecureLoginTask.java"> True Positive [29:31]</a>: The empty method is in a class responsible for login processing, so it should have some sort of authentication/login logic; it is missing functionality.</li>
                    <li><a href="https://github.com/WebGoat/WebGoat/blob/main/src/test/java/org/owasp/webgoat/lessons/challenges/Assignment1Test.java"> False Positive [23:23]</a>: This is a before each meant to set up the testing environment before each test. Empty methods in test code could be placeholders, and does not necessarily mean the production code raises any functionality issues.</li>
                </ol></li>
    </ul></li>
    <li><h3><a href="https://github.com/Daniel-Carbajal/Static-Analysis-Security-Detectors/blob/main/src/main/java/org/example/Pattern/FileNotClosed.java">FileNotClosed</a></h3><ul>
            <li>Rule: Checks for files that have been opened, and not closed (resource leak)</li>
            <li>Spoon AST Nodes: CtTry, CtConstructorCall, CtInvocation</li>
            <li>Findings: <ol>
                    <li><a href="https://github.com/WebGoat/WebGoat/blob/main/src/main/java/org/owasp/webgoat/lessons/clientsidefiltering/Salaries.java"> True Positive [46:52]</a>: In the try block, a FileOutputStream opens a new file, which does not use a try with resources, and it is never closed in the try block or a finnally block.</li>
                    <li><a href="https://github.com/WebGoat/WebGoat/blob/main/src/main/java/org/dummy/insecure/framework/VulnerableTaskHolder.java"> True Positive [66:75]</a>: The try block opens a new BufferedReader, also without try with resources, closing it in the try block, or closing it in a finnally block.</li>
                </ol></li>
    </ul></li>
    <li><h3><a href="https://github.com/Daniel-Carbajal/Static-Analysis-Security-Detectors/blob/main/src/main/java/org/example/Pattern/HardcodedPassword.java">Hardcoded Password</a> | From SonarQube Security-Related Rules</h3><ul>
            <li>Rule: Checks for sensitive variables/data being hardcoded as String literals</li>
            <li>Spoon AST Nodes: CtAssignment, CtVariableWrite, CtFieldWrite, CtLiteral</li>
            <li>Findings: <ol>
                    <li><a href="https://github.com/WebGoat/WebGoat/blob/main/src/test/java/org/owasp/webgoat/lessons/spoofcookie/SpoofCookieAssignmentTest.java"> False Positive [53:53]</a>: In a test, a string literal assigned to these types of values is normal and expected. It is being used to verify security behavior of the production code. This detection does not affect the production codes behavior. </li>
                    <li><a href="https://github.com/WebGoat/WebGoat/blob/main/src/main/java/org/owasp/webgoat/lessons/sqlinjection/advanced/SqlInjectionLesson6b.java"> True Positive [42:42]</a>: In this line, the password variable is explicitly assigned the value "dave" as a String literal. This is a security vulnerability. If access to source code is acquired, this password can be found.</li>
                </ol></li>
    </ul></li>
    <li><h3><a href="https://github.com/Daniel-Carbajal/Static-Analysis-Security-Detectors/blob/main/src/main/java/org/example/Pattern/IncorrectStringComparison.java">Incorrect String Comparison</a></h3><ul>
            <li>Rule: Checks for String comparisons that incorrectly use "==" or "!="</li>
            <li>Spoon AST Nodes: CtBinaryOperator,CtExpression, CtLiteral</li>
            <li>Findings: <ol>
                    <li><a href="https://github.com/WebGoat/WebGoat/blob/main/src/it/java/org/owasp/webgoat/playwright/webgoat/helpers/Authentication.java"> False Positive [27:27]</a>: It is typical to compare strings with null using "==" or "!=" in java. In this case a string variable is being used to check if it is not null.</li>
                    <li><a href="https://github.com/WebGoat/WebGoat/blob/main/src/main/java/org/owasp/webgoat/lessons/cryptography/SecureDefaultsAssignment.java"> False Positive [32:33]</a>: Similiar to the previous case, these two lines both are regulating inputs to make sure the strings are not null. It is typical to use "==" or "!=" for this.</li>
                </ol></li>
    </ul></li>
    <li><h3><a href="https://github.com/Daniel-Carbajal/Static-Analysis-Security-Detectors/blob/main/src/main/java/org/example/Pattern/InsecureHash.java">Insecure Hash</a> | From SonarQube Security-Related Rules</h3><ul>
            <li>Rule: Checks for use of cracked/insecure hash algorithms</li>
            <li>Spoon AST Nodes: CtInvocation, CtExpression, CtLiteral</li>
            <li>Findings: <ol>
                    <li><a href="https://github.com/WebGoat/WebGoat/blob/main/src/main/java/org/owasp/webgoat/lessons/cryptography/HashingAssignment.java"> True Positive [39:39]</a>: The hashing MessageDigest object getInstance of MD5. This is an already cryptographically cracked hashing algorithm which is used in this programs production code. MD5 and SHA-1 are deprecated methods than should not be used for security-sensitive hashing. </li>
                    <li>Not Detected in WebGoat</li>
                </ol></li>
    </ul></li>
</ol>
