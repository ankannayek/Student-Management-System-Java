import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;

/** Runs the console menu and handles user input. */
public final class Main {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();

        try (Scanner scanner = new Scanner(System.in)) {
            runMenu(scanner, manager);
        } catch (NoSuchElementException exception) {
            // Scanner.nextLine() throws this if input ends before the next prompt.
            System.out.println();
            System.out.println("Input ended. Goodbye!");
        }
    }

    private static void runMenu(Scanner scanner, StudentManager manager) {
        while (true) {
            printMenu();
            int choice = readInteger(scanner, "Choose an option: ");

            try {
                switch (choice) {
                    case 1:
                        addStudent(scanner, manager);
                        break;
                    case 2:
                        showStudents(manager);
                        break;
                    case 3:
                        System.out.println(manager.findStudent(readId(scanner)));
                        break;
                    case 4:
                        updateStudent(scanner, manager);
                        break;
                    case 5:
                        manager.deleteStudent(readId(scanner));
                        System.out.println("Student deleted.");
                        break;
                    case 0:
                        System.out.println("Goodbye!");
                        return;
                    default:
                        System.out.println("Choose a menu option from 0 to 5.");
                }
            } catch (IllegalArgumentException exception) {
                System.out.println(exception.getMessage());
            }
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("Student Management System");
        System.out.println("1. Add student");
        System.out.println("2. List all students");
        System.out.println("3. Search by ID");
        System.out.println("4. Update student");
        System.out.println("5. Delete student");
        System.out.println("0. Exit");
    }

    private static void addStudent(Scanner scanner, StudentManager manager) {
        int id = readId(scanner);
        String name = readLine(scanner, "Name: ");
        String course = readLine(scanner, "Course: ");
        manager.addStudent(new Student(id, name, course));
        System.out.println("Student added.");
    }

    private static void showStudents(StudentManager manager) {
        ArrayList<Student> students = manager.listStudents();
        if (students.isEmpty()) {
            System.out.println("No students to display.");
            return;
        }

        for (Student student : students) {
            System.out.println(student);
        }
    }

    private static void updateStudent(Scanner scanner, StudentManager manager) {
        int id = readId(scanner);
        System.out.println("Current record: " + manager.findStudent(id));
        String name = readLine(scanner, "New name: ");
        String course = readLine(scanner, "New course: ");
        manager.updateStudent(id, name, course);
        System.out.println("Student updated.");
    }

    private static int readId(Scanner scanner) {
        int id = readInteger(scanner, "Student ID: ");
        if (id <= 0) {
            throw new IllegalArgumentException("Student ID must be positive.");
        }
        return id;
    }

    private static int readInteger(Scanner scanner, String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readLine(scanner, prompt).trim());
            } catch (NumberFormatException exception) {
                System.out.println("Enter a valid whole number.");
            }
        }
    }

    private static String readLine(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }
}
