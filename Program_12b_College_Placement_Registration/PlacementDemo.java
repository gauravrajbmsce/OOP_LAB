import java.util.*;

class Student {
    String USN;
    String Name;
    String Branch;
    double CGPA;

    Student(String usn, String name, String branch, double cgpa) {
        USN = usn;
        Name = name;
        Branch = branch;
        CGPA = cgpa;
    }

    void display() {
        System.out.println("USN: " + USN);
        System.out.println("Name: " + Name);
        System.out.println("Branch: " + Branch);
        System.out.println("CGPA: " + CGPA);
        System.out.println("----------------------");
    }
}

public class PlacementDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Student> students = new ArrayList<>();
        HashMap<String, Student> map = new HashMap<>();

        int choice;

        do {
            System.out.println("\n--- PLACEMENT MENU ---");
            System.out.println("1. Register Student");
            System.out.println("2. Search by USN");
            System.out.println("3. Remove Student");
            System.out.println("4. Display All Students");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter USN: ");
                    String usn = sc.nextLine();

                    if (map.containsKey(usn)) {
                        System.out.println("Student already registered");
                        break;
                    }

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Branch: ");
                    String branch = sc.nextLine();

                    System.out.print("Enter CGPA: ");
                    double cgpa = sc.nextDouble();
                    sc.nextLine();

                    Student s = new Student(usn, name, branch, cgpa);
                    students.add(s);
                    map.put(usn, s);

                    System.out.println("Student registered successfully");
                    break;

                case 2:
                    System.out.print("Enter USN to search: ");
                    usn = sc.nextLine();

                    if (map.containsKey(usn))
                        map.get(usn).display();
                    else
                        System.out.println("Student not found");
                    break;

                case 3:
                    System.out.print("Enter USN to remove: ");
                    usn = sc.nextLine();

                    Student removed = map.remove(usn);

                    if (removed != null) {
                        students.remove(removed);
                        System.out.println("Student removed");
                    } else {
                        System.out.println("Student not found");
                    }
                    break;

                case 4:
                    if (students.isEmpty()) {
                        System.out.println("No students registered");
                    } else {
                        Iterator<Student> it = students.iterator();

                        while (it.hasNext()) {
                            Student st = it.next();
                            st.display();
                        }
                    }
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 5);

        sc.close();
    }
}
