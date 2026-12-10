import java.util.Scanner;
public class StudentGradeTracker1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== STUDENT GRADE TRACKER =====");

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Number of students must be greater than 0.");
            sc.close();
            return;
        }

        String[] names = new String[n];
        double[] marks = new double[n];

        // Input student details
        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter details of Student " + (i + 1));

            sc.nextLine();

            System.out.print("Enter student name: ");
            names[i] = sc.nextLine();

            System.out.print("Enter marks out of 100: ");
            marks[i] = sc.nextDouble();

            // Validate marks
            while (marks[i] < 0 || marks[i] > 100) {
                System.out.println("Invalid marks! Enter marks between 0 and 100.");
                System.out.print("Enter marks again: ");
                marks[i] = sc.nextDouble();
            }
        }

        // Calculate total marks
        double total = 0;
        double highest = marks[0];
        double lowest = marks[0];

        int highestIndex = 0;
        int lowestIndex = 0;

        for (int i = 0; i < n; i++) {

            total = total + marks[i];

            if (marks[i] > highest) {
                highest = marks[i];
                highestIndex = i;
            }

            if (marks[i] < lowest) {
                lowest = marks[i];
                lowestIndex = i;
            }
        }

        // Calculate average
        double average = total / n;

        // Display student report
        System.out.println("\n===== STUDENT REPORT =====");

        System.out.printf("%-20s %s%n", "Student Name", "Marks");

        for (int i = 0; i < n; i++) {
            System.out.printf("%-20s %.2f%n", names[i], marks[i]);
        }

        System.out.println("\n===== SUMMARY =====");

        System.out.printf("Average Marks: %.2f%n", average);

        System.out.println("Highest Marks: " + highest);
        System.out.println("Student with Highest Marks: " + names[highestIndex]);
        System.out.println("Lowest Marks: " + lowest);
        System.out.println("Student with Lowest Marks: " + names[lowestIndex]);

        sc.close();

    }
}


