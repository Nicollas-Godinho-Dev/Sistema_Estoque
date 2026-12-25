package dao;

import config.ConnectionFactory;
import model.Produto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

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
    File arquivo = new File(CAMINHO_ARQUIVO);

    if (!arquivo.exists()) {
      return produtos;
    }

    try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
      String linha;
      boolean primeiraLinha = true;

      while ((linha = br.readLine()) != null) {
        if (primeiraLinha) {
          primeiraLinha = false;
          continue;
        }

        String[] dados = linha.split(";");

        if (dados.length == 4) {
          String nome = dados[0];
          double preco = Double.parseDouble(dados[1]);
          int quantidade = Integer.parseInt(dados[2]);
          String categoria = dados[3];

          Produto p = new Produto(nome, preco, quantidade, categoria);
          produtos.add(p);
        }
      }
    } catch (IOException e) {
      System.out.println("Erro ao ler o arquivo: " + e.getMessage());
    }

    return produtos;
  }

  public void atualizarArquivo(List<Produto> produtos) {
    try (BufferedWriter bw = new BufferedWriter(new FileWriter(CAMINHO_ARQUIVO))) {
      bw.write("nome;preco;quantidade;categoria");
      bw.newLine();

      for (Produto p : produtos) {
        bw.write(p.toCSV());
        bw.newLine();
      }
    } catch (IOException e) {
      System.out.println("Erro ao atualizar o arquivo: " + e.getMessage());
    }
  }
  
}