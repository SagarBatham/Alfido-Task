import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StudentApp {
    private static final List<StudentRecord> students = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println("1. Add student\n2. List students\n3. Exit");
            String cmd = sc.nextLine();
            switch (cmd) {
                case "1":
                    System.out.print("ID: ");
                    int id = Integer.parseInt(sc.nextLine());
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    students.add(new StudentRecord(id, name));
                    break;
                case "2":
                    students.forEach(s -> System.out.println(s));
                    break;
                case "3":
                    running = false;
                    break;
                default:
                    System.out.println("Unknown option");
            }
        }
        sc.close();
    }
}
