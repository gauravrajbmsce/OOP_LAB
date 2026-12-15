import java.util.Scanner;

// Generic class with two type parameters
class PatientRecord<T1, T2> {
    private T1 patientId;
    private T2 doctorAssigned;

    public PatientRecord(T1 patientId, T2 doctorAssigned) {
        this.patientId = patientId;
        this.doctorAssigned = doctorAssigned;
    }

    public void displayRecord() {
        System.out.println("Patient ID      : " + patientId);
        System.out.println("Doctor Assigned : " + doctorAssigned);
    }
}

public class GenericsDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Record 1: alphanumeric patient ID (String)
        System.out.print("Enter alphanumeric Patient ID: ");
        String id1 = sc.nextLine();
        System.out.print("Enter Doctor Name: ");
        String doc1 = sc.nextLine();

        // Record 2: numeric patient ID (Integer)
        System.out.print("Enter numeric Patient ID: ");
        int id2 = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Doctor Name: ");
        String doc2 = sc.nextLine();

        PatientRecord<String, String> p1 = new PatientRecord<>(id1, doc1);
        PatientRecord<Integer, String> p2 = new PatientRecord<>(id2, doc2);

        System.out.println("\n--- Patient Record 1 ---");
        p1.displayRecord();
        System.out.println("\n--- Patient Record 2 ---");
        p2.displayRecord();

        sc.close();
    }
}
