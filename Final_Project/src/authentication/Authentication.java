package Authentifiaction;
import UserManagement.*;
import java.util.*;
public class Authentication {
    private static User loggedInUser;

    public static boolean login(List<User> users, String username, String password) {
        for (User u : users) {
            if (u.getUsername().equals(username) && u.authenticate(password)) {
                loggedInUser = u;
                System.out.println("Logged in as " + username);
                Logger.getInstance().log("User " + username + " logged in.");
                return true;
            }
        }
        System.out.println("Invalid credentials for " + username);
        Logger.getInstance().log("Failed login attempt for username " + username);
        return false;

    }
    public static void logout() {
        if (loggedInUser != null) {
            Logger.getInstance().log("User " + loggedInUser.getUsername() + " logged out.");
            System.out.println("Logged out " + loggedInUser.getUsername());
            loggedInUser = null;
        } else {
            System.out.println("No user is currently logged in.");
        }
    }
}
