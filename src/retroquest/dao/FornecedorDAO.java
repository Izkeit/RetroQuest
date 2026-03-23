
package retroquest.dao;

import java.sql.*;
import java.util.ArrayList;

public class FornecedorDAO {
    
    private Connection con;
    
    public FornecedorDAO() {
        try {
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/retroquest", "root", "teste12345");
            } catch (SQLException e) {
                e.printStackTrace();
        }
    }
    
    public boolean inserir(String empresa, String nome, String telefone) {
        String sql = "INSERT INTO fornecedor (empresa, nome, telefone) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, empresa);
            stmt.setString(2, nome);
            stmt.setString(3, telefone);
            int linhas = stmt.executeUpdate();
            return linhas > 0;
            } catch (SQLException e) {
                e.printStackTrace();
                return false;
        }
    }
    
    public ArrayList<String> listar() {
        ArrayList<String> lista = new ArrayList<>();
        String sql = "SELECT nome FROM fornecedor";
        try (Statement stmt = con.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(rs.getString("nome"));
            }
            } catch (SQLException e) {
                e.printStackTrace();
        }
        return lista;
    }
    
    public ArrayList<String[]> listarCompleto() {
        ArrayList<String[]> lista = new ArrayList<>();
        String sql = "SELECT id, empresa, nome, telefone FROM fornecedor";
        
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                String[] linha = {
                    rs.getString("id"),
                    rs.getString("empresa"),
                    rs.getString("nome"),
                    rs.getString("telefone")
                        };
                lista.add(linha);
                }
            
            conn.close();
            } catch (Exception e) {
                System.out.println("Erro ao listar fornecedores: " + e.getMessage());
                e.printStackTrace();
            }
        
        return lista;
        }
    
    public boolean deletar(int id) {
    String sql = "DELETE FROM fornecedor WHERE id = ?";
    try (PreparedStatement stmt = con.prepareStatement(sql)) {
        stmt.setInt(1, id);
        return stmt.executeUpdate() > 0;
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}
    
}
