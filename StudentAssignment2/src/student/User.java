package student;

import java.util.logging.Logger;

abstract class User {
    protected static final Logger logger = Logger.getLogger(User.class.getName());

    protected static String[] subjMarks = new String[2];
    protected static int[] studentMarks = new int[2];
    protected static int studentCount = 0;

    protected String name;
    protected int marks;

    interface Reportable {
        void userInput(java.util.Scanner input);
    }
}
