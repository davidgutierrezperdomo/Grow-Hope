package servlet;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbUtil {
	
	public static String url = "jdbc:postgresql://localhost:5432/GrowHope";
	public static String user = "postgres";
	public static String password = "S3b4st14n_04";
	public static String driver = "org.postgresql.Driver";

	// Agrega este método para que las demás clases puedan pedir la conexión
	public static Connection getConnection() {
		Connection conexion = null;
		try {
			// Carga el driver
			Class.forName(driver);
			// Establece la conexión con tus variables
			conexion = DriverManager.getConnection(url, user, password);
			System.out.println("¡Conexión exitosa a la BD!");
		} catch (ClassNotFoundException e) {
			System.err.println("Falta el driver de PostgreSQL en la carpeta lib.");
			e.printStackTrace();
		} catch (SQLException e) {
			System.err.println("Error en las credenciales o BD no iniciada.");
			e.printStackTrace();
		}
		return conexion;
	}
}