package cadastrosDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import academiaFactory.ConnectionFactory;
import cadastrosAcademia.Cadastro;

public class cadastroDAO {
    
    public void save(Cadastro cadastro) {
        
        String sql = "INSERT INTO tb_pessoa(nome, CPF, senha) VALUES (?,?,?)";
        Connection conn = null;
        PreparedStatement pstm = null;
        
        try {
            // Criar conexão com o banco de dados
            conn = ConnectionFactory.createConnectionToMySQL();
            
            // Preparar a declaração SQL
            pstm = conn.prepareStatement(sql);
            
            // Adicionar valores aos parâmetros da query
            pstm.setString(1, cadastro.getNome());
            pstm.setString(2, cadastro.getCpf());
            pstm.setString(3, cadastro.getSenha());
            
            // Executar a query
            pstm.execute();
            
        } catch (Exception e) {
            e.printStackTrace();
            
        } finally {
            // Fechar conexões
            try {
                if (pstm != null) {
                    pstm.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
        public boolean existeCadastro() {
        String sql = "SELECT COUNT(*) AS total FROM tb_pessoa"; // ou o nome da tabela que você usa
        try (Connection conn = ConnectionFactory.createConnectionToMySQL(); // sua classe de conexão
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                int total = rs.getInt("total");
                return total > 0;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
        
    public boolean verificaLogin(String cpf, String senha) {
    String sql = "SELECT * FROM tb_pessoa WHERE cpf = ? AND senha = ?";
    try (Connection conn =  ConnectionFactory.createConnectionToMySQL(); 
         PreparedStatement pstm = conn.prepareStatement(sql)) {
            pstm.setString(1, cpf);
            pstm.setString(2, senha);
        ResultSet rs = pstm.executeQuery();
        return rs.next();
    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}
}

