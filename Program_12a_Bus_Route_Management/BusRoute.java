import java.util.LinkedList;
import java.util.Scanner;

public class BusRoute {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<String> stops = new LinkedList<>();

        int choice;
        String name;
        int position;

        do {
            System.out.println("\n--- BUS ROUTE MENU ---");
            System.out.println("1. Add at Beginning");
            System.out.println("2. Add at End");
            System.out.println("3. Add at Position");
            System.out.println("4. Remove by Name");
            System.out.println("5. Remove by Position");
            System.out.println("6. Search Stop");
            System.out.println("7. Display Route");
            System.out.println("8. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter stop: ");
                    name = sc.nextLine();
                    stops.addFirst(name);
                    System.out.println("Stop added");
                    break;

                case 2:
                    System.out.print("Enter stop: ");
                    name = sc.nextLine();
                    stops.addLast(name);
                    System.out.println("Stop added");
                    break;

                case 3:
                    System.out.print("Enter stop: ");
                    name = sc.nextLine();

                    System.out.print("Enter position (0-based): ");
                    position = sc.nextInt();

                    if (position >= 0 && position <= stops.size()) {
                        stops.add(position, name);
                        System.out.println("Stop added");
                    } else {
                        System.out.println("Invalid position");
                    }
                    break;

                case 4:
                    System.out.print("Enter stop to remove: ");
                    name = sc.nextLine();

                    if (stops.remove(name))
                        System.out.println("Stop removed");
                    else
                        System.out.println("Stop not found");
                    break;

                case 5:
                    System.out.print("Enter position: ");
                    position = sc.nextInt();

                    if (position >= 0 && position < stops.size()) {
                        System.out.println("Removed: " +
                            stops.remove(position));
                    } else {
                        System.out.println("Invalid position");
                    }
                    break;

                case 6:
                    System.out.print("Enter stop to search: ");
                    name = sc.nextLine();

                    if (stops.contains(name))
                        System.out.println("Stop found at position: " +
                            stops.indexOf(name));
                    else
                        System.out.println("Stop not found");
                    break;

                case 7:
                    System.out.println("Bus Route: " + stops);
                    break;

                case 8:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 8);

        sc.close();
    }
}
