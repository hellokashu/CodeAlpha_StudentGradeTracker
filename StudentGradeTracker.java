import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> names = new ArrayList<>();
        ArrayList<Integer> marks = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== STUDENT GRADE TRACKER =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Calculate Average Marks");
            System.out.println("4. Find Highest Marks");
            System.out.println("5. Find Lowest Marks");
            System.out.println("6. Display Summary Report");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Student Marks (0-100): ");
                    int mark = sc.nextInt();

                    if (mark >= 0 && mark <= 100) {
                        names.add(name);
                        marks.add(mark);

                        System.out.println("Student added successfully!");
                    } else {
                        System.out.println("Invalid marks! Enter between 0 and 100.");
                    }
                    break;

                case 2:
                    if (names.isEmpty()) {
                        System.out.println("No student records found.");
                    } else {
                        System.out.println("\n--- Student Records ---");

                        for (int i = 0; i < names.size(); i++) {
                            System.out.println(
                                "Name: " + names.get(i) +
                                " | Marks: " + marks.get(i)
                            );
                        }
                    }
                    break;

                case 3:
                    if (marks.isEmpty()) {
                        System.out.println("No marks available.");
                    } else {
                        int sum = 0;

                        for (int m : marks) {
                            sum += m;
                        }

                        double average = (double) sum / marks.size();

                        System.out.println("Average Marks: " + average);
                    }
                    break;

                case 4:
                    if (marks.isEmpty()) {
                        System.out.println("No marks available.");
                    } else {
                        int highest = marks.get(0);
                        int index = 0;

                        for (int i = 1; i < marks.size(); i++) {
                            if (marks.get(i) > highest) {
                                highest = marks.get(i);
                                index = i;
                            }
                        }

                        System.out.println("Highest Marks: " + highest);
                        System.out.println("Student Name: " + names.get(index));
                    }
                    break;

                case 5:
                    if (marks.isEmpty()) {
                        System.out.println("No marks available.");
                    } else {
                        int lowest = marks.get(0);
                        int index = 0;

                        for (int i = 1; i < marks.size(); i++) {
                            if (marks.get(i) < lowest) {
                                lowest = marks.get(i);
                                index = i;
                            }
                        }

                        System.out.println("Lowest Marks: " + lowest);
                        System.out.println("Student Name: " + names.get(index));
                    }
                    break;

                case 6:
                    if (marks.isEmpty()) {
                        System.out.println("No student records available.");
                    } else {
                        int sum = 0;
                        int highest = marks.get(0);
                        int lowest = marks.get(0);

                        for (int m : marks) {
                            sum += m;

                            if (m > highest) {
                                highest = m;
                            }

                            if (m < lowest) {
                                lowest = m;
                            }
                        }

                        double average = (double) sum / marks.size();

                        System.out.println("\n===== SUMMARY REPORT =====");

                        for (int i = 0; i < names.size(); i++) {
                            System.out.println(
                                names.get(i) + " : " + marks.get(i)
                            );
                        }

                        System.out.println("--------------------------");
                        System.out.println("Total Students: " + names.size());
                        System.out.println("Average Marks: " + average);
                        System.out.println("Highest Marks: " + highest);
                        System.out.println("Lowest Marks: " + lowest);
                    }
                    break;

                case 7:
                    System.out.println("Thank you for using Student Grade Tracker!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 7);

        sc.close();
    }
}