import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;

public class Jdbc {

    public static void main(String[] args) {
        try {
            // Step 1: Load the driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Create connection
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/testdb",
                    "root",
                    "password");

            // Step 3: Create statement
            Statement stmt = con.createStatement();

            // Step 4: Insert data example
            String insertQuery = "insert into student(id, name) values(1, 'Dheeraj')";
            stmt.executeUpdate(insertQuery);
            System.out.println("Record inserted successfully");

            // Step 5: Select data example
            ResultSet rs = stmt.executeQuery("select * from student");

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                System.out.println("Id: " + id + " Name: " + name);
            }

            // Step 6: Close connection
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
