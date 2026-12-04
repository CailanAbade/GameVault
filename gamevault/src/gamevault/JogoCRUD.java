package gamevault;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JogoCRUD {

    public void inserir(int id, int idGenero, int idDesenvolvedora, String titulo, double preco, int estoque, String plataforma) throws SQLException {
        String sql = "INSERT INTO jogo (id_jogo, id_genero, id_desenvolvedora, titulo, preco, estoque, plataforma) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.setInt(2, idGenero);
            stmt.setInt(3, idDesenvolvedora);
            stmt.setString(4, titulo);
            stmt.setDouble(5, preco);
            stmt.setInt(6, estoque);
            stmt.setString(7, plataforma);
            stmt.executeUpdate();
            System.out.println("O jogo foi inserido: " + titulo);
        }
    }

    public void listar() throws SQLException {
        String sql = "SELECT id_jogo, id_genero, id_desenvolvedora, titulo, preco, estoque, plataforma FROM jogo ORDER BY id_jogo";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            System.out.println("Jogos cadastrados:");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id_jogo")+ " | Título: " + rs.getString("titulo")+ " | Plataforma: " + rs.getString("plataforma")+ " | Preço: " + rs.getDouble("preco")+ " | Estoque: " + rs.getInt("estoque")+ " | Gênero ID: " + rs.getInt("id_genero")+ " | Desenvolvedora ID: " + rs.getInt("id_desenvolvedora"));
            }
        }
    }
    
    public void listarJogosComDetalhes() throws SQLException {
        String sql = """
                SELECT j.id_jogo, j.titulo, j.preco, j.plataforma,
                       g.nome AS genero, d.nome AS desenvolvedora
                FROM jogo j
                INNER JOIN genero g ON j.id_genero = g.id_genero
                INNER JOIN desenvolvedora d ON j.id_desenvolvedora = d.id_desenvolvedora
                ORDER BY j.titulo ASC
                """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            System.out.println("Catálogo detalhado:");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id_jogo")+ " | Jogo: " + rs.getString("titulo")+ " | Plataforma: " + rs.getString("plataforma")+ " | Gênero: " + rs.getString("genero")+ " | Desenvolvedora: " + rs.getString("desenvolvedora")+ " | Preço: " + rs.getDouble("preco"));
            }
        }
    }

    public void atualizar(int id, String novoTitulo, double novoPreco, int novoEstoque, String novaPlataforma) throws SQLException {
        String sql = "UPDATE jogo SET titulo = ?, preco = ?, estoque = ?, plataforma = ? WHERE id_jogo = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, novoTitulo);
            stmt.setDouble(2, novoPreco);
            stmt.setInt(3, novoEstoque);
            stmt.setString(4, novaPlataforma);
            stmt.setInt(5, id);
            int linhas = stmt.executeUpdate();
            if (linhas > 0) {
                System.out.println("O jogo foi atualizado!");
            } else {
                System.out.println("O ID do jogos não foi encontrado.");
            }
        }
    }

    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM jogo WHERE id_jogo = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int linhas = stmt.executeUpdate();
            if (linhas > 0) {
                System.out.println("O jogo foi excluído!");
            } else {
                System.out.println("O ID nã foi encontrado.");
            }
        }
    }
    
    public void listarCatalogoView() throws SQLException {
        String sql = "SELECT id_jogo, titulo, plataforma, preco, estoque, genero, desenvolvedora FROM vw_catalogo_jogos ORDER BY titulo ASC";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            System.out.println("Catálogo de jogos (View):");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id_jogo")+ " | Título: " + rs.getString("titulo")+ " | Plataforma: " + rs.getString("plataforma")+ " | Preço: " + rs.getDouble("preco")+ " | Estoque: " + rs.getInt("estoque")+ " | Gênero: " + rs.getString("genero")+ " | Desenvolvedora: " + rs.getString("desenvolvedora"));
            }
        }
    }
}

















