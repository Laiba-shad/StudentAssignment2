package student;

import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Menu {
    private static final Logger logger = Logger.getLogger(Menu.class.getName());

    public void checkUserRole() {
        Scanner input = new Scanner(System.in);
        int choice;

        Teacher teacher = new Teacher();
        Student student = new Student();

        do {
            System.out.println("\nChoose Your Role");
            System.out.println("1 - Teacher (Enter Subject & Marks)");
            System.out.println("2 - Student (View Marks & Total)");
            System.out.println("3 - Exit");
            System.out.println("Enter Number: ");

            while (!input.hasNextInt()) {
                logger.warning("Invalid input. Please enter a number.");
                input.next();
            }
            choice = input.nextInt();

            switch (choice) {
                case 1:
                    teacher.userInput(input);
                    break;
                case 2:
                    student.userInput(input);
                    break;
                case 3:
                    logger.info("Bye Bye!!");
                    break;
                default:
                    logger.warning("Invalid choice. Please try again.");
            }

        } while (choice != 3);

        input.close();
    }

    public static void main(String[] args) {
        Logger rootLogger = Logger.getLogger("");
        rootLogger.setLevel(Level.INFO);
        new Menu().checkUserRole();
    }
}
