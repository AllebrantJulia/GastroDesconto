package dao;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import model.Usuario;

public class UsuarioDAO {
        private Connection conn;

    public UsuarioDAO() {
        this.conn = new Conexao().getConexao();
    }

    public boolean inserir(Usuario usuario) {
        String sql = "INSERT INTO usuario(nome, email, senha, tipo) VALUES (?, ?, ?, ?)";

        try {
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getEmail());
            stmt.setString(3, usuario.getSenha());
            stmt.setString(4, usuario.getTipo());

            stmt.execute();
            stmt.close();

            return true;

        } catch (Exception e) {
            System.out.println("Erro ao inserir usuário: " + e.getMessage());
            return false;
        }
    }
}
