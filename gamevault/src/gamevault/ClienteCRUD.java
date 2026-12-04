package gamevault;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ClienteCRUD {

    public void inserir(int id, String nome, String cpf, String email, String cidade, String uf) throws SQLException {
        String sql = "INSERT INTO cliente (id_cliente, nome, cpf, email, cidade, uf) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.setString(2, nome);
            stmt.setString(3, cpf);
            stmt.setString(4, email);
            stmt.setString(5, cidade);
            stmt.setString(6, uf);
            stmt.executeUpdate();
            System.out.println("O cliente foi adicionado - " + nome);
        }
    }

    public void listar() throws SQLException {
        String sql = "SELECT id_cliente, nome, cpf, email, cidade, uf FROM cliente ORDER BY id_cliente";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            System.out.println("Clientes cadastrados:");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id_cliente")+ " |Nome: " + rs.getString("nome")+ " | CPF: " + rs.getString("cpf")+ " | E-mail: " + rs.getString("email")+ " | Cidade/UF: " + rs.getString("cidade") + "/" + rs.getString("uf"));
            }
        }
    }

    public void atualizar(int id, String novoNome, String novoEmail, String novaCidade, String novaUf) throws SQLException {
        String sql = "UPDATE cliente SET nome = ?, email = ?, cidade = ?, uf = ? WHERE id_cliente = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, novoNome);
            stmt.setString(2, novoEmail);
            stmt.setString(3, novaCidade);
            stmt.setString(4, novaUf);
            stmt.setInt(5, id);
            int linhas = stmt.executeUpdate();
            if (linhas > 0) {
                System.out.println("O cliente foi atualizado!");
            } else {
                System.out.println("O ID do clente não foi encontrado.");
            }
        }
    }

    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM cliente WHERE id_cliente = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int linhas = stmt.executeUpdate();
            if (linhas > 0) {
                System.out.println("O cliente foi excluído!");
            } else {
                System.out.println("O ID não foi encontrado.");
            }
        }
    }
    
    public double buscarTotalGastoCliente(int idCliente) throws SQLException {
        String sql = "SELECT fn_total_gasto_cliente(?) AS total_gasto";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idCliente);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble("total_gasto");
                }
            }
        }
        return 0.0;
    }
}



















