import java.sql.Connection;
import java.sql.DriverManager;
public class Conexion {
    public static Connection conectar() {
    try {
    Connection connection = DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/BDNotas",
    "root",
    "josue1234");
       return connection;
    } catch (Exception e) {
    System.out.println("Error: " + e.getMessage());
    return null;
    }
   }
}