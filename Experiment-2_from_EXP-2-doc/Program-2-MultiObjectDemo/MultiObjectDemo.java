public class MultiObjectDemo {
    public static void main(String[] args) {
        Student s1 = new Student(101, "Shiva", 95);
        Student s2 = new Student(102, "Arjun", 90);
        Student s3 = new Student(103, "Gayatri", 88);

        Student s4 = s1;

        s1.display();
        s2.display();
        s3.display();

        System.out.println("s4 refers to: " + s4.name);
    }
}
