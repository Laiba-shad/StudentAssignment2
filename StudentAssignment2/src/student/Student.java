package student;

import java.util.Scanner;

class Student extends User implements User.Reportable {

    @Override
    public void userInput(Scanner input) {
        input.nextLine();
        logger.info("Enter Your Name: ");
        name = input.nextLine();

        System.out.println("Marks for " + name + ":");
        for (int i = 0; i < studentCount; i++) {
            logger.info(subjMarks[i] + " : " + studentMarks[i]);
        }

        Teacher teacher = new Teacher();
        System.out.println("Total Marks: " + teacher.totalMarks());
    }
}
