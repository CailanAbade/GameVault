package gamevault;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class GeneroCRUD {

    public void inserir(int id, String nome) throws SQLException {
        String sql = "INSERT INTO genero (id_genero, nome) VALUES (?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.setString(2, nome);
            stmt.executeUpdate();
            System.out.println("O gênero foi inserido com sucesso: " + nome);
        }
    }

    public void listar() throws SQLException {
        String sql = "SELECT id_genero, nome FROM genero ORDER BY id_genero";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            System.out.println("Gêneros cadastrados:");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id_genero") + " | Nome: " + rs.getString("nome"));
            }
        }
    }

    public void atualizar(int id, String novoNome) throws SQLException {
        String sql = "UPDATE genero SET nome = ? WHERE id_genero = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, novoNome);
            stmt.setInt(2, id);
            int linhas = stmt.executeUpdate();
            if (linhas > 0) {
                System.out.println("O genero foi atualizado!");
            } else {
                System.out.println("ID não foi encontrado.");
            }
        }
    }

    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM genero WHERE id_genero = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int linhas = stmt.executeUpdate();
            if(linhas > 0) {
            	System.out.println("O gênero foi excluido");
            }else {
            	System.out.println("O id não foi encontradop");
            }
        }
    }
}