import java.util.Scanner;

// Enumeration for the result status
enum Result {
    PASS, FAIL, ABSENT
}

class Student {
    private String usn;
    private String name;
    private Integer marks;      // Wrapper class instead of primitive int
    private Result status;

    public Student(String usn, String name, int rawMarks) {
        this.usn = usn;
        this.name = name;
        this.marks = rawMarks;  // Autoboxing: int -> Integer
        this.status = findResult();
    }

    // Decide the result; marks of -1 means the student was absent
    private Result findResult() {
        int m = marks;          // Unboxing: Integer -> int
        if (m == -1) {
            return Result.ABSENT;
        } else if (m >= 40) {
            return Result.PASS;
        } else {
            return Result.FAIL;
        }
    }

    public void displayResult() {
        System.out.println("\n--- Examination Result ---");
        System.out.println("USN    : " + usn);
        System.out.println("Name   : " + name);
        if (status == Result.ABSENT) {
            System.out.println("Marks  : N/A");
        } else {
            System.out.println("Marks  : " + marks);
        }
        System.out.println("Result : " + status);
    }
}

public class ExamResultSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter USN: ");
        String usn = sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Marks (-1 if absent): ");
        int marks = sc.nextInt();

        Student s = new Student(usn, name, marks);
        s.displayResult();

        sc.close();
    }
}
