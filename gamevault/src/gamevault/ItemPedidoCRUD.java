package gamevault;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ItemPedidoCRUD {

    public void inserir(int idPedido, int idJogo, int quantidade, double precoUnidade) throws SQLException {
        String sql = "INSERT INTO item_pedido (id_pedido, id_jogo, quantidade, preco_unidade) VALUES (?, ?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idPedido);
            stmt.setInt(2, idJogo);
            stmt.setInt(3, quantidade);
            stmt.setDouble(4, precoUnidade);
            stmt.executeUpdate();
            System.out.println("O item do pedido foi inserido com sucessso");
        }
    }

    public void listar() throws SQLException {
        String sql = "SELECT id_pedido, id_jogo, quantidade, preco_unidade FROM item_pedido ORDER BY id_pedido, id_jogo";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            System.out.println("Itens do pedido cadastrados:");
            while (rs.next()) {
                System.out.println("Pedido ID: " + rs.getInt("id_pedido")+ " | Jogo ID: "+ rs.getInt("id_jogo")+ " | Qtd: " + rs.getInt("quantidade")+ " | Preço Unidade: " + rs.getDouble("preco_unidade"));
            }
        }
    }

    public void atualizar(int idPedido, int idJogo, int novaQuantidade, double novoPrecoUnidade) throws SQLException {
        String sql = "UPDATE item_pedido SET quantidade = ?, preco_unidade = ? WHERE id_pedido = ? AND id_jogo = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, novaQuantidade);
            stmt.setDouble(2, novoPrecoUnidade);
            stmt.setInt(3, idPedido);
            stmt.setInt(4, idJogo);
            int linhas = stmt.executeUpdate();
            if (linhas > 0) {
                System.out.println("O item do pedido foi atualizado!");
            } else {
                System.out.println("O item do pedido não foi encontrado!");
            }
        }
    }

    public void excluir(int idPedido, int idJogo) throws SQLException {
        String sql = "DELETE FROM item_pedido WHERE id_pedido = ? AND id_jogo = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idPedido);
            stmt.setInt(2, idJogo);
            int linhas = stmt.executeUpdate();
            if (linhas > 0) {
                System.out.println("O item do pedido foi excluido!");
            } else {
                System.out.println("O item do pedido não foi encontrado  ");
            }
        }
    }
    
    public void registrarItemEBaixarEstoque(int idPedido, int idJogo, int quantidade, double precoUnidade) throws SQLException {
        String sql = "CALL sp_atualizar_estoque_pedido(?, ?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             CallableStatement stmt = conn.prepareCall(sql)) {

            stmt.setInt(1, idPedido);
            stmt.setInt(2, idJogo);
            stmt.setInt(3, quantidade);
            stmt.setDouble(4, precoUnidade);
            stmt.execute();
            System.out.println("O item foi registadro e o tambem estoque atualizado.");
        }
    }
}




















