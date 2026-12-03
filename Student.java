public class Student {

    String name;
    int grade;
    int age;
    int reportCard;
    public Student(int age, String name, int grade, int reportCard) {
        this.grade = grade;
        this.name = name;
        this.age = age;
        this.reportCard = reportCard;
    }

    public static void main(String[] args) {
    Student s = new Student(10, "John", 5, 85);
    System.out.println("Next Grade:" + s.getNextGrade());
    System.out.println("Changed Age:" + s.changeAge());
    System.out.println("Changed Name:" + s.changeName());
    System.out.println("Report Card Grade:" + s.getReportCard());
    }

    public int getNextGrade() {
        return this.grade + 1;
    }
    public String changeName() {
        return this.name = "Bob";
    }
    public int changeAge() {
        return this.age + 1;
    }
    public char getReportCard() {
        if (this.reportCard >= 90) {
            return 'A';
        } else if (this.reportCard >= 80) {
            return 'B';
        } else if (this.reportCard >= 70) {
            return 'C';
        } else if (this.reportCard >= 60) {
            return 'D';
        } else {
            return 'F';
        }
    }

}
