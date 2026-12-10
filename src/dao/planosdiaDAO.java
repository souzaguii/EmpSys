package dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class planosdiaDAO {

    public void adicionar(int tip) throws SQLException {

        String SQL = "UPDATE planosdia SET numPlaDia = numPlaDia + 1 WHERE diaPlaDia = DAY(NOW()) AND tipPlaDia = "+tip+"";

        PreparedStatement stmt = connection.getConnection().prepareStatement(SQL);

        stmt.executeUpdate();
        stmt.close();

    }

    public int buscar(int tip) throws SQLException {

        int num;

        String SQL = "SELECT numPlaDia FROM planosdia WHERE diaPlaDia = DAY(NOW()) AND tipPlaDia = "+tip+"";
        PreparedStatement stmt = connection.getConnection().prepareStatement(SQL);

        ResultSet rs = stmt.executeQuery();

        num = rs.next() ? rs.getInt("numPlaDia") : 0;

        rs.close();
        stmt.close();

        return num;

    }

    public void zerar() throws SQLException {

        String SQL = "UPDATE planosdia set numPlaDia = 0, diaPlaDia = DAY(NOW()) WHERE diaPlaDia != DAY(NOW())";

        PreparedStatement stmt = connection.getConnection().prepareStatement(SQL);

        stmt.executeUpdate();
        stmt.close();

    }

}