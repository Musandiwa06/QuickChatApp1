import java.util.Scanner;
import java.util.regex.Pattern;

public class Login {

    private String storedUsername;
    private String storedPassword;
    private String storedCell;

    // 1. Username check
    public boolean checkUserName(String username) {
        return username.contains("_") && username.length() <= 5;
    }

    // 2. Password check
    public boolean checkPasswordComplexity(String password) {
        boolean length = password.length() >= 8;
        boolean capital = password.matches(".*[A-Z].*");
        boolean number = password.matches(".*[0-9].*");
        boolean special = password.matches(".*[^a-zA-Z0-9].*");

        return length && capital && number && special;
    }

    // 3. Cell phone check (South Africa +27)
    public boolean checkCellPhoneNumber(String cell) {
        return Pattern.matches("^\\+27\\d{9}$", cell);
    }

    // 4. Register user
    public String registerUser(String username, String password, String cell) {

        if (!checkUserName(username)) {
            return "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.";
        }

        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }

        if (!checkCellPhoneNumber(cell)) {
            return "Cell phone number incorrectly formatted or does not contain international code.";
        }

        // store details if correct
        storedUsername = username;
        storedPassword = password;
        storedCell = cell;

        return "User successfully registered.";
    }

    // 5. Login user
    public boolean loginUser(String username, String password) {
        return username.equals(storedUsername) && password.equals(storedPassword);
    }

    // 6. Return login status
    public String returnLoginStatus(boolean loginStatus, String firstName, String lastName) {
        if (loginStatus) {
            return "Welcome " + firstName + " " + lastName + ", it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Login obj = new Login();

        System.out.println("=== REGISTER ===");

        System.out.print("Enter username: ");
        String username = input.nextLine();

        System.out.print("Enter password: ");
        String password = input.nextLine();

        System.out.print("Enter cell number : ");
        String cell = input.nextLine();

        String registerMessage = obj.registerUser(username, password, cell);
        System.out.println(registerMessage);

        // Only login if registration was successful
        if (registerMessage.equals("User successfully registered.")) {

            System.out.println("\n=== LOGIN ===");

            System.out.print("Enter username: ");
            String loginUser = input.nextLine();

            System.out.print("Enter password: ");
            String loginPass = input.nextLine();

            boolean status = obj.loginUser(loginUser, loginPass);

            System.out.print("Enter first name: ");
            String firstName = input.nextLine();

            System.out.print("Enter last name: ");
            String lastName = input.nextLine();

            System.out.println(obj.returnLoginStatus(status, firstName, lastName));
        }

        input.close();
    }
}