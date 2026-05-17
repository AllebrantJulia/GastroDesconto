package dao;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class CupomDAO {
        private Connection conn;

    public CupomDAO() {
        this.conn = new Conexao().getConexao();
    }

    public void listarCupons(JTable tabela) {
        String sql = "SELECT restaurante, validade, desconto FROM cupom";

        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            DefaultTableModel modelo = (DefaultTableModel) tabela.getModel();
            modelo.setRowCount(0);

            while (rs.next()) {
                modelo.addRow(new Object[]{
                    rs.getString("restaurante"),
                    rs.getString("validade"),
                    rs.getString("desconto")
                });
            }

            rs.close();
            stmt.close();

        } catch (Exception e) {
            System.out.println("Erro ao listar cupons: " + e.getMessage());
        }
    }
}
