
package com.quizarena.database;

import com.quizarena.model.Question;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class QuestionSeeder {

    private static final String[] SUBJECTS = {
            "Software Construction and Development",
            "Java Programming",
            "Software Engineering",
            "Software Testing",
            "Data Structures",
            "Object-Oriented Programming"
    };

    public static void seed() {

        QuestionDAO dao = new QuestionDAO();

        try {
            for (String subject : SUBJECTS) {

                List<Question> questions = createQuestions(subject);

                int added = 0;

                for (Question question : questions) {
                    if (dao.addQuestion(question)) {
                        added++;
                    }
                }

                System.out.println(
                        subject + ": " +
                                dao.getQuestionCount(subject) +
                                " questions total (" + added + " added)."
                );
            }

            System.out.println("Question seeding completed.");

        } catch (SQLException e) {
            System.err.println("Question seeding failed.");
            e.printStackTrace();
        }
    }

    private static List<Question> createQuestions(String subject) {

        List<Question> questions = new ArrayList<>();

        switch (subject) {

            case "Software Construction and Development" -> {
                add(questions, subject,
                        "Which keyword is used to create a class in Java?",
                        "class", "object", "method", "new",
                        "class", "The class keyword declares a Java class.");

                add(questions, subject,
                        "Which collection does not allow duplicate elements?",
                        "ArrayList", "LinkedList", "HashSet", "Vector",
                        "HashSet", "HashSet stores unique elements.");

                add(questions, subject,
                        "What is the main purpose of unit testing?",
                        "Test individual units", "Design databases",
                        "Create interfaces", "Deploy software",
                        "Test individual units", "Unit testing checks individual components.");

                add(questions, subject,
                        "Which approach integrates modules gradually?",
                        "Big Bang", "Incremental", "Random", "Manual",
                        "Incremental", "Incremental integration adds modules progressively.");

                add(questions, subject,
                        "Which keyword prevents variable reassignment?",
                        "static", "final", "public", "void",
                        "final", "A final variable cannot be reassigned.");

                add(questions, subject,
                        "What is recursion?",
                        "A method calling itself", "A database query",
                        "An infinite loop", "A constructor",
                        "A method calling itself", "Recursion solves problems through self-calls.");

                add(questions, subject,
                        "Which keyword implements an interface?",
                        "extends", "implements", "interface", "import",
                        "implements", "Classes use implements to implement interfaces.");

                add(questions, subject,
                        "What does ADT stand for?",
                        "Advanced Data Type", "Abstract Data Type",
                        "Automatic Data Tool", "Application Design Technique",
                        "Abstract Data Type", "An ADT defines data and its operations.");

                add(questions, subject,
                        "Which method checks logical object equality?",
                        "==", "equals()", "compare()", "toString()",
                        "equals()", "equals() can compare logical equality.");

                add(questions, subject,
                        "Which Java class represents a regular expression pattern?",
                        "Scanner", "Pattern", "ArrayList", "Thread",
                        "Pattern", "Pattern represents a compiled regular expression.");

                add(questions, subject,
                        "What is a thread?",
                        "A lightweight execution unit", "A database table",
                        "A package", "A GUI component",
                        "A lightweight execution unit", "Threads are paths of program execution.");

                add(questions, subject,
                        "What does thread safety mean?",
                        "Runs on one computer", "Correct concurrent access",
                        "Uses no memory", "Avoids methods",
                        "Correct concurrent access", "Thread-safe code handles concurrent access correctly.");

                add(questions, subject,
                        "Which class creates a server socket?",
                        "Socket", "ServerSocket", "Scanner", "JFrame",
                        "ServerSocket", "ServerSocket listens for client connections.");

                add(questions, subject,
                        "Which Swing class represents a window?",
                        "JButton", "JLabel", "JFrame", "JTextField",
                        "JFrame", "JFrame provides a window.");

                add(questions, subject,
                        "What does Git manage?",
                        "Source code versions", "Images",
                        "Databases", "Computer hardware",
                        "Source code versions", "Git is a version control system.");

                add(questions, subject,
                        "What is static checking?",
                        "Checking code without executing it",
                        "Running a program", "Deleting errors",
                        "Testing hardware",
                        "Checking code without executing it",
                        "Static checking detects issues before program execution.");

                add(questions, subject,
                        "What is an abstraction function?",
                        "Maps a representation to an abstract value",
                        "Starts a thread", "Creates a database",
                        "Compiles Java",
                        "Maps a representation to an abstract value",
                        "It explains the abstract meaning of an implementation.");

                add(questions, subject,
                        "What is a representation invariant?",
                        "A condition that valid internal states must satisfy",
                        "A GUI design", "A loop condition",
                        "A database password",
                        "A condition that valid internal states must satisfy",
                        "It defines valid representations of an abstract data type.");

                add(questions, subject,
                        "What is an immutable object?",
                        "An object that cannot change after creation",
                        "An object without methods", "A temporary object",
                        "An object that changes automatically",
                        "An object that cannot change after creation",
                        "Immutable objects preserve their state after construction.");

                add(questions, subject,
                        "Which keyword is commonly used to inherit a Java class?",
                        "implements", "extends", "package", "static",
                        "extends", "extends establishes class inheritance.");

                add(questions, subject,
                        "What is a specification?",
                        "A description of expected system behavior",
                        "A programming language", "A database",
                        "A compiler",
                        "A description of expected system behavior",
                        "Specifications define requirements and expected behavior.");

                add(questions, subject,
                        "What is a code review?",
                        "Examining source code for quality",
                        "Deleting source code", "Running a database",
                        "Installing Java",
                        "Examining source code for quality",
                        "Code reviews help detect defects and improve maintainability.");

                add(questions, subject,
                        "What is a stub used for?",
                        "Simulating a called component",
                        "Starting a database", "Creating a thread",
                        "Formatting code",
                        "Simulating a called component",
                        "A stub provides a temporary implementation of a dependency.");

                add(questions, subject,
                        "What is a driver used for in testing?",
                        "Calling the component under test",
                        "Replacing a database", "Creating an interface",
                        "Checking syntax",
                        "Calling the component under test",
                        "A driver simulates a calling component.");

                add(questions, subject,
                        "Which Java feature supports message passing between threads?",
                        "BlockingQueue", "JLabel", "JFrame", "String",
                        "BlockingQueue", "BlockingQueue supports producer-consumer communication.");

                add(questions, subject,
                        "What is synchronization used for?",
                        "Coordinating concurrent access",
                        "Changing variable names", "Creating packages",
                        "Drawing interfaces",
                        "Coordinating concurrent access",
                        "Synchronization controls access to shared resources.");

                add(questions, subject,
                        "What is a recursive data type?",
                        "A type defined using itself",
                        "A type without values", "A primitive type",
                        "A constant",
                        "A type defined using itself",
                        "Recursive types contain references to their own type.");

                add(questions, subject,
                        "What is a parser responsible for?",
                        "Analyzing grammatical structure",
                        "Drawing images", "Managing memory",
                        "Creating databases",
                        "Analyzing grammatical structure",
                        "A parser checks input against grammar rules.");

                add(questions, subject,
                        "What does Map do in functional programming?",
                        "Transforms each element",
                        "Removes duplicates", "Sorts automatically",
                        "Stops execution",
                        "Transforms each element",
                        "Map applies a transformation to each element.");

                add(questions, subject,
                        "What does Filter do?",
                        "Selects elements satisfying a condition",
                        "Transforms every element", "Combines all elements",
                        "Deletes a collection",
                        "Selects elements satisfying a condition",
                        "Filter retains elements that match a predicate.");

                add(questions, subject,
                        "What does Reduce do?",
                        "Combines elements into one result",
                        "Creates a class", "Starts a server",
                        "Removes a method",
                        "Combines elements into one result",
                        "Reduce aggregates a collection into a single result.");
            }

            case "Java Programming" -> {
                add(questions, subject, "Which is the entry point of a Java application?",
                        "main()", "start()", "run()", "init()",
                        "main()", "The main method is the standard application entry point.");

                add(questions, subject, "Which data type stores true or false?",
                        "int", "boolean", "char", "double",
                        "boolean", "Boolean stores true or false.");

                add(questions, subject, "Which keyword creates an object?",
                        "new", "class", "this", "void",
                        "new", "The new operator creates objects.");

                add(questions, subject, "Which loop executes at least once?",
                        "for", "while", "do-while", "enhanced for",
                        "do-while", "Its condition is checked after the first execution.");

                add(questions, subject, "Which operator checks equality?",
                        "=", "==", "!=", "+=",
                        "==", "The equality operator compares primitive values.");

                add(questions, subject, "Which type stores whole numbers?",
                        "int", "double", "boolean", "String",
                        "int", "int stores integer values.");

                add(questions, subject, "Which keyword exits a loop?",
                        "stop", "break", "exit", "return",
                        "break", "break terminates the nearest loop or switch.");

                add(questions, subject, "Which keyword skips the current iteration?",
                        "continue", "break", "skip", "pass",
                        "continue", "continue moves to the next iteration.");

                add(questions, subject, "Which class reads console input conveniently?",
                        "Scanner", "JFrame", "Thread", "File",
                        "Scanner", "Scanner can read keyboard input.");

                add(questions, subject, "Which method returns a string's length?",
                        "size()", "length()", "count()", "getSize()",
                        "length()", "String provides length().");

                add(questions, subject, "Which collection is dynamically sized?",
                        "ArrayList", "int", "char", "boolean",
                        "ArrayList", "ArrayList grows as elements are added.");

                add(questions, subject, "Which keyword handles exceptions?",
                        "try", "check", "error", "catcher",
                        "try", "try encloses code that may throw exceptions.");

                add(questions, subject, "Which block handles an exception?",
                        "catch", "final", "thrower", "error",
                        "catch", "catch handles matching exceptions.");

                add(questions, subject, "Which keyword explicitly throws an exception?",
                        "throws", "throw", "catch", "try",
                        "throw", "throw explicitly raises an exception.");

                add(questions, subject, "Which type stores a single character?",
                        "String", "char", "int", "boolean",
                        "char", "char stores one UTF-16 code unit.");

                add(questions, subject, "Which keyword refers to the current object?",
                        "this", "super", "self", "current",
                        "this", "this refers to the current instance.");

                add(questions, subject, "Which keyword refers to a parent class?",
                        "this", "super", "parent", "base",
                        "super", "super accesses superclass members.");

                add(questions, subject, "Which method converts a string to an integer?",
                        "Integer.parseInt()", "String.toInt()", "int.value()", "parse()",
                        "Integer.parseInt()", "It parses an integer from a string.");

                add(questions, subject, "Which access modifier allows access from anywhere?",
                        "private", "protected", "public", "default",
                        "public", "Public members are accessible wherever the class is accessible.");

                add(questions, subject, "Which keyword declares a constant-like variable?",
                        "final", "static", "const", "fixed",
                        "final", "final prevents reassignment.");

                add(questions, subject, "Which interface represents a sequence of elements?",
                        "List", "Runnable", "Comparable", "Serializable",
                        "List", "List represents an ordered collection.");

                add(questions, subject, "Which collection stores key-value pairs?",
                        "HashMap", "HashSet", "ArrayList", "Stack",
                        "HashMap", "HashMap maps keys to values.");

                add(questions, subject, "Which method starts a new Thread?",
                        "start()", "runNow()", "execute()", "begin()",
                        "start()", "start() schedules a thread for execution.");

                add(questions, subject, "Which keyword declares a package?",
                        "package", "import", "class", "module",
                        "package", "package declares the package of a class.");

                add(questions, subject, "Which keyword imports another type?",
                        "include", "import", "using", "require",
                        "import", "import makes types available by simple name.");

                add(questions, subject, "Which operator performs logical AND?",
                        "&&", "||", "!", "&=",
                        "&&", "&& performs short-circuit logical AND.");

                add(questions, subject, "What is the default value of an int field?",
                        "0", "1", "null", "undefined",
                        "0", "Integer fields default to zero.");

                add(questions, subject, "Which class is immutable?",
                        "String", "StringBuilder", "ArrayList", "HashMap",
                        "String", "String objects cannot be changed after creation.");

                add(questions, subject, "Which method compares strings by content?",
                        "equals()", "==", "assign()", "same()",
                        "equals()", "String equals compares character content.");

                add(questions, subject, "Which keyword declares an abstract class?",
                        "abstract", "interface", "virtual", "extends",
                        "abstract", "abstract declares an abstract class or method.");
            }

            case "Software Engineering" -> {
                add(questions, subject, "What does SDLC stand for?",
                        "Software Development Life Cycle", "System Data Logic Code",
                        "Software Design Language Compiler", "System Deployment Life Control",
                        "Software Development Life Cycle", "SDLC describes stages of software development.");

                add(questions, subject, "Which model follows sequential development phases?",
                        "Waterfall", "Agile", "Spiral only", "Scrum",
                        "Waterfall", "Waterfall uses sequential phases.");

                add(questions, subject, "What is a functional requirement?",
                        "A system capability", "A performance limit",
                        "A coding style", "A hardware specification",
                        "A system capability", "Functional requirements describe system behavior.");

                add(questions, subject, "What is a non-functional requirement?",
                        "Performance requirement", "Login feature",
                        "Search feature", "Registration feature",
                        "Performance requirement", "Non-functional requirements describe quality attributes.");

                add(questions, subject, "What does UML stand for?",
                        "Unified Modeling Language", "Universal Machine Logic",
                        "User Management Language", "Unified Module List",
                        "Unified Modeling Language", "UML models software systems.");

                add(questions, subject, "Which diagram shows interactions over time?",
                        "Sequence diagram", "Class diagram", "Package diagram",
                        "Deployment diagram",
                        "Sequence diagram", "Sequence diagrams show message order.");

                add(questions, subject, "Which diagram shows classes and relationships?",
                        "Class diagram", "Use case diagram", "Activity diagram",
                        "State diagram",
                        "Class diagram", "Class diagrams show structural relationships.");

                add(questions, subject, "What is Agile?",
                        "An iterative development approach", "A database",
                        "A programming language", "A testing tool",
                        "An iterative development approach", "Agile emphasizes iterative delivery and feedback.");

                add(questions, subject, "What is a sprint in Scrum?",
                        "A fixed-length work period", "A database query",
                        "A testing method", "A deployment server",
                        "A fixed-length work period", "A sprint is a time-boxed development cycle.");

                add(questions, subject, "Who prioritizes the product backlog?",
                        "Product Owner", "Tester", "Database administrator",
                        "End user only",
                        "Product Owner", "The Product Owner manages backlog priorities.");

                add(questions, subject, "What is a prototype?",
                        "An early model of a system", "Final production code",
                        "A database index", "A compiler",
                        "An early model of a system", "Prototypes help explore requirements and design.");

                add(questions, subject, "What is software maintenance?",
                        "Modifying software after delivery", "Writing only documentation",
                        "Buying hardware", "Deleting requirements",
                        "Modifying software after delivery", "Maintenance corrects, adapts, and improves software.");

                add(questions, subject, "What is feasibility analysis?",
                        "Assessing project viability", "Writing source code",
                        "Testing each method", "Designing icons",
                        "Assessing project viability", "It evaluates whether a project is practical.");

                add(questions, subject, "What is a use case?",
                        "An interaction between actor and system",
                        "A database column", "A Java exception", "A test compiler",
                        "An interaction between actor and system",
                        "Use cases describe goal-oriented interactions.");

                add(questions, subject, "What is software architecture?",
                        "High-level system structure", "A variable name",
                        "A test case", "A code comment",
                        "High-level system structure", "Architecture defines major components and relationships.");

                add(questions, subject, "What is cohesion?",
                        "Relatedness within a module", "Dependency between modules",
                        "Number of users", "Execution speed",
                        "Relatedness within a module", "High cohesion means a module has a focused responsibility.");

                add(questions, subject, "What is coupling?",
                        "Dependency between modules", "Internal focus",
                        "Screen resolution", "Code indentation",
                        "Dependency between modules", "Lower coupling generally improves modularity.");

                add(questions, subject, "Which design principle favors one responsibility per class?",
                        "Single Responsibility Principle", "Open-Closed Principle",
                        "Dependency Inversion", "Interface Segregation",
                        "Single Responsibility Principle", "A class should have one reason to change.");

                add(questions, subject, "What is refactoring?",
                        "Improving internal code structure without changing behavior",
                        "Adding random features", "Deleting all tests", "Changing requirements",
                        "Improving internal code structure without changing behavior",
                        "Refactoring improves maintainability while preserving behavior.");

                add(questions, subject, "What is risk management?",
                        "Identifying and addressing project risks",
                        "Ignoring uncertain events", "Writing UI code",
                        "Removing version control",
                        "Identifying and addressing project risks",
                        "Risk management reduces potential project harm.");

                add(questions, subject, "What is a project milestone?",
                        "A significant project point", "A source file",
                        "A variable", "A programming loop",
                        "A significant project point", "Milestones track important project achievements.");

                add(questions, subject, "What is a baseline?",
                        "An approved reference version", "A random draft",
                        "A runtime exception", "A test tool",
                        "An approved reference version", "A baseline is a controlled reference for comparison.");

                add(questions, subject, "What does CI stand for?",
                        "Continuous Integration", "Code Inspection only",
                        "Central Interface", "Computer Installation",
                        "Continuous Integration", "CI frequently integrates and verifies code changes.");

                add(questions, subject, "What is a software release?",
                        "A version made available to users", "A local variable",
                        "A UML actor", "A test stub",
                        "A version made available to users", "A release delivers a software version.");

                add(questions, subject, "What is stakeholder analysis?",
                        "Identifying interested parties and their needs",
                        "Sorting arrays", "Compiling code", "Creating threads",
                        "Identifying interested parties and their needs",
                        "Stakeholder analysis identifies people affected by the project.");

                add(questions, subject, "What is requirements elicitation?",
                        "Gathering stakeholder needs", "Deploying software",
                        "Writing machine code", "Deleting test results",
                        "Gathering stakeholder needs", "Elicitation discovers requirements.");

                add(questions, subject, "What is a design pattern?",
                        "A reusable design solution", "A programming error",
                        "A database record", "A test report",
                        "A reusable design solution", "Patterns describe recurring design solutions.");

                add(questions, subject, "What is scalability?",
                        "Ability to handle increased demand", "Ease of changing font",
                        "Number of source files", "Code indentation",
                        "Ability to handle increased demand", "Scalability concerns growth in workload.");

                add(questions, subject, "What is portability?",
                        "Ability to run on different environments",
                        "Ability to print reports", "Code readability only",
                        "Network speed",
                        "Ability to run on different environments",
                        "Portable software works across supported platforms.");

                add(questions, subject, "What is technical documentation?",
                        "Information explaining a system", "Only advertisements",
                        "A database password", "An executable file",
                        "Information explaining a system",
                        "Documentation explains design, use, and maintenance.");
            }

            case "Software Testing" -> {
                add(questions, subject, "What is software testing?",
                        "Evaluating software for defects", "Writing requirements",
                        "Designing logos", "Buying hardware",
                        "Evaluating software for defects", "Testing evaluates software quality.");

                add(questions, subject, "What is unit testing?",
                        "Testing individual components", "Testing the entire company",
                        "Testing network cables", "Testing only installation",
                        "Testing individual components", "Unit tests focus on small units of code.");

                add(questions, subject, "What is integration testing?",
                        "Testing interactions between modules",
                        "Testing one statement", "Testing user manuals",
                        "Testing hardware only",
                        "Testing interactions between modules",
                        "Integration tests verify component interactions.");

                add(questions, subject, "What is system testing?",
                        "Testing the complete integrated system",
                        "Testing one method", "Reviewing source code only",
                        "Testing a single variable",
                        "Testing the complete integrated system",
                        "System testing evaluates the complete application.");

                add(questions, subject, "What is acceptance testing?",
                        "Checking whether requirements are met",
                        "Checking code formatting", "Testing only loops",
                        "Testing database indexes",
                        "Checking whether requirements are met",
                        "Acceptance testing evaluates readiness for users.");

                add(questions, subject, "What is regression testing?",
                        "Checking that changes did not break existing behavior",
                        "Testing only new hardware", "Removing old code",
                        "Testing without expected results",
                        "Checking that changes did not break existing behavior",
                        "Regression testing detects unintended side effects.");

                add(questions, subject, "What is black-box testing?",
                        "Testing without examining internal implementation",
                        "Testing source code line by line", "Testing memory chips",
                        "Testing only private methods",
                        "Testing without examining internal implementation",
                        "Black-box tests focus on inputs and outputs.");

                add(questions, subject, "What is white-box testing?",
                        "Testing internal code structure",
                        "Testing without knowing behavior", "Testing screen colors",
                        "Testing user opinions",
                        "Testing internal code structure",
                        "White-box testing examines internal logic.");

                add(questions, subject, "What is equivalence partitioning?",
                        "Dividing inputs into representative classes",
                        "Sorting test cases", "Testing every possible input",
                        "Removing invalid data",
                        "Dividing inputs into representative classes",
                        "Equivalent inputs are grouped into classes.");

                add(questions, subject, "What is Boundary Value Analysis?",
                        "Testing values near input boundaries",
                        "Testing only average values", "Testing code comments",
                        "Testing random screens",
                        "Testing values near input boundaries",
                        "Boundary values often expose input validation defects.");

                add(questions, subject, "What is a test case?",
                        "Inputs, conditions and expected results",
                        "A programming language", "A database table",
                        "A project title",
                        "Inputs, conditions and expected results",
                        "Test cases define how a behavior is checked.");

                add(questions, subject, "What is a test suite?",
                        "A collection of test cases", "A Java class",
                        "A database server", "A GUI theme",
                        "A collection of test cases",
                        "A suite groups related tests.");

                add(questions, subject, "What is a test oracle?",
                        "A way to determine expected results",
                        "A source code editor", "A network cable",
                        "A database backup",
                        "A way to determine expected results",
                        "A test oracle identifies correct outcomes.");

                add(questions, subject, "What is a defect?",
                        "An imperfection in software", "A project milestone",
                        "A user requirement", "A Java package",
                        "An imperfection in software",
                        "Defects can cause incorrect behavior.");

                add(questions, subject, "What is debugging?",
                        "Finding and correcting software faults",
                        "Writing user stories", "Deploying a website",
                        "Creating UML diagrams",
                        "Finding and correcting software faults",
                        "Debugging investigates and fixes defects.");

                add(questions, subject, "What is smoke testing?",
                        "Checking critical basic functionality",
                        "Testing every possible input", "Testing only performance",
                        "Testing source formatting",
                        "Checking critical basic functionality",
                        "Smoke tests determine whether a build is stable enough.");

                add(questions, subject, "What is sanity testing?",
                        "Checking a specific change or area",
                        "Testing all possible combinations", "Testing hardware temperature",
                        "Checking user passwords",
                        "Checking a specific change or area",
                        "Sanity tests focus on a narrow area.");

                add(questions, subject, "What is exploratory testing?",
                        "Learning and testing simultaneously",
                        "Following only fixed scripts", "Testing without any goal",
                        "Testing only APIs",
                        "Learning and testing simultaneously",
                        "Exploratory testing combines investigation and test design.");

                add(questions, subject, "What is a stub?",
                        "A simulated dependency called by the tested module",
                        "A complete database", "A testing report",
                        "A GUI window",
                        "A simulated dependency called by the tested module",
                        "Stubs replace lower-level dependencies.");

                add(questions, subject, "What is a driver?",
                        "A component that calls the tested module",
                        "A simulated database response", "A Java variable",
                        "A compiler warning",
                        "A component that calls the tested module",
                        "Drivers simulate higher-level callers.");

                add(questions, subject, "What is top-down integration?",
                        "Integrating from higher-level modules downward",
                        "Integrating from low-level modules upward",
                        "Integrating everything at once", "Testing without modules",
                        "Integrating from higher-level modules downward",
                        "Top-down integration begins with higher-level components.");

                add(questions, subject, "What is bottom-up integration?",
                        "Integrating lower-level modules first",
                        "Starting with the user interface only",
                        "Testing only the database", "Skipping integration",
                        "Integrating lower-level modules first",
                        "Bottom-up integration starts with low-level components.");

                add(questions, subject, "What is Big Bang integration?",
                        "Integrating all modules together",
                        "Integrating one module at a time",
                        "Testing only one method", "Using no modules",
                        "Integrating all modules together",
                        "Big Bang combines components before testing them together.");

                add(questions, subject, "What is test coverage?",
                        "How much of a target is exercised by tests",
                        "Number of developers", "Project budget",
                        "Screen resolution",
                        "How much of a target is exercised by tests",
                        "Coverage measures the extent of testing.");

                add(questions, subject, "What is a positive test?",
                        "Testing valid input", "Testing invalid input only",
                        "Testing without assertions", "Testing installation only",
                        "Testing valid input", "Positive tests verify expected valid behavior.");

                add(questions, subject, "What is a negative test?",
                        "Testing invalid or unexpected input",
                        "Testing only valid data", "Testing source formatting",
                        "Testing user interface colors",
                        "Testing invalid or unexpected input",
                        "Negative tests check error handling.");

                add(questions, subject, "What is performance testing?",
                        "Evaluating speed and resource behavior",
                        "Checking spelling", "Checking class names",
                        "Reviewing comments",
                        "Evaluating speed and resource behavior",
                        "Performance tests examine responsiveness and resource use.");

                add(questions, subject, "What is load testing?",
                        "Testing behavior under expected workload",
                        "Testing without users", "Checking syntax",
                        "Testing only one line",
                        "Testing behavior under expected workload",
                        "Load testing measures behavior under anticipated demand.");

                add(questions, subject, "What is stress testing?",
                        "Testing beyond normal operating conditions",
                        "Testing only normal inputs", "Reviewing documentation",
                        "Testing code indentation",
                        "Testing beyond normal operating conditions",
                        "Stress testing explores behavior under extreme conditions.");

                add(questions, subject, "What is a test plan?",
                        "A document describing testing scope and approach",
                        "A Java constructor", "A database query",
                        "A user password",
                        "A document describing testing scope and approach",
                        "A test plan guides testing activities.");

                add(questions, subject, "What is defect severity?",
                        "The impact of a defect", "The date it was found",
                        "The tester's name", "The number of test cases",
                        "The impact of a defect",
                        "Severity describes how seriously a defect affects the system.");
            }

            case "Data Structures" -> {
                add(questions, subject, "Which structure follows LIFO?",
                        "Stack", "Queue", "Tree", "Graph",
                        "Stack", "Last In First Out is the stack principle.");

                add(questions, subject, "Which structure follows FIFO?",
                        "Queue", "Stack", "Tree", "Heap",
                        "Queue", "First In First Out is the queue principle.");

                add(questions, subject, "Which structure stores elements by index?",
                        "Array", "Graph", "Tree", "HashSet",
                        "Array", "Arrays support indexed element access.");

                add(questions, subject, "Which structure consists of linked nodes?",
                        "Linked list", "Primitive integer", "Boolean", "Character",
                        "Linked list", "Linked lists connect nodes through references.");

                add(questions, subject, "What is the first node of a linked list called?",
                        "Head", "Tail", "Root", "Leaf",
                        "Head", "The head references the first node.");

                add(questions, subject, "What is a node with no children called?",
                        "Leaf", "Root", "Parent", "Edge",
                        "Leaf", "A leaf node has no children.");

                add(questions, subject, "Which structure represents hierarchical data?",
                        "Tree", "Queue", "Stack", "Array",
                        "Tree", "Trees represent parent-child relationships.");

                add(questions, subject, "Which structure represents vertices and edges?",
                        "Graph", "Stack", "Queue", "Array",
                        "Graph", "Graphs model connections between vertices.");

                add(questions, subject, "What is the root of a tree?",
                        "Topmost node", "Last array element", "Smallest leaf",
                        "A queue entry",
                        "Topmost node", "The root is the topmost tree node.");

                add(questions, subject, "Which traversal visits root-left-right?",
                        "Preorder", "Inorder", "Postorder", "Level order",
                        "Preorder", "Preorder visits the root first.");

                add(questions, subject, "Which traversal visits left-root-right?",
                        "Inorder", "Preorder", "Postorder", "Level order",
                        "Inorder", "Inorder visits the root between subtrees.");

                add(questions, subject, "Which structure is used in BFS?",
                        "Queue", "Stack", "HashSet only", "Array only",
                        "Queue", "Breadth-first search uses a queue.");

                add(questions, subject, "Which structure is commonly used in DFS?",
                        "Stack", "Queue", "Heap only", "HashMap only",
                        "Stack", "Depth-first search uses a stack or recursion.");

                add(questions, subject, "What is a binary tree?",
                        "A tree with at most two children per node",
                        "A tree with exactly three children",
                        "A linked list", "A graph without edges",
                        "A tree with at most two children per node",
                        "Binary tree nodes have at most two children.");

                add(questions, subject, "What is a binary search tree property?",
                        "Left keys are smaller and right keys are larger",
                        "All keys are equal", "It has no root",
                        "It must be a linked list",
                        "Left keys are smaller and right keys are larger",
                        "This is the standard BST ordering rule.");

                add(questions, subject, "Which algorithm finds an item in a sorted array efficiently?",
                        "Binary search", "Linear search", "Bubble sort", "DFS",
                        "Binary search", "Binary search repeatedly halves the search range.");

                add(questions, subject, "What is the time complexity of linear search?",
                        "O(n)", "O(log n)", "O(1)", "O(n log n)",
                        "O(n)", "In the worst case every element is examined.");

                add(questions, subject, "What is the average time complexity of binary search?",
                        "O(log n)", "O(n)", "O(n squared)", "O(1)",
                        "O(log n)", "Each step halves the remaining search space.");

                add(questions, subject, "Which sorting algorithm repeatedly swaps adjacent elements?",
                        "Bubble sort", "Merge sort", "Quick sort", "Counting sort",
                        "Bubble sort", "Bubble sort compares adjacent elements.");

                add(questions, subject, "Which sorting algorithm uses divide and conquer?",
                        "Merge sort", "Bubble sort", "Selection sort", "Insertion sort",
                        "Merge sort", "Merge sort divides and merges subarrays.");

                add(questions, subject, "Which structure provides priority-based removal?",
                        "Priority queue", "Linked list only", "Stack only", "Array only",
                        "Priority queue", "Priority queues remove elements by priority.");

                add(questions, subject, "What is a hash function used for?",
                        "Mapping keys to hash values",
                        "Sorting linked lists", "Drawing trees",
                        "Creating threads",
                        "Mapping keys to hash values",
                        "Hash functions help determine storage locations.");

                add(questions, subject, "What is a collision in hashing?",
                        "Two keys map to the same location",
                        "A syntax error", "A tree traversal",
                        "An empty array",
                        "Two keys map to the same location",
                        "Hash collisions occur when keys share a hash location.");

                add(questions, subject, "Which technique resolves collisions using linked buckets?",
                        "Separate chaining", "Binary search", "Recursion only",
                        "Bubble sorting",
                        "Separate chaining", "Separate chaining stores colliding entries in buckets.");

                add(questions, subject, "What is the maximum number of children in a binary node?",
                        "Two", "One", "Three", "Unlimited",
                        "Two", "A binary node has at most two children.");

                add(questions, subject, "Which structure is useful for undo operations?",
                        "Stack", "Queue", "Graph", "Heap",
                        "Stack", "Undo often reverses the most recent operation first.");

                add(questions, subject, "Which structure is useful for scheduling tasks in arrival order?",
                        "Queue", "Stack", "Tree", "Graph",
                        "Queue", "Queues process items in FIFO order.");

                add(questions, subject, "What is an edge in a graph?",
                        "A connection between vertices",
                        "A root node", "An array index", "A sorting operation",
                        "A connection between vertices",
                        "Edges represent relationships between vertices.");

                add(questions, subject, "What is an adjacency list?",
                        "A list of neighboring vertices",
                        "A sorted array", "A stack of nodes",
                        "A queue of numbers",
                        "A list of neighboring vertices",
                        "Adjacency lists represent graph connections.");

                add(questions, subject, "Which data structure is commonly used for a heap?",
                        "Array", "Queue only", "String", "LinkedHashSet only",
                        "Array", "Heaps are commonly represented using arrays.");
            }

            case "Object-Oriented Programming" -> {
                add(questions, subject, "What is a class?",
                        "A blueprint for objects", "An object instance",
                        "A loop", "A database",
                        "A blueprint for objects", "Classes define object structure and behavior.");

                add(questions, subject, "What is an object?",
                        "An instance of a class", "A package",
                        "A method declaration", "A compiler",
                        "An instance of a class", "Objects are instances of classes.");

                add(questions, subject, "Which concept bundles data and methods?",
                        "Encapsulation", "Inheritance", "Compilation", "Recursion",
                        "Encapsulation", "Encapsulation groups state and behavior.");

                add(questions, subject, "Which concept allows a class to inherit another class?",
                        "Inheritance", "Encapsulation", "Abstraction", "Overloading",
                        "Inheritance", "Inheritance enables reuse of superclass behavior.");

                add(questions, subject, "Which concept hides implementation details?",
                        "Abstraction", "Compilation", "Iteration", "Serialization",
                        "Abstraction", "Abstraction exposes essential behavior.");

                add(questions, subject, "Which concept allows different forms of behavior?",
                        "Polymorphism", "Encapsulation", "Iteration", "Packaging",
                        "Polymorphism", "Polymorphism allows one interface to have different implementations.");

                add(questions, subject, "Which keyword declares a subclass?",
                        "extends", "implements", "import", "package",
                        "extends", "extends declares class inheritance.");

                add(questions, subject, "Which keyword declares an interface implementation?",
                        "implements", "extends", "super", "this",
                        "implements", "A class implements an interface.");

                add(questions, subject, "Which access modifier restricts access to the declaring class?",
                        "private", "public", "protected", "default",
                        "private", "Private members are accessible within their declaring class.");

                add(questions, subject, "What is a constructor?",
                        "A special member used to initialize objects",
                        "A loop", "A package", "An interface",
                        "A special member used to initialize objects",
                        "Constructors initialize new instances.");

                add(questions, subject, "What is method overloading?",
                        "Same method name with different parameter lists",
                        "Replacing a superclass method",
                        "Hiding a class", "Creating objects",
                        "Same method name with different parameter lists",
                        "Overloading uses different parameter signatures.");

                add(questions, subject, "What is method overriding?",
                        "A subclass provides a new implementation",
                        "Two methods have different names",
                        "A constructor runs twice", "A field is private",
                        "A subclass provides a new implementation",
                        "Overriding changes inherited method behavior.");

                add(questions, subject, "Can Java classes directly extend multiple classes?",
                        "No", "Yes", "Only three", "Only abstract classes",
                        "No", "Java supports single class inheritance.");

                add(questions, subject, "Can a Java class implement multiple interfaces?",
                        "Yes", "No", "Only one", "Only two",
                        "Yes", "A class can implement multiple interfaces.");

                add(questions, subject, "Which keyword refers to the parent class?",
                        "super", "this", "parent", "base",
                        "super", "super accesses superclass members.");

                add(questions, subject, "Which keyword refers to the current instance?",
                        "this", "super", "self", "object",
                        "this", "this refers to the current object.");

                add(questions, subject, "What is an abstract class?",
                        "A class that cannot be instantiated directly",
                        "A class without fields", "A final class",
                        "A package",
                        "A class that cannot be instantiated directly",
                        "Abstract classes can define abstract and concrete methods.");

                add(questions, subject, "Can an interface contain abstract methods?",
                        "Yes", "No", "Only constructors", "Only fields",
                        "Yes", "Interfaces can declare abstract methods.");

                add(questions, subject, "What is composition?",
                        "Building an object using other objects",
                        "Extending every class", "Overloading constructors",
                        "Deleting objects",
                        "Building an object using other objects",
                        "Composition models a has-a relationship.");

                add(questions, subject, "What is aggregation?",
                        "A weaker whole-part relationship",
                        "A constructor", "A loop", "A primitive type",
                        "A weaker whole-part relationship",
                        "Aggregation represents a relationship where parts can exist independently.");

                add(questions, subject, "What does the final class keyword prevent?",
                        "Subclassing", "Object creation", "Method calls",
                        "Field declarations",
                        "Subclassing", "A final class cannot be extended.");

                add(questions, subject, "What is dynamic method dispatch?",
                        "Runtime selection of an overridden method",
                        "Compile-time variable declaration",
                        "Database indexing", "Object serialization",
                        "Runtime selection of an overridden method",
                        "Runtime type determines the overridden method implementation.");

                add(questions, subject, "What is an IS-A relationship?",
                        "Inheritance", "Composition", "Aggregation", "Association only",
                        "Inheritance", "Inheritance represents an IS-A relationship.");

                add(questions, subject, "What is a HAS-A relationship commonly represented by?",
                        "Composition or aggregation", "Method overriding",
                        "Recursion", "Compilation",
                        "Composition or aggregation", "HAS-A describes object ownership or association.");

                add(questions, subject, "What is an instance variable?",
                        "A field belonging to an object",
                        "A static method", "A package", "A loop variable only",
                        "A field belonging to an object",
                        "Each instance has its own instance fields.");

                add(questions, subject, "What is a static variable?",
                        "A class-level variable shared by instances",
                        "A local variable", "A constructor parameter",
                        "An interface method",
                        "A class-level variable shared by instances",
                        "Static fields belong to the class.");

                add(questions, subject, "What is an immutable object?",
                        "An object whose state cannot change after creation",
                        "An object without methods", "An abstract object",
                        "An object that is always null",
                        "An object whose state cannot change after creation",
                        "Immutable objects do not expose state-changing operations.");

                add(questions, subject, "What is coupling in object-oriented design?",
                        "Dependency between classes",
                        "Number of methods", "Object size", "Screen layout",
                        "Dependency between classes",
                        "Coupling describes interdependence between classes.");

                add(questions, subject, "What is cohesion in object-oriented design?",
                        "How closely class responsibilities relate",
                        "Number of subclasses", "Memory size",
                        "Number of packages",
                        "How closely class responsibilities relate",
                        "High cohesion means focused responsibilities.");

                add(questions, subject, "Which principle recommends depending on abstractions?",
                        "Dependency Inversion Principle",
                        "Single Responsibility Principle",
                        "Open-Closed Principle", "Liskov Substitution Principle",
                        "Dependency Inversion Principle",
                        "High-level modules should depend on abstractions.");

                add(questions, subject, "What does the Liskov Substitution Principle require?",
                        "Subtypes should be usable in place of their base types",
                        "Classes must have one method",
                        "Every field must be public", "Objects must be immutable",
                        "Subtypes should be usable in place of their base types",
                        "Subtypes should preserve expected base-type behavior.");
            }
        }

        return questions;
    }

    private static void add(
            List<Question> list,
            String subject,
            String text,
            String a,
            String b,
            String c,
            String d,
            String correct,
            String explanation
    ) {
        list.add(new Question(
                0,
                subject,
                text,
                List.of(a, b, c, d),
                correct,
                explanation
        ));
    }
}
