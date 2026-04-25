import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.ArrayList;  //This class changes the size of the list programmatically, which means that items can be added or deleted while the program is running

public class PhoneManagementSystem extends JFrame implements ActionListener {
    // Components
    private JTextField firstNameField, lastNameField, phoneField, emailField, addressField;
    private JButton addButton, deleteButton, updateButton, searchButton;
    private ArrayList<String> phoneBook;

// Database connection details
    private static final String DB_URL = "jdbc:mysql://localhost:3306/PhoneManagementSystem";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "ESLAM@2005#amer";
  
    public PhoneManagementSystem() {
        setTitle("Phone Management System");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Initialize components
        firstNameField = new JTextField(20);
        lastNameField = new JTextField(20);
        phoneField = new JTextField(20);
        emailField = new JTextField(20);
        addressField = new JTextField(20);
        addButton = new JButton("Add");
        deleteButton = new JButton("Delete");
        updateButton = new JButton("Update");
        searchButton = new JButton("Search");

        addButton.addActionListener(this);
        deleteButton.addActionListener(this);
        updateButton.addActionListener(this);
        searchButton.addActionListener(this);

        // Panel to hold components
        JPanel pan = new JPanel(new GridLayout(7, 2));
        pan.add(new JLabel("First Name: "));
        pan.add(firstNameField);
        pan.add(new JLabel("Last Name: "));
        pan.add(lastNameField);
        pan.add(new JLabel("Phone: "));
        pan.add(phoneField);
        pan.add(new JLabel("Email (Optional): "));
        pan.add(emailField);
        pan.add(new JLabel("Address: "));
        pan.add(addressField);
        pan.add(addButton);
        pan.add(deleteButton);
        pan.add(updateButton);
        pan.add(searchButton);

        add(pan);

        // Initialize phone book
        phoneBook = new ArrayList<>();
    }
 @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addButton) {
            String firstName = firstNameField.getText();
            String lastName = lastNameField.getText();
            String phone = phoneField.getText();
            String email = emailField.getText();
            String address = addressField.getText();

            // Validate phone number
            if (!isValidPhoneNumber(phone)) {
                JOptionPane.showMessageDialog(this, "Invalid phone number!");
                return;
            }

            // Validate email
            if (!email.isEmpty() && !isValidEmail(email)) {
                JOptionPane.showMessageDialog(this, "Invalid email address!");
                return;
            }
  // Add entry to database
            addEntryToDatabase(firstName, lastName, phone, email, address);

            JOptionPane.showMessageDialog(this, "Entry added successfully!");
        } else if (e.getSource() == deleteButton) {
            String phoneToDelete = phoneField.getText();

            // Delete entry from database
            deleteEntryFromDatabase(phoneToDelete);

            JOptionPane.showMessageDialog(this, "Entry deleted successfully!");
        } else if (e.getSource() == updateButton) {
            // Code to update entry
            Update updatePage = new Update();
            updatePage.setVisible(true);
        } else if (e.getSource() == searchButton) {
            // Redirect to search page
            Search searchPage = new Search();
            searchPage.setVisible(true);
        }
    }
     private boolean isValidPhoneNumber(String phoneNumber) {
        return phoneNumber.matches("\\d{11}");
    }

    private boolean isValidEmail(String email) {
        return email.contains("@");
    }

    private void addEntryToDatabase(String firstName, String lastName, String phone, String email, String address) {
        try (Connection connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            String query = "INSERT INTO contacts (first_name, last_name, phone, email, address) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, firstName);
            preparedStatement.setString(2, lastName);
            preparedStatement.setString(3, phone);
            preparedStatement.setString(4, email);
            preparedStatement.setString(5, address);
            preparedStatement.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
      private void deleteEntryFromDatabase(String phoneToDelete) {
        try (Connection connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            String query = "DELETE FROM contacts WHERE phone=?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, phoneToDelete);
            preparedStatement.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new PhoneManagementSystem().setVisible(true);
            }
        });
    }
}
