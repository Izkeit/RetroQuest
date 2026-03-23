package retroquest.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import retroquest.model.Jogo;

public class JogoDAO {

    public ArrayList<String> listar() {
        ArrayList<String> lista = new ArrayList<>();
        String sql = "SELECT titulo FROM jogo";
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                lista.add(rs.getString("titulo"));
            }
            conn.close();
        } catch (Exception e) {
            System.out.println("Erro ao listar jogos: " + e.getMessage());
        }
        return lista;
    }

    public boolean inserir(String titulo, int ano, String genero, double precoCompra, double precoVenda, int quantidadeEstoque) {
        String sql = "INSERT INTO jogo (titulo, ano_lancamento, genero, preco_compra, preco_venda, quantidade_estoque) VALUES (?, ?, ?, ?, ?, ?)";
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, titulo);
            stmt.setInt(2, ano);
            stmt.setString(3, genero);
            stmt.setDouble(4, precoCompra);
            stmt.setDouble(5, precoVenda);
            stmt.setInt(6, quantidadeEstoque);
            stmt.executeUpdate();
            conn.close();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public ArrayList<String[]> listarCompleto() {
        ArrayList<String[]> lista = new ArrayList<>();
        String sql = "SELECT id, titulo, genero, preco_venda, quantidade_estoque FROM jogo";
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                String[] linha = {
                    rs.getString("id"),
                    rs.getString("titulo"),
                    rs.getString("genero"),
                    rs.getString("preco_venda"),
                    rs.getString("quantidade_estoque")
                };
                lista.add(linha);
            }
            conn.close();
        } catch (Exception e) {
            System.out.println("Erro ao listar jogos: " + e.getMessage());
        }
        return lista;
    }

    public double buscarPrecoPorTitulo(String titulo) {
        String sql = "SELECT preco_venda FROM jogo WHERE titulo = ?";
        try (Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, titulo);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getDouble("preco_venda");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public int buscarIdPorTitulo(String titulo) {
        String sql = "SELECT id FROM jogo WHERE titulo = ?";
        try (Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, titulo);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("id");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    public int buscarEstoquePorId(int id) {
        int estoque = 0;
        String sql = "SELECT quantidade_estoque FROM jogo WHERE id = ?";
        try (Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                estoque = rs.getInt("quantidade_estoque");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return estoque;
    }

    public void atualizarEstoque(int id, int novoEstoque) {
        String sql = "UPDATE jogo SET quantidade_estoque = ? WHERE id = ?";
        try (Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, novoEstoque);
            stmt.setInt(2, id);
            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Jogo> listarTodos() {
        List<Jogo> lista = new ArrayList<>();
        String sql = "SELECT * FROM jogo";
        try (Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Jogo jogo = new Jogo();
                jogo.setId(rs.getInt("id"));
                jogo.setTitulo(rs.getString("titulo"));
                jogo.setAnoLancamento(rs.getInt("ano_lancamento"));
                jogo.setGenero(rs.getString("genero"));
                jogo.setPrecoCompra(rs.getDouble("preco_compra"));
                jogo.setPrecoVenda(rs.getDouble("preco_venda"));
                jogo.setQuantidadeEstoque(rs.getInt("quantidade_estoque"));
                lista.add(jogo);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}

