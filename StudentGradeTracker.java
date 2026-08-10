import java.util.ArrayList;

public class StudentGradeTracker {

    ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
    }

    public void displaySummaryReport() {

        double total = 0;
        double highest = students.get(0).getGrade();
        double lowest = students.get(0).getGrade();

        System.out.println("\n----- Summary Report -----");

        for (Student student : students) {

            System.out.println(
                student.getName() + " : " + student.getGrade()
            );

            total = total + student.getGrade();

            if (student.getGrade() > highest) {
                highest = student.getGrade();
            }

            if (student.getGrade() < lowest) {
                lowest = student.getGrade();
            }
        }

        double average = total / students.size();

        System.out.println("--------------------------");
        System.out.println("Average Score : " + average);
        System.out.println("Highest Score : " + highest);
        System.out.println("Lowest Score  : " + lowest);
    }
}
