package student;

import java.util.Scanner;

class Teacher extends User implements User.Reportable {

    @Override
    public void userInput(Scanner input) {
        if (studentCount >= subjMarks.length) {
            logger.warning("Subject list is full. Cannot add more.");
            return;
        }

        input.nextLine();
        logger.info("Enter Subject name: ");
        String subjectName = input.nextLine();

        logger.info("Enter marks for " + subjectName + ": ");
        while (!input.hasNextInt()) {
            logger.warning("Invalid input. Please enter an integer for marks.");
            input.next();
        }
        int subjectMark = input.nextInt();

        subjMarks[studentCount] = subjectName;
        studentMarks[studentCount] = subjectMark;
        studentCount++;

        logger.info("Marks registered successfully for " + subjectName);
    }

    public int totalMarks() {
        int total = 0;
        for (int i = 0; i < studentCount; i++) {
            total += studentMarks[i];
        }
        return total;
    }
}
