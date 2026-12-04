package gamevault;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DesenvolvedoraCRUD {

    public void inserir(int id, String nome, String paisDeOrigem) throws SQLException {
        String sql = "INSERT INTO desenvolvedora (id_desenvolvedora, nome, pais_de_origem) VALUES (?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.setString(2, nome);
            stmt.setString(3, paisDeOrigem);
            stmt.executeUpdate();
            System.out.println("A desenvolvedora foi inserida com sucesso: " + nome);
        }
    }

    public void listar() throws SQLException {
        String sql = "SELECT id_desenvolvedora, nome, pais_de_origem FROM desenvolvedora ORDER BY id_desenvolvedora";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            System.out.println("Desenvolvedoras cadastradas:");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id_desenvolvedora")+ " | Nome: " + rs.getString("nome")+ " | País de origem: " + rs.getString("pais_de_origem"));
            }
        }
    }
    
    public void atualizar(int id, String novoNome, String novoPais) throws SQLException {
        String sql = "UPDATE desenvolvedora SET nome = ?, pais_de_origem = ? WHERE id_desenvolvedora = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, novoNome);
            stmt.setString(2, novoPais);
            stmt.setInt(3, id);
            int linhas = stmt.executeUpdate();
            if (linhas > 0) {
                System.out.println("A desenvolvedora foi atualizada!");
            } else {
                System.out.println("O ID não foi encontrado.");
            }
        }
    }

    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM desenvolvedora WHERE id_desenvolvedora = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int linhas = stmt.executeUpdate();
            if (linhas > 0) {
                System.out.println("A desenvolvedora foi excluída!");
            } else {
                System.out.println("O ID não foi encontrado.");
            }
        }
    }
}