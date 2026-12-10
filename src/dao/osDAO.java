package dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.os;

public class osDAO {

    public void inserir(os os) throws SQLException {

        String SQL = "INSERT INTO os(clienteOs, telefoneOs, enderecoOs, dataentradaOs, datasaidaOs, precoOs, equipamentoOs, marcaOs, modeloOs, defeitoOs, reparoOs, garantiaOs) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        PreparedStatement stmt = connection.getConnection().prepareStatement(SQL);

        stmt.setString(1, os.getCliente());
        stmt.setString(2, os.getTelefone());
        stmt.setString(3, os.getEndereco());
        stmt.setString(4, os.getDataentrada());
        stmt.setString(5, os.getDatasaida());
        stmt.setString(6, os.getPreco());
        stmt.setString(7, os.getEquipamento());
        stmt.setString(8, os.getMarca());
        stmt.setString(9, os.getModelo());
        stmt.setString(10, os.getDefeito());
        stmt.setString(11, os.getReparo());
        stmt.setString(12, os.getGarantia());

        stmt.executeUpdate();
        stmt.close();

    }

    public void alterar(os os) throws SQLException {

        String SQL = "UPDATE os SET clienteOs = ?, telefoneOs = ?, enderecoOs = ?, dataentradaOs = ?, datasaidaOs = ?, precoOs = ?, equipamentoOs = ?, marcaOs = ?, modeloOs = ?, defeitoOs = ?, reparoOs = ?, garantiaOs = ? WHERE idOs = ?";

        PreparedStatement stmt = connection.getConnection().prepareStatement(SQL);

       stmt.setString(1, os.getCliente());
        stmt.setString(2, os.getTelefone());
        stmt.setString(3, os.getEndereco());
        stmt.setString(4, os.getDataentrada());
        stmt.setString(5, os.getDatasaida());
        stmt.setString(6, os.getPreco());
        stmt.setString(7, os.getEquipamento());
        stmt.setString(8, os.getMarca());
        stmt.setString(9, os.getModelo());
        stmt.setString(10, os.getDefeito());
        stmt.setString(11, os.getReparo());
        stmt.setString(12, os.getGarantia());
        stmt.setString(13, os.getId());

        stmt.executeUpdate();
        stmt.close();

    }

    public void excluir(os os) throws SQLException {

        String SQL = "DELETE FROM os WHERE idOs = ?";

        PreparedStatement stmt = connection.getConnection().prepareStatement(SQL);

        stmt.setString(1, os.getId());

        stmt.executeUpdate();
        stmt.close();

    }

    public List<String[]> buscar() throws SQLException {

        List<String[]> lista = new ArrayList<>();

        String SQL = "SELECT * FROM os ORDER BY STR_TO_DATE(dataentradaOs, '%d/%m/%Y') DESC";
        PreparedStatement stmt = connection.getConnection().prepareStatement(SQL);

        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {

            String[] rowData = {
               
                rs.getString("clienteOs"),
                rs.getString("enderecoOs"),
                rs.getString("telefoneOs"),
                rs.getString("equipamentoOs"),
                rs.getString("marcaOs"),
                rs.getString("modeloOs"),
                rs.getString("defeitoOs"),
                rs.getString("reparoOs"),
                rs.getString("precoOs"),
                rs.getString("dataentradaOs"),
                rs.getString("datasaidaOs"),
                rs.getString("garantiaOs"),
                 rs.getString("idOs")};

            lista.add(rowData);

        }

        rs.close();
        stmt.close();

        return lista;
    } 

     public List<String[]> buscarpa(os os) throws SQLException {

        List<String[]> lista = new ArrayList<>();

       String SQL = "SELECT * FROM os WHERE clienteOs LIKE ? OR telefoneOs LIKE ? OR enderecoOs LIKE ? OR dataentradaOs LIKE ? OR datasaidaOs LIKE ? OR precoOs LIKE ? OR equipamentoOs LIKE ? OR marcaOs LIKE ? OR modeloOs LIKE ? OR defeitoOs LIKE ? OR reparoOs LIKE ? OR garantiaOs LIKE ? ORDER BY STR_TO_DATE(dataentradaOs, '%d/%m/%Y') DESC";

        PreparedStatement stmt = connection.getConnection().prepareStatement(SQL);

        stmt.setString(1, "%" + os.cliente + "%");
        stmt.setString(2, "%" + os.telefone + "%");
        stmt.setString(3, "%" + os.endereco + "%");
        stmt.setString(4, "%" + os.dataentrada + "%");
        stmt.setString(5, "%" + os.datasaida + "%");
        stmt.setString(6, "%" + os.preco + "%");
        stmt.setString(7, "%" + os.equipamento + "%");
        stmt.setString(8, "%" + os.marca + "%");
        stmt.setString(9, "%" + os.modelo + "%");
        stmt.setString(10, "%" + os.defeito + "%");
        stmt.setString(11, "%" + os.reparo + "%");
        stmt.setString(12, "%" + os.garantia + "%");


        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {

            String[] rowData = {
               
                rs.getString("clienteOs"),
                rs.getString("enderecoOs"),
                rs.getString("telefoneOs"),
                rs.getString("equipamentoOs"),
                rs.getString("marcaOs"),
                rs.getString("modeloOs"),
                rs.getString("defeitoOs"),
                rs.getString("reparoOs"),
                rs.getString("precoOs"),
                rs.getString("dataentradaOs"),
                rs.getString("datasaidaOs"),
                rs.getString("garantiaOs"),
                 rs.getString("idOs")};

            lista.add(rowData);

        }

        rs.close();
        stmt.close();

        return lista;
    } 
    
}
