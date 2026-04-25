import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Search extends JFrame implements ActionListener {
    // Components
    private JTextField lastNameField;
    private JButton searchButton;
    private Connection connection;

    public Search() {
        setTitle("Search");
        setSize(400, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Initialize components
        lastNameField = new JTextField(20);
        searchButton = new JButton("Search");

        // Add action listener
        searchButton.addActionListener(this);

        // Panel to hold components
        JPanel pan = new JPanel(new GridLayout(2, 2));
        pan.add(new JLabel("Last Name: "));
        pan.add(lastNameField);
        pan.add(searchButton);

        add(pan);
        
        // Connect to database
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/PhoneManagementSystem";
            String username = "root";
            String password = "ESLAM@2005#amer";
            connection = DriverManager.getConnection(url, username, password);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == searchButton) {
            String lastName = lastNameField.getText();

            // Search by last name
            try {
                PreparedStatement statement = connection.prepareStatement("SELECT * FROM contacts WHERE last_name = ?");
                statement.setString(1, lastName);
                ResultSet resultSet = statement.executeQuery();

                // Display search results
                StringBuilder sb = new StringBuilder();
                sb.append("Search Results:\n");
                sb.append("ID\tFirst Name\tLast Name\tPhone\tEmail\tAddress\n");
                while (resultSet.next()) {
                    int id = resultSet.getInt("id");
                    String resultFirstName = resultSet.getString("first_name");
                    String resultLastName = resultSet.getString("last_name");
                    String phone = resultSet.getString("phone");
                    String email = resultSet.getString("email");
                    String address = resultSet.getString("address");

                    sb.append(id).append("\n").append(resultFirstName).append("\n").append(resultLastName).append("\n")
                            .append(phone).append("\n").append(email).append("\n").append(address).append("\n");
                }

                JOptionPane.showMessageDialog(this, sb.toString());

            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new Search().setVisible(true);
            }
        });
    }
}
