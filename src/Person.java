public class Person {
    private String firstName;
    private String lastName;
    private int age;
    public int x;
    public static int y;

    //constructor overloading- there are 3 constructor
    //default constructor
    public Person(){
        this.firstName = null;
        this.lastName = null;
        this.age = 0;
    }

    //3 parameterized constructor
    public Person(String firstName, String lastName, int age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
    }

    //2 parameterized constructor
    public Person(String firstName, int age) {
        this.firstName = null;
        this.age = age;
    }

    public void setFirstName(String firstName){
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getAge () {
        return age;

    }

    public void displayDetails () {
            System.out.println("firstName: " + firstName);
            System.out.println("lastName: " + lastName);
            System.out.println("age: " + age);
        }

    public void displayDetails(String address){

        System.out.println("Address: " + address);
    }

    public void displayDetails(int numOfStudents){

        System.out.println("Student Number: " + numOfStudents);
        System.out.println(y);

    }
}


