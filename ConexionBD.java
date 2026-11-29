import java.sql.*;

public class ConexionBD {
    public static String probar() {
        try {
            Class.forName("org.sqlite.JDBC");
            try (Connection c = DriverManager.getConnection("jdbc:sqlite:cafeteria.db");
                 Statement s = c.createStatement();
                 ResultSet r = s.executeQuery("SELECT 1")) {
                return "Conexión a la base de datos exitosa.";
            }
        } catch (ClassNotFoundException e) {
            return "ERROR: no se encontró el driver JDBC de SQLite (" + e.getMessage() + ")";
        } catch (SQLException e) {
            return "ERROR de conexión SQL: " + e.getMessage();
        }
    }
}