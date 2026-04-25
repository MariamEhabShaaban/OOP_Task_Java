import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        ChatSystem system = new ChatSystem();

        while (true) {

            System.out.println("\n===== CHAT SYSTEM =====");
            System.out.println("1. Create User");
            System.out.println("2. Send Message");
            System.out.println("3. View Messages");
            System.out.println("4. Delete Message");
            System.out.println("5. Exit");
            System.out.print("Choose: ");

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter name: ");
                    String name = input.nextLine();

                    System.out.print("Is Admin? (yes/no): ");
                    String type = input.nextLine();

                    if (type.equalsIgnoreCase("yes")) {
                        system.addUser(new AdminUser(name));
                    } else {
                        system.addUser(new RegularUser(name));
                    }

                    System.out.println("User created.");
                    break;

                case 2:
                    system.showUsers();

                    System.out.print("Sender: ");
                    String sender = input.nextLine();

                    System.out.print("Receiver (or ALL): ");
                    String receiver = input.nextLine();

                    System.out.print("Message: ");
                    String content = input.nextLine();

                    system.sendMessage(sender, receiver, content);
                    System.out.println("Message sent.");
                    break;

                case 3:
                    System.out.print("Enter username: ");
                    String user = input.nextLine();
                    system.viewMessages(user);
                    break;

                case 4:
                    System.out.print("Enter username: ");
                    String u = input.nextLine();

                    system.viewMessages(u);

                    System.out.print("Enter message number to delete: ");
                    int index = input.nextInt();
                    input.nextLine();

                    system.deleteMessage(u, index);
                    break;

                case 5:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}