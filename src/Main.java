public class Main {
    public static void main(String[] args) {
        Person p = new Person("Lasani",20);
        p.displayDetails();
        p.displayDetails("Colombo");
        p.displayDetails(35);


        Postgraduate s = new Postgraduate("Lasani", 20, 001, "201");
        s.displayDetails();

        // incorrect ----   Student sp = new Person();

        Person ps = new Student("Lasani", 20, 001);

        Person.y = 56;
        System.out.println(Person.y);

        p.x = 45;
        p.y = 4;
        System.out.println(p.x + ", " + p.y);

        Person p2 = new Person();
        p2.x = 67;
        p2.y = 7;
        System.out.println(p2.x + ", " + p2.y);

        System.out.println(p.x + ", " + p.y);
    }
}
