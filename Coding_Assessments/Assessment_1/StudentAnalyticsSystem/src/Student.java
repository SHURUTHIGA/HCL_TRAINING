public class Student {

    private int studentId;
    private String studentName;
    private String department;
    private int semester;
    private double mark1;
    private double mark2;
    private double mark3;

    public Student(int studentId, String studentName, String department,
                   int semester, double mark1, double mark2, double mark3) {

        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
        this.semester = semester;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getDepartment() {
        return department;
    }

    public int getSemester() {
        return semester;
    }

    public double getMark1() {
        return mark1;
    }

    public double getMark2() {
        return mark2;
    }

    public double getMark3() {
        return mark3;
    }

    public double getTotalMarks() {
        return mark1 + mark2 + mark3;
    }

    public double getAverage() {
        return getTotalMarks() / 3;
    }

    @Override
    public String toString() {
        return "ID=" + studentId +
                ", Name=" + studentName +
                ", Dept=" + department +
                ", Sem=" + semester +
                ", Marks=(" + mark1 + ", " + mark2 + ", " + mark3 + ")" +
                ", Total=" + getTotalMarks() +
                ", Average=" + String.format("%.2f", getAverage());
    }
}