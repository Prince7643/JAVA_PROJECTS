public class Student {

    private int rollNo;
    private String name;
    private int maths;
    private int java;
    private int dsa;

    // Constructor
    public Student(int rollNo, String name, int maths, int java, int dsa) {
        this.rollNo = rollNo;
        this.name = name;
        this.maths = maths;
        this.java = java;
        this.dsa = dsa;
    }

    // Getters
    public int getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }

    public int getMaths() {
        return maths;
    }

    public int getJava() {
        return java;
    }

    public int getDsa() {
        return dsa;
    }

    // Setters
    public void setMaths(int maths) {
        this.maths = maths;
    }

    public void setJava(int java) {
        this.java = java;
    }

    public void setDsa(int dsa) {
        this.dsa = dsa;
    }

    // Calculate total
    public int getTotal() {
        return maths + java + dsa;
    }

    // Calculate percentage
    public double getPercentage() {
        return getTotal() / 3.0;
    }

    // Calculate grade
    public String getGrade() {
        double percentage = getPercentage();

        if (percentage >= 90)
            return "A+";
        else if (percentage >= 80)
            return "A";
        else if (percentage >= 70)
            return "B";
        else if (percentage >= 60)
            return "C";
        else if (percentage >= 50)
            return "D";
        else
            return "F";
    }

    // Display student
    public void display() {
        System.out.println("----------------------------------------");
        System.out.println("Roll No    : " + rollNo);
        System.out.println("Name       : " + name);
        System.out.println("Maths      : " + maths);
        System.out.println("Java       : " + java);
        System.out.println("DSA        : " + dsa);
        System.out.println("Total      : " + getTotal() + "/300");
        System.out.printf("Percentage : %.2f%%\n", getPercentage());
        System.out.println("Grade      : " + getGrade());
        System.out.println("----------------------------------------");
    }
}