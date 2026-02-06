public class UserDatabase {

    public static String username = "FirstNameLastName";
    public static String password = "FirstName123456";

    public static void register(String user, String pass){
        username = user;
        password = pass;
    }

    public static boolean login(String user, String pass){
        return user.equals(username) && pass.equals(password);
    }
}