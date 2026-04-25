import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Update extends JFrame implements ActionListener {
    // Components
    private JTextField idField, firstNameField, lastNameField, phoneField, emailField, addressField;
    private JButton updateButton, viewButton;
    private JTextArea displayArea;
    private JScrollPane scrollPane;
    private Connection connection;

    // Database connection details
    private static final String DB_URL = "jdbc:mysql://localhost:3306/PhoneManagementSystem";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "ESLAM@2005#amer";

    public Update() {
        setTitle("Update Information");
        setSize(600, 600);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Initialize components
        idField = new JTextField(20);
        firstNameField = new JTextField(20);
        lastNameField = new JTextField(20);
        phoneField = new JTextField(20);
        emailField = new JTextField(20);
        addressField = new JTextField(20);
        updateButton = new JButton("Update");
        viewButton = new JButton("View All");
        displayArea = new JTextArea(15, 40);
        scrollPane = new JScrollPane(displayArea);

        updateButton.addActionListener(this);
        viewButton.addActionListener(this);

        // Panel to hold input components
        JPanel inputPan = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(5, 5, 5, 5);
        inputPan.add(new JLabel("ID: "), gbc);
        gbc.gridy++;
        inputPan.add(new JLabel("First Name: "), gbc);
        gbc.gridy++;
        inputPan.add(new JLabel("Last Name: "), gbc);
        gbc.gridy++;
        inputPan.add(new JLabel("Phone: "), gbc);
        gbc.gridy++;
        inputPan.add(new JLabel("Email (Optional): "), gbc);
        gbc.gridy++;
        inputPan.add(new JLabel("Address: "), gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        gbc.anchor = GridBagConstraints.LINE_START;
        inputPan.add(idField, gbc);
        gbc.gridy++;
        inputPan.add(firstNameField, gbc);
        gbc.gridy++;
        inputPan.add(lastNameField, gbc);
        gbc.gridy++;
        inputPan.add(phoneField, gbc);
        gbc.gridy++;
        inputPan.add(emailField, gbc);
        gbc.gridy++;
        inputPan.add(addressField, gbc);

        JPanel buttonPan = new JPanel();
        buttonPan.add(updateButton);
        buttonPan.add(viewButton);

        // Panel to hold display area
        JPanel displayPanel = new JPanel();
        displayPanel.add(scrollPane);

        JPanel mainPan2 = new JPanel(new BorderLayout());
        mainPan2.add(inputPan, BorderLayout.NORTH);
        mainPan2.add(buttonPan, BorderLayout.CENTER);
        mainPan2.add(displayPanel, BorderLayout.SOUTH);

        add(mainPan2);

        // Initialize database connection
        try {
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == updateButton) {
            try {
                int id = Integer.parseInt(idField.getText());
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

                // Update entry in database
                PreparedStatement preparedStatement = connection.prepareStatement("UPDATE contacts SET first_name=?, last_name=?, phone=?, email=?, address=? WHERE id=?");
                preparedStatement.setString(1, firstName);
                preparedStatement.setString(2, lastName);
                preparedStatement.setString(3, phone);
                preparedStatement.setString(4, email);
                preparedStatement.setString(5, address);
                preparedStatement.setInt(6, id);

                int rowsUpdated = preparedStatement.executeUpdate();

                if (rowsUpdated > 0) {
                    JOptionPane.showMessageDialog(this, "Entry updated successfully!");
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to update entry!");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid ID!");
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } else if (e.getSource() == viewButton) {
            displayAllEntries();
        }
    }

    private void displayAllEntries() {
        try {
            displayArea.setText(""); // Clear text area
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT * FROM contacts");
            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String firstName = resultSet.getString("first_name");
                String lastName = resultSet.getString("last_name");
                String phone = resultSet.getString("phone");
                String email = resultSet.getString("email");
                String address = resultSet.getString("address");
                displayArea.append("ID: " + id + ", First Name: " + firstName + ", Last Name: " + lastName +
                        ", Phone: " + phone + ", Email: " + email + ", Address: " + address + "\n");
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    private boolean isValidPhoneNumber(String phoneNumber) {
        return phoneNumber.matches("\\d{11}");
    }

    private boolean isValidEmail(String email) {
        return email.contains("@");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new Update().setVisible(true);
            }
        });
    }
}
