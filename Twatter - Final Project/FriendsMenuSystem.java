import java.util.*;
import java.io.*;

public class FriendsMenuSystem{
    private ArrayList<User> users;
    private Scanner scanner = new Scanner(System.in);
    private Friends friendOperation = new Friends();
    private User loggedIn;

    public FriendsMenuSystem(ArrayList<User> users) {
        this.users = users;
    }

    public void start(){
        while (loggedIn == null){
            login();
        }
        showMainMenu();
    }

    private void login(){
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();

        for (User user : users){
            if (user.getUsername().equals(username) && user.getPassword().equals(password)){
                loggedIn = user;
                System.out.println("Welcome " + user.getFullName());
                return;
            }
        }
        System.out.println("Invalid login.");
    }

    private void showMainMenu() {
        while (true) {
            LinkedList<User> friends = friendOperation.getFriendsAsList(loggedIn, users);
            System.out.println("\n--- Your Friends ---");
            for (int i = 0; i < friends.size(); i++) {
                System.out.println((i + 1) + ". " + friends.get(i).getUsername());
            }

            System.out.println("\n--- Friends Menu ---");
            System.out.println((friends.size() + 1) + ". Filter Friends");
            System.out.println((friends.size() + 2) + ". Back");
            System.out.print("Choice: ");
            String input = scanner.nextLine();

            int choice;
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid!!!!!!!!!!!!!!!!!!");
                continue;
            }

            if (choice >= 1 && choice <= friends.size()) {
                User selected = friends.get(choice - 1);
                System.out.println("\n" + selected.getFullName() + "’s Friends:");

                List<User> theirFriends = new ArrayList<>();
                for (String friendId : selected.getFriendIds()) {
                    User foundFriend = null;

                    for (User user : users){
                        if (user.getUserId().equals(friendId)) {
                            foundFriend = user;
                            break;
                        }
                    }

                    if (foundFriend != null) {
                        theirFriends.add(foundFriend);
                    }
                }

                for (int i = 0; i < theirFriends.size(); i++) {
                    System.out.println((i + 1) + ". " + theirFriends.get(i).getUsername());
                }

                friendOperation.showMutualFriends(loggedIn, selected, users);

                System.out.print("\nSelect a number to add that friend (or 0 to skip): ");
                try {
                    int addChoice = Integer.parseInt(scanner.nextLine());
                    if (addChoice >= 1 && addChoice <= theirFriends.size()) {
                        User toAdd = theirFriends.get(addChoice - 1);
                        if (toAdd.getUserId().equals(loggedIn.getUserId())) {
                            System.out.println("You can't add yourself.");
                        } else if (loggedIn.getFriendIds().contains(toAdd.getUserId())) {
                            System.out.println("You're already friends with " + toAdd.getUsername());
                        } else {
                            loggedIn.addFriend(toAdd);
                            System.out.println(toAdd.getUsername() + " added to your friends.");
                        }
                    } else if (addChoice != 0) {
                        System.out.println("Invalid selection.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input.");
                }

                System.out.println("\n(Press Enter to return to menu)");
                scanner.nextLine();
            }
        }
    }

    public static ArrayList<User> loadUsers(String filename) {
        ArrayList<User> users = new ArrayList<>();
        Map<String, Set<String>> pendingFriends = new HashMap<>();

        try (Scanner scanner = new Scanner(new File(filename))) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(";");
                String[] userData = parts[0].split(",");

                User user = new User(userData[0], userData[1], userData[2],
                        userData[3], userData[4], userData[5]);
                users.add(user);
                pendingFriends.put(user.getUserId(), new HashSet<>());

                if (parts.length > 1) {
                    String[] friendIds = parts[1].split(",");
                    Collections.addAll(pendingFriends.get(user.getUserId()), friendIds);
                }
            }

            for (User user : users) {
                Set<String> friendIds = pendingFriends.get(user.getUserId());
                if (friendIds != null) {
                    for (String friendID : friendIds) {
                        User friend = findUserById(users, friendID);
                        if (friend != null) {
                            user.addFriend(friend);
                        }
                    }
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("User data file not found. Starting fresh.");
        }

        return users;
    }

    private static User findUserById(ArrayList<User> users, String userId) {
        for (User user : users) {
            if (user.getUserId().equals(userId)) {
                return user;
            }
        }
        return null;
    }
}