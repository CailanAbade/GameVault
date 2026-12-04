package gamevault;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
	private static final String URL = "jdbc:postgresql://localhost:5432/gamevault";
	private static final String USUARIO = "USUARIO_AQUI";
	private static final String SENHA = "SENHA_AQUI";
	
public static Connection conectar() throws SQLException {
	return DriverManager.getConnection(URL,USUARIO, SENHA);
}

}
