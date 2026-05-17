package dao;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import model.Avaliacao;

public class AvaliacaoDAO {

    private Connection conn;

    public AvaliacaoDAO() {
        this.conn = new Conexao().getConexao();
    }

    public boolean inserir(Avaliacao avaliacao) {
        String sql = "INSERT INTO avaliacao(restaurante, nota, comentario) VALUES (?, ?, ?)";

        try {
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, avaliacao.getRestaurante().getNome());
            stmt.setInt(2, avaliacao.getNota());
            stmt.setString(3, avaliacao.getComentario());

            stmt.executeUpdate();
            stmt.close();

            return true;

        } catch (Exception e) {
            System.out.println("Erro ao inserir avaliação: " + e.getMessage());
            return false;
        }
    }
}