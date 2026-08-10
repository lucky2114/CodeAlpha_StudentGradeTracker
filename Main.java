import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        StudentGradeTracker tracker = new StudentGradeTracker();

        System.out.print("Enter number of students: ");
        int numberOfStudents = scanner.nextInt();

        scanner.nextLine();

        for (int i = 1; i <= numberOfStudents; i++) {

            System.out.print("Enter student name: ");
            String name = scanner.nextLine();

            System.out.print("Enter grade: ");
            double grade = scanner.nextDouble();

            scanner.nextLine();

            Student student = new Student(name, grade);

            tracker.addStudent(student);
        }

        tracker.displaySummaryReport();

        scanner.close();
    }
}