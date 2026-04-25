import javax.swing.*;         //This imports all the Swing library classes that contain the graphical components like JFrame, JPanel, JButton, and others.
import java.awt.*;             //This imports the java.awt classes which contain the basic components for designing GUIs.
import java.awt.event.*;       //This imports the java.awt.event classes which contain the components needed to handle events such as ActionListener.
import java.sql.*;             //This imports java.sql classes that contain functions to manipulate databases.

public class RegistrationForm extends JFrame implements ActionListener {
    /*
    [extends JFrame] I made it extend the JFrame class to have program window properties.
    [ActionListener] I added an ActionListener so that the program can listen for events directed at it
    */
    
// Components
    
    /*
    I will set the access type to [private]
    to make this item inaccessible from outside the class
    (because it is sensitive data).
    */
    private JTextField emailField;
    private JPasswordField passwordField;
    private JButton registerButton;
    private Connection connection; //This variable represents a connection to the database
//These are variables that represent the email, password and register button input fields respectively.
  public RegistrationForm() {
        setTitle("Registration");                //Title the window as "Registration".
        setSize(400, 200);                       //The window size is 400 wide and 200 high
        setDefaultCloseOperation(EXIT_ON_CLOSE); //The program terminates automatically when the window is closed.
        setLocationRelativeTo(null);            //Sets the window location to be in the center of the screen.
 
        // Initialize components - [تهيئة النافذة]
        emailField = new JTextField(20);          //Creates a new email input text box with a width equal to 20 characters.
        passwordField = new JPasswordField(20);    //Creates a new text box for password entry with a width equal to 20 characters.
        registerButton = new JButton("Register");  //Creates a new button with title "Register".

        // Add action listener
        registerButton.addActionListener(this);
  
  // Panel to hold components - [تنظيم شكل النافذة]
        JPanel pan = new JPanel(new GridLayout(3, 2));
        pan.add(new JLabel("Email: "));      //Create a JLabel item displaying the phrase "Email"
        pan.add(emailField);                 //Add a text box for entering email (emailField) to the panel.
        pan.add(new JLabel("Password: "));   //Add a JLabel element to display the phrase "Password"
        pan.add(passwordField);              //Add a text box to enter the password (passwordField) to the panel.
        pan.add(registerButton);             //Add a registerButton to the panel.

        add(pan);
   /* Connecting to the database
       Initialize and create a connection with the MySQL database
        */
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/login";  //This specifies the location of the database, its port, and the name of the database to connect to
            String username = "root"; 
            String password = "ESLAM@2005#amer";
            connection = DriverManager.getConnection(url, username, password); //These establish the actual connection with the database using the specified information
        } catch (Exception e) {
            e.printStackTrace();  
//This is to help diagnose and resolve the problem.
        }
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == registerButton) {
            String email = emailField.getText();
            String password = new String(passwordField.getPassword());
  
            if (!email.contains("@")) {   // Check if email contains @ symbol
                JOptionPane.showMessageDialog(this, "Invalid email format! Please include '@' symbol.");
                return; // Stop registration process
            }

            // Register user
            try {
                PreparedStatement statement = connection.prepareStatement("INSERT INTO users (email, password) VALUES (?, ?)");  //To insert new data into the (users) table, metatags { ?} are used to represent variables whose values ​​will be entered later.
                statement.setString(1, email);
                statement.setString(2, password);
                int rowsInserted = statement.executeUpdate();

                if (rowsInserted > 0) {     //Check whether the insertion process was successful or not
                    JOptionPane.showMessageDialog(this, "Registration successful");
                    // Redirect to PhoneManagementSystem page
                    new PhoneManagementSystem().setVisible(true);
                    this.dispose(); // Close registration page
                } else {
                    JOptionPane.showMessageDialog(this, "Registration failed");
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new RegistrationForm().setVisible(true);  //This means that the window representing the registration form will appear on the screen to the user.
            } //This section of code is the starting point for running the application.
        });
    }
}
  