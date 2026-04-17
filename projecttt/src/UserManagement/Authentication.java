import java.util.List;

public class Authentication {
    private static User loggedInUser;

    public static boolean login(List<User> users,String username,String password){
        for(User u : users){
            if(u.getUserName().equals(username) && u.authenticate(password)){
                loggedInUser = u;
                System.out.println("Logged in as  " + username);
                return true;
            }
        }
        System.out.println("Login failed for " + username);
        return false;
    }

    public static void Logout(){
        if(loggedInUser != null){
            System.out.println("Logged out " + loggedInUser.getUserName());
            loggedInUser = null;
        }
    }
    public static User getLoggedInUser() {
        return loggedInUser;
    }

}
