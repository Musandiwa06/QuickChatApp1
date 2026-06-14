import javax.swing.JOptionPane;

public class LoginGUI {

    public static void main(String[] args) {

        Login obj = new Login();

        // REGISTER
        String username = JOptionPane.showInputDialog("Enter username:");
        String password = JOptionPane.showInputDialog("Enter password:");
        String cell = JOptionPane.showInputDialog("Enter cell number:");

        String registerMessage = obj.registerUser(username, password, cell);
        JOptionPane.showMessageDialog(null, registerMessage);

        // LOGIN ONLY IF REGISTERED
        if (registerMessage.equals("User successfully registered.")) {

            String loginUser = JOptionPane.showInputDialog("Enter username:");
            String loginPass = JOptionPane.showInputDialog("Enter password:");

            boolean status = obj.loginUser(loginUser, loginPass);

            String firstName = JOptionPane.showInputDialog("Enter first name:");
            String lastName = JOptionPane.showInputDialog("Enter last name:");

            String message = obj.returnLoginStatus(status, firstName, lastName);

            JOptionPane.showMessageDialog(null, message);
        }
    }
}