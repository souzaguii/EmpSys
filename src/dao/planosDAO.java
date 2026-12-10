package dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class planosDAO {

    public void adicionar() throws SQLException {

        String SQL = "INSERT INTO planos (mesPla, numPla)\n"
                + "VALUES (MONTH(NOW()), 1)\n"
                + "ON DUPLICATE KEY UPDATE\n"
                + "numPla = numPla + 1;";

        PreparedStatement stmt = connection.getConnection().prepareStatement(SQL);

        stmt.executeUpdate();
        stmt.close();

    }

    public void remover() throws SQLException {

        String SQL = "UPDATE planos SET numPla = numPla - 1 WHERE mesPla = MONTH(NOW())";

        PreparedStatement stmt = connection.getConnection().prepareStatement(SQL);

        stmt.executeUpdate();
        stmt.close();

    }

    public int buscar(int mes) throws SQLException {

        int num;

        String SQL = "SELECT numPla FROM planos WHERE mesPla = MONTH(DATE_SUB(NOW(), INTERVAL " + mes + " MONTH))";
        PreparedStatement stmt = connection.getConnection().prepareStatement(SQL);

        ResultSet rs = stmt.executeQuery();

        num = rs.next() ? rs.getInt("numPla") : 0;

        rs.close();
        stmt.close();

        return num;

    }

}
