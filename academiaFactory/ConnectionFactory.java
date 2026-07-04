package academiaFactory;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionFactory {
	//Nome usuário mySQL
	private static final String USERNAME = "root";
	
	//Senha mySQL
	private static final String PASSWORD = "@anima821135777";
	
	//Caminho BD, porta e nome BD
	private static final String DATABASE_URL = "jdbc:mysql://localhost:3306/cadastro";
	
	
	//Conexão bd
	public static Connection createConnectionToMySQL() throws Exception{
		//Classe carregada pela JVM
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection connection = DriverManager.getConnection(DATABASE_URL,USERNAME,PASSWORD);
		
		return connection;
		
	}
	
	public static void main(String[] args) throws Exception {
		
		//Recuperar conexão bd
		Connection con = createConnectionToMySQL();
		
		//Testar se conexão é nula
		
		if (con!=null) {
			System.out.println("Conexão obtida com sucesso!");
			con.close();
			
		}
			
		
	}

	
}
