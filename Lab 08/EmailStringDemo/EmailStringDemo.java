import java.util.Scanner;

// Demonstrates the commonly used String methods on an email address
public class EmailStringDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter email address: ");
        String email = sc.nextLine();
        System.out.print("Enter prefix: ");
        String prefix = sc.nextLine();
        System.out.print("Enter sequence to search: ");
        String sequence = sc.nextLine();
        System.out.print("Enter second email address: ");
        String email2 = sc.nextLine();

        System.out.println();

        // 1. Length of the email
        System.out.println("1. Length         : " + email.length());

        // 2. Username (part before @)
        int at = email.indexOf('@');
        System.out.println("2. Username       : " + email.substring(0, at));

        // 3. Domain (part after @) and validity check
        String domain = email.substring(at + 1);
        System.out.println("3. Domain         : " + domain);
        if (domain.equals("bmsce.ac.in")) {
            System.out.println("   Valid BMSCE email");
        } else {
            System.out.println("   Not a BMSCE email");
        }

        // 4. Convert to lowercase
        System.out.println("4. Lowercase      : " + email.toLowerCase());

        // 5. Starts with the given prefix
        System.out.println("5. startsWith(" + prefix + ") : " + email.startsWith(prefix));

        // 6. Ends with the valid domain
        System.out.println("6. endsWith(bmsce.ac.in) : " + email.endsWith("bmsce.ac.in"));

        // 7. Replace the domain
        System.out.println("7. Updated Email  : " + email.replace("bmsce.ac.in", "cse.bmsce.ac.in"));

        // 8. Contains a sequence
        System.out.println("8. contains(" + sequence + ") : " + email.contains(sequence));

        // 9. Remove leading and trailing spaces
        System.out.println("9. Trimmed Email  : " + email.trim());

        // 10. Compare two emails ignoring case
        System.out.println("10. Same email (ignoring case) : " + email.equalsIgnoreCase(email2));

        sc.close();
    }
}
