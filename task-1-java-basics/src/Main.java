public class Main {
    public static void main(String[] args) {
        Person p = new Person("Alice", 30);
        Student s = new Student("Bob", 20, "Computer Science");

        System.out.println(p.describe());
        System.out.println(s.describe());

        // Polymorphism example
        Person p2 = new Student("Charlie", 22, "Mathematics");
        System.out.println(p2.describe());
    }
}
