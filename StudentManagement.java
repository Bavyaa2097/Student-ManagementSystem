import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();
        int choice;

        do {

            System.out.println("\n=================================");
            System.out.println("     STUDENT MANAGEMENT SYSTEM");
            System.out.println("=================================");

            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("\nEnter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

    case 1:
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        boolean exists = false;

for (Student st : students) {
    if (st.getStudentId() == id) {
        exists = true;
        break;
    }
}

if (exists) {
    System.out.println("Student ID already exists!");
    break;
}

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        Student s = new Student(id, name, age, department);
        students.add(s);

        System.out.println("Student Added Successfully!");
        break;

    case 2:
        if (students.isEmpty()) {
            System.out.println("No Students Found!");
        } else {
            System.out.println("--- STUDENT DETAILS ---");

            for (Student student : students) {
                student.displayStudent();
            }
        }
        break;

    case 3: {
    System.out.print("Enter Student ID to search: ");
    int searchId = sc.nextInt();

    boolean found = false;

    for (Student student : students) {
        if (student.getStudentId() == searchId) {
            System.out.println("Student Found!");
            student.displayStudent();
            found = true;
            break;
        }
    }

    if (!found) {
        System.out.println("Student Not Found!");
    }

    break;
}

    case 4: {
    System.out.print("Enter Student ID to update: ");
    int updateId = sc.nextInt();
    sc.nextLine();

    boolean found = false;

    for (Student student : students) {
        if (student.getStudentId() == updateId) {

            System.out.print("Enter New Name: ");
            student.setName(sc.nextLine());

            System.out.print("Enter New Age: ");
            student.setAge(sc.nextInt());
            sc.nextLine();

            System.out.print("Enter New Department: ");
            student.setDepartment(sc.nextLine());

            System.out.println("Student Updated Successfully!");
            found = true;
            break;
        }
    }

    if (!found) {
        System.out.println("Student Not Found!");
    }

    break;
}

    case 5: {
    System.out.print("Enter Student ID to delete: ");
    int deleteId = sc.nextInt();

    boolean found = false;

    for (int i = 0; i < students.size(); i++) {
        if (students.get(i).getStudentId() == deleteId) {
            students.remove(i);
            System.out.println("Student Deleted Successfully!");
            found = true;
            break;
        }
    }

    if (!found) {
        System.out.println("Student Not Found!");
    }

    break;
}

    case 6:
        System.out.println("Thank you!");
        break;

    default:
        System.out.println("Invalid Choice!");
}
        } while (choice != 6);

        sc.close();
    }
}