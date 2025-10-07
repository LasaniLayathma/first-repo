public class Student extends Person {
    private int studentNo;

    public Student(String firstName ,int age, int studentNo) {
        super(firstName, age); // call the constructors with super() keyword
        this.studentNo = studentNo;
    }

    public int getStudentNo() {
        return studentNo;
    }

    @Override
    public void displayDetails(){
        super.displayDetails();
        System.out.println("Research Area");
    }
}
