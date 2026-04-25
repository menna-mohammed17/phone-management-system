
package TelephoneBook;

import java.awt.*;
import java.sql.*;

public class ConnectionClass
{
    Connection con;
    Statement stm;
    
    ConnectionClass()
    {
    try
    {
    Class.forName("com.mysql.cj.jdbc.Driver");
    con=DriverManager.getConnection("jdbc:mysql://localhost:3306/TelephoneBookInterface","root","ESLAM@2005#amer");
    stm=con.createStatement();
    System.out.println("CONNECTION DONE");
    }
    catch(Exception ex)
    {                            
    ex.printStackTrace();
    System.out.println("CONNECTION NOT DONE");
    }
    }
  public static void main (String[] args)
  {
   new ConnectionClass(); 
    }
}
