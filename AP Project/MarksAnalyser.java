import java.util.ArrayList;
import java.util.Comparator;

public class MarksAnalyser {

    private ArrayList<Student> students;

    // Constructor
    public MarksAnalyser() {
        students = new ArrayList<>();
    }

    // Add Student
    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student added successfully!");
    }

    // Search Student by Roll No
    public Student searchStudent(int rollNo) {

        for (Student student : students) {

            if (student.getRollNo() == rollNo) {
                return student;
            }
        }

        return null;
    }

    // Display all students
    public void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        System.out.println("\n========== STUDENT DETAILS ==========");

        for (Student student : students) {
            student.display();
        }
    }

    // Update Marks
    public void updateMarks(int rollNo, int maths, int java, int dsa) {

        Student student = searchStudent(rollNo);

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        student.setMaths(maths);
        student.setJava(java);
        student.setDsa(dsa);

        System.out.println("Marks updated successfully!");
    }

    // Delete Student
    public void deleteStudent(int rollNo) {

        Student student = searchStudent(rollNo);

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        students.remove(student);

        System.out.println("Student deleted successfully!");
    }

    // Find Highest Marks
    public void highestMarks() {

        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        Student highest = students.get(0);

        for (Student student : students) {

            if (student.getTotal() > highest.getTotal()) {
                highest = student;
            }
        }

        System.out.println("\n========== TOPPER ==========");
        highest.display();
    }

    // Find Lowest Marks
    public void lowestMarks() {

        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        Student lowest = students.get(0);

        for (Student student : students) {

            if (student.getTotal() < lowest.getTotal()) {
                lowest = student;
            }
        }

        System.out.println("\n========== LOWEST MARKS ==========");
        lowest.display();
    }

    // Calculate Class Average
    public void classAverage() {

        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        int totalMarks = 0;

        for (Student student : students) {
            totalMarks += student.getTotal();
        }

        double average = (double) totalMarks / students.size();

        System.out.printf("Class Average: %.2f\n", average);
    }

    // Sort students by marks
    public void sortByMarks() {

        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        students.sort(
            Comparator.comparingInt(Student::getTotal).reversed()
        );

        System.out.println("\nStudents sorted by marks:");

        for (Student student : students) {
            System.out.println(
                student.getRollNo() + " - "
                + student.getName() + " - "
                + student.getTotal()
            );
        }
    }
}