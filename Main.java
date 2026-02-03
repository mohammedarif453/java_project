import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Roll No: ");
                    int roll = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Marks: ");
                    double marks = sc.nextDouble();
                    manager.addStudent(new Student(roll, name, marks));
                    break;

                case 2:
                    manager.viewStudents();
                    break;

                case 3:
                    System.out.print("Enter Roll No: ");
                    Student s = manager.searchStudent(sc.nextInt());
                    if (s != null)
                        System.out.println("Found: " + s.getName());
                    else
                        System.out.println("Student not found.");
                    break;

                case 4:
                    System.out.print("Roll No to delete: ");
                    manager.deleteStudent(sc.nextInt());
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }
}
