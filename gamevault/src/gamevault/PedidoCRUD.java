package gamevault;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PedidoCRUD {

    public void inserir(int idPedido, int idCliente, String dataPedido, String status, double valorTotal) throws SQLException {
        String sql = "INSERT INTO pedido (id_pedido, id_cliente, data_pedido, status, valor_total) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idPedido);
            stmt.setInt(2, idCliente);
            stmt.setDate(3, Date.valueOf(dataPedido));
            stmt.setString(4, status);
            stmt.setDouble(5, valorTotal);
            stmt.executeUpdate();
            System.out.println("O pedido foi inserido: " + idPedido);
        }
    }

    public void listar() throws SQLException {
        String sql = "SELECT id_pedido, id_cliente, data_pedido, status, valor_total FROM pedido ORDER BY id_pedido";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            System.out.println("Pedidos cadastrados:");
            while (rs.next()) {
                System.out.println("ID Pedido: " + rs.getInt("id_pedido")+ " | Cliente ID: " + rs.getInt("id_cliente")+ " | Data: " + rs.getDate("data_pedido")+ "| Status: " + rs.getString("status")+ "| Valor Total: " + rs.getDouble("valor_total"));
            }
        }
    }

    public void atualizar(int idPedido, String novoStatus, double novoValorTotal) throws SQLException {
        String sql = "UPDATE pedido SET status = ?, valor_total = ? WHERE id_pedido = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, novoStatus);
            stmt.setDouble(2, novoValorTotal);
            stmt.setInt(3, idPedido);
            int linhas = stmt.executeUpdate();
            if (linhas > 0) {
                System.out.println("O pedido foi atualizado");
            } else {
                System.out.println("O ID do pedido não foi encontrado");
            }
        }
    }

    public void excluir(int idPedido) throws SQLException {
        String sql = "DELETE FROM pedido WHERE id_pedido = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idPedido);
            int linhas = stmt.executeUpdate();
            if (linhas > 0) {
                System.out.println("O pedido foi excluído!");
            } else {
                System.out.println("O do pedidoo ID não foi encontrado.");
            }
        }
    }
}