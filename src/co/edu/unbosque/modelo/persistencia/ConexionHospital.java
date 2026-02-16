package co.edu.unbosque.modelo.persistencia;

import java.sql.*;
import java.sql.SQLException;

public class ConexionHospital {

    private static final String URL =
            "jdbc:mysql://localhost:3306/hospital_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASS = "MAOUgakuin2903*";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
