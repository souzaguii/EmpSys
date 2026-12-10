package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class connection {

    private static final String URL = "jdbc:mysql://192.168.1.18:3306/EmpSysDatabase"
            + "?allowPublicKeyRetrieval=true&serverTimezone=UTC&useSSL=false";
    private static final String USER = "root";
    private static final String PASSWORD = "Empcell@4848ROOT";

    private static Connection conn;

    public static synchronized Connection getConnection() throws SQLException {
        // Reabre a conexão se ela não existir, tiver sido fechada ou tiver caído
        if (conn == null || conn.isClosed() || !conn.isValid(2)) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
            } catch (ClassNotFoundException e) {
                throw new SQLException("Driver MySQL não encontrado no projeto.", e);
            }
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
        }
        return conn;
    }

    public static synchronized void Close() {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException ignore) {
            }
            conn = null;
        }
    }
}
