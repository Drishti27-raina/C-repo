
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Conn {
    
    public Connection c;//Connection is an interface from java.sql.c stores the connection between Java and MySQL.
    public Statement s;//Statement is also an interface from java.sql.s is used to execute SQL queries.


    //all setup inside constructor so as soon as object creates connection builds up
    public Conn() {
        try {
            
            Class.forName("com.mysql.cj.jdbc.Driver");//optional

            
            c = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/BANK_MANAGEMENT_SYSTEM",
                "root",
                "root"
            );

            
            s = c.createStatement();

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver nahi mila: " + e.getMessage());//it gives one line error
        } catch (SQLException e) {
            System.out.println("Database connection mein error: " + e.getMessage());
        }
    }

    // Connection close method(good programming practice)
    //usually auto cleanup when we close or app
    public void closeConnection() {
        try {
            if (s != null) s.close();
            if (c != null) c.close();//null if no connection set up
        } catch (SQLException e) {
            e.printStackTrace();//gives where error details its name,reason,line no
        }
    }

    // only for testing
    public static void main(String[] args) {
        Conn testConn = new Conn();
        if (testConn.c != null) {
            System.out.println("Connection Successful!");
            testConn.closeConnection();
        } else {
            System.out.println("Connection Failed!");
        }
    }
}

