
import java.util.ArrayList;
import java.util.Scanner;

public class  StudentTest{
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    static int nextId = 1;
    
    public static void main(String[] args) {
        System.out.println("----------------------------------");
        System.out.println("Student Record Management System");
        System.out.println("----------------------------------");

        while(true) {
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Choose: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch(choice) {
                case 1: addStudent(); break;
                case 2: viewStudents(); break;
                case 3: updateStudent(); break;
                case 4: deleteStudent(); break;
                case 5: System.out.println("Exiting..."); return;
                default: System.out.println("Invalid choice!");
            }
        }
    }
    
    static void addStudent() {
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter marks: ");
        double marks = scanner.nextDouble();
        
        students.add(new Student(nextId, name, marks));
        System.out.println("Student added! ID: " + nextId);
        nextId++;
        System.out.println();
    }
    
    static void viewStudents() {
        if(students.isEmpty()) {
            System.out.println("No students!");
            System.out.println();
            return;
        }
        
        for(Student s : students) {
            System.out.println("ID: " + s.getsId() + " Name: " + s.getName() + " Marks: " + s.getMarks());
        }
        System.out.println();
    }
    
    static void updateStudent() {
        System.out.print("Enter student ID to update: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        
        for(Student s : students) {
            if(s.getsId() == id) {
                System.out.print("Enter new name: ");
                s.setName(scanner.nextLine());
                System.out.print("Enter new marks: ");
                s.setMarks(scanner.nextDouble());
                System.out.println("Updated!");
                return;
            }
        }
        System.out.println("Student not found!");
        System.out.println();

    }
    
    static void deleteStudent() {
        System.out.print("Enter student ID to delete: ");
        int id = scanner.nextInt();
        
        for(int i = 0; i < students.size(); i++) {
            if(students.get(i).getsId() == id) {
                students.remove(i);
                System.out.println("Deleted!");
                return;
            }
        }
        System.out.println("Student not found!");

    }
}