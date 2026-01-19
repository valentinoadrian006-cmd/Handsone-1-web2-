package tanpadi.notifier;

public class UserService {
    public void registerUser(String name) {
        System.out.println("User registered: " + name);
        System.out.println("Sending email to " + name);
    }
}
