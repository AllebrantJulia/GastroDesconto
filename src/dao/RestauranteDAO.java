package dao;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import model.Restaurante;

public class RestauranteDAO {
    
    private Connection conn;

    public RestauranteDAO() {
        this.conn = new Conexao().getConexao();
    }
    
        public boolean inserir(Restaurante restaurante) {
        String sql = "INSERT INTO restaurante(nome, endereco, categoria, telefone) VALUES (?, ?, ?, ?)";

        try {
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, restaurante.getNome());
            stmt.setString(2, restaurante.getEndereco());
            stmt.setString(3, restaurante.getCategoria());
            stmt.setString(4, restaurante.getTelefone());

            stmt.execute();
            stmt.close();

            return true;

        } catch (Exception e) {
            System.out.println("Erro ao inserir restaurante: " + e.getMessage());
            return false;
        }
    }
}
