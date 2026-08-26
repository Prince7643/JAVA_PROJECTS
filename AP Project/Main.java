import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        MarksAnalyser analyser = new MarksAnalyser();

        int choice;

        do {

            System.out.println("\n======================================");
            System.out.println("          MARKS ANALYSER");
            System.out.println("======================================");

            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Marks");
            System.out.println("5. Delete Student");
            System.out.println("6. Highest Marks");
            System.out.println("7. Lowest Marks");
            System.out.println("8. Class Average");
            System.out.println("9. Sort Students by Marks");
            System.out.println("10. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Roll No: ");
                    int rollNo = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Maths Marks: ");
                    int maths = sc.nextInt();

                    System.out.print("Enter Java Marks: ");
                    int java = sc.nextInt();

                    System.out.print("Enter DSA Marks: ");
                    int dsa = sc.nextInt();

                    if (maths < 0 || maths > 100 ||
                        java < 0 || java > 100 ||
                        dsa < 0 || dsa > 100) {

                        System.out.println("Marks must be between 0 and 100!");

                    } else if (analyser.searchStudent(rollNo) != null) {

                        System.out.println("Roll number already exists!");

                    } else {

                        Student student =
                            new Student(rollNo, name, maths, java, dsa);

                        analyser.addStudent(student);
                    }

                    break;

                case 2:

                    analyser.displayStudents();

                    break;

                case 3:

                    System.out.print("Enter Roll No to search: ");
                    int searchRoll = sc.nextInt();

                    Student found = analyser.searchStudent(searchRoll);

                    if (found != null) {
                        System.out.println("\nStudent Found!");
                        found.display();
                    } else {
                        System.out.println("Student not found!");
                    }

                    break;

                case 4:

                    System.out.print("Enter Roll No: ");
                    int updateRoll = sc.nextInt();

                    if (analyser.searchStudent(updateRoll) == null) {

                        System.out.println("Student not found!");

                    } else {

                        System.out.print("Enter new Maths Marks: ");
                        int newMaths = sc.nextInt();

                        System.out.print("Enter new Java Marks: ");
                        int newJava = sc.nextInt();

                        System.out.print("Enter new DSA Marks: ");
                        int newDsa = sc.nextInt();

                        if (newMaths < 0 || newMaths > 100 ||
                            newJava < 0 || newJava > 100 ||
                            newDsa < 0 || newDsa > 100) {

                            System.out.println(
                                "Marks must be between 0 and 100!"
                            );

                        } else {

                            analyser.updateMarks(
                                updateRoll,
                                newMaths,
                                newJava,
                                newDsa
                            );
                        }
                    }

                    break;

                case 5:

                    System.out.print("Enter Roll No to delete: ");
                    int deleteRoll = sc.nextInt();

                    analyser.deleteStudent(deleteRoll);

                    break;

                case 6:

                    analyser.highestMarks();

                    break;

                case 7:

                    analyser.lowestMarks();

                    break;

                case 8:

                    analyser.classAverage();

                    break;

                case 9:

                    analyser.sortByMarks();

                    break;

                case 10:

                    System.out.println("Thank you for using Marks Analyser!");

                    break;

                default:

                    System.out.println("Invalid choice!");

            }

        } while (choice != 10);

        sc.close();
    }
}