package myproject;

// Assuming UserLogin extends JFrame or another GUI component

public class LoginandSignupJava{

    // This class manages the app's behavior
    //private UserLogin guiFrame;

    public LoginandSignupJava() {
        //guiFrame = new UserLogin(); // Initialize GUI
    }

    public void launch() {
        UserLogin guiFrame = new UserLogin();
        guiFrame.setVisible(true); // Make GUI visible
        guiFrame.pack();           // Adjust size
        guiFrame.setLocationRelativeTo(null); // Center the window
    }

    public static void main(String[] args) {
        LoginandSignupJava app = new LoginandSignupJava(); // Create app instance
        app.launch(); // Launch the app
    }
}