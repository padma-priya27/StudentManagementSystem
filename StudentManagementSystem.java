
import java.util.ArrayList;
import java.util.Scanner;
public class StudentManagementSystem {
 public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> students = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter roll number: ");
                    String roll = sc.nextLine();

                    students.add(name + " - " + roll);

                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    System.out.println("\nStudent Details:");

                    if (students.isEmpty()) {
                        System.out.println("No students available.");
                    } else {
                        for (String s : students) {
                            System.out.println(s);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter roll number to search: ");
                    String search = sc.nextLine();

                    boolean found = false;

                    for (String s : students) {
                        if (s.endsWith(" - " + search)) {
                            System.out.println("Student Found: " + s);
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("Student not found!");
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}
