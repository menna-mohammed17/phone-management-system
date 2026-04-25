import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class DisplayContactsGUI extends JFrame {
    // Database connection details
    private static final String DB_URL = "jdbc:mysql://localhost:3306/PhoneManagementSystem";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "ESLAM@2005#amer";

    private JTextArea textArea;

    public DisplayContactsGUI() {
        setTitle("Display Contacts");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        textArea = new JTextArea();
        textArea.setEditable(false);

        JButton displayButton = new JButton("Display Data");
        displayButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                displayContacts();
            }
        });

        JScrollPane scrollPane = new JScrollPane(textArea);
        add(displayButton, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void displayContacts() {
        try (Connection connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             Statement statement = connection.createStatement()) {

            // Execute SQL query to select all records from "contacts" table
            String query = "SELECT * FROM contacts";
            ResultSet resultSet = statement.executeQuery(query);

            // Display the results in the text area
            StringBuilder sb = new StringBuilder();
            sb.append("Contacts:\n");
            sb.append("ID\tFirst Name\nLast Name\nPhone\nEmail\nAddress\n");
            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String firstName = resultSet.getString("first_name");
                String lastName = resultSet.getString("last_name");
                String phone = resultSet.getString("phone");
                String email = resultSet.getString("email");
                String address = resultSet.getString("address");

                sb.append(id).append("\t").append(firstName).append("\t").append(lastName).append("\t")
                        .append(phone).append("\t").append(email).append("\t").append(address).append("\n");
            }

            textArea.setText(sb.toString());

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DisplayContactsGUI().setVisible(true));
    }
}
