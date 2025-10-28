import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionSQL {


    public static Connection conectar() {
        Connection conn = null;
        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");


            conn = DriverManager.getConnection(
                    "jdbc:sqlserver://localhost:1433;databaseName=Desafio1;encrypt=true;trustServerCertificate=true;",
                    "new_user",
                    "12345"

            );

            System.out.println("La base de datos jala :).");
        } catch (SQLException e) {
            System.out.println("Error de conexión a la base de datos :( - " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("No se encontró el driver JDBC " + e.getMessage());
        }

        return conn;
    }

    public static void main(String[] args) {
        Connection conn = conectar();
        if (conn != null) {
            try {
                conn.close();
                System.out.println("Conexión cerrada.");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}