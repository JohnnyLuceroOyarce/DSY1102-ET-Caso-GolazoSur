package duoc.cl.dsy1102etcasogolazosur.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionDB {
    private static final String URL = "jdbc:mysql://localhost:3306/golazosur";
    private static final String USER = "root";
    private static final  String PASSWORD = "system";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL,USER,PASSWORD);
    }

    public static void main(String[] args) {
        try (Connection con = ConnectionDB.getConnection()) {
            System.out.println("Conectado a la bd con exito!!!");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void cerrarConexion(Connection con) {
        if(con != null) {
            try {
                con.close();
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
