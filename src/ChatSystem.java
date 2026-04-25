import java.util.ArrayList;

public class ChatSystem {

    private ArrayList<User> users = new ArrayList<>();
    private ArrayList<Message> messages = new ArrayList<>();

    /* -------- USERS -------- */

    public void addUser(User user) {
        users.add(user);
    }

    public User findUser(String name) {
        for (User u : users) {
            if (u.getName().equalsIgnoreCase(name)) {
                return u;
            }
        }
        return null;
    }

    public void showUsers() {
        System.out.println("\nUsers:");
        for (User u : users) {
            System.out.println("- " + u.getName() + (u.isAdmin() ? " (Admin)" : ""));
        }
    }

    /* -------- MESSAGES -------- */

    public void sendMessage(String senderName, String receiverName, String content) {
        User sender = findUser(senderName);

        if (sender == null) return;

        // Admin broadcast
        if (sender.isAdmin() && receiverName.equalsIgnoreCase("ALL")) {
            for (User u : users) {
                if (!u.getName().equalsIgnoreCase(senderName)) {
                    messages.add(new Message(senderName, u.getName(), content));
                }
            }
            return;
        }

        messages.add(new Message(senderName, receiverName, content));
    }

    public void viewMessages(String username) {
        System.out.println("\nMessages for " + username + ":");

        boolean found = false;

        for (Message m : messages) {
            if (m.getReceiver().equalsIgnoreCase(username)) {
                System.out.println("From " + m.getSender() + ": " + m.getContent());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No messages.");
        }
    }

    /* -------- DELETE MESSAGE -------- */

    public void deleteMessage(String username, int index) {
        ArrayList<Integer> userMessages = new ArrayList<>();

        for (int i = 0; i < messages.size(); i++) {
            if (messages.get(i).getReceiver().equalsIgnoreCase(username)) {
                userMessages.add(i);
            }
        }

        if (index < 1 || index > userMessages.size()) {
            System.out.println("Invalid message number.");
            return;
        }

        int realIndex = userMessages.get(index - 1);
        messages.remove(realIndex);

        System.out.println("Message deleted.");
    }
}