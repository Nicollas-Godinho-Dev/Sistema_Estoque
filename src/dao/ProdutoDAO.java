package dao;

import config.ConnectionFactory;
import model.Produto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {

    public void salvar(Produto produto) {
        String sql = "INSERT INTO produtos (nome, preco, quantidade, categoria) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, produto.getNome());
            stmt.setDouble(2, produto.getPreco());
            stmt.setInt(3, produto.getQuantidade());
            stmt.setString(4, produto.getCategoria());

            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar produto: " + e.getMessage(), e);
        }
    }

  public List<Produto> buscarTodos() {
    List<Produto> produtos = new ArrayList<>();
    String sql = "SELECT nome, preco, quantidade, categoria FROM produtos ORDER BY id";
    
    try (Connection conn = ConnectionFactory.getConnection();
    PreparedStatement stmt = conn.prepareStatement(sql);
    ResultSet rs = stmt.executeQuery()) {

      while (rs.next()) {
        Produto p = new Produto(
          rs.getString("nome"),
          rs.getDouble("preco"),
          rs.getInt("quantidade"),
          rs.getString("categoria")
        );
        produtos.add(p);
    }
} catch (SQLException e) {
    throw new RuntimeException("Erro ao buscar produto: " + e.getMessage(), e);
}

    return produtos;
}

  public void atualizar(Produto produto) {
        String sql = "UPDATE produtos SET preco = ?, quantidade = ?, categoria = ? WHERE LOWER(nome) = LOWER(?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDouble(1, produto.getPreco());
            stmt.setInt(2, produto.getQuantidade());
            stmt.setString(3, produto.getCategoria());
            stmt.setString(4, produto.getNome());

            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar produto: " + e.getMessage(), e);
        }
    }

    public void deletar(String nome) {
        String sql = "DELETE FROM produtos WHERE LOWER(nome) = LOWER(?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nome);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar produto: " + e.getMessage(), e);
        }
    }
  
}