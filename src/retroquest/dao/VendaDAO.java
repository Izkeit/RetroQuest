
package retroquest.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class VendaDAO {
        public void inserir(int clienteId, int jogoId, int quantidade, double preco) {
        
            try {
                Connection conn = Conexao.conectar();
                
                String sqlVenda = "INSERT INTO venda (data_venda, valor_total, cliente_id) VALUES (NOW(), ?, ?)";
                PreparedStatement stmtVenda = conn.prepareStatement(sqlVenda, PreparedStatement.RETURN_GENERATED_KEYS);
                
                double total = quantidade * preco;
                
                stmtVenda.setDouble(1, total);
                stmtVenda.setInt(2, clienteId);
                stmtVenda.executeUpdate();
                
                ResultSet rs = stmtVenda.getGeneratedKeys();
                int vendaId = 0;
                
                if (rs.next()) {
                    vendaId = rs.getInt(1);
                }
                
                String sqlItem = "INSERT INTO item_venda (quantidade, preco_unitario, venda_id, jogo_id) VALUES (?, ?, ?, ?)";
                PreparedStatement stmtItem = conn.prepareStatement(sqlItem);
                
                stmtItem.setInt(1, quantidade);
                stmtItem.setDouble(2, preco);
                stmtItem.setInt(3, vendaId);
                stmtItem.setInt(4, jogoId);
                
                stmtItem.executeUpdate();
                
                JogoDAO jogoDao = new JogoDAO();
                int estoqueAtual = jogoDao.buscarEstoquePorId(jogoId);
                int novoEstoque = estoqueAtual - quantidade;
                jogoDao.atualizarEstoque(jogoId, novoEstoque);
                
                conn.close();
                
                System.out.println("Venda salva!");
                
                 } catch (Exception e) {
                     System.out.println("Erro ao salvar venda: " + e.getMessage());
                 }
            }
        
        public ArrayList<String[]> listarCompleto() {
    ArrayList<String[]> lista = new ArrayList<>();
    String sql = "SELECT v.id, c.nome, v.data_venda, v.valor_total FROM venda v JOIN cliente c ON v.cliente_id = c.id";
    
    try {
        java.sql.Connection conn = Conexao.conectar();
        java.sql.PreparedStatement stmt = conn.prepareStatement(sql);
        java.sql.ResultSet rs = stmt.executeQuery();
        
        while (rs.next()) {
            String[] linha = {
                rs.getString("id"),
                rs.getString("nome"),
                rs.getString("data_venda"),
                rs.getString("valor_total")
            };
            lista.add(linha);
        }
        conn.close();
    } catch (Exception e) {
        System.out.println("Erro ao listar vendas: " + e.getMessage());
    }
    return lista;
}
}
