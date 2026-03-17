import java.sql.Statement;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Connection;

public class JdbcUtil {
	static {
		try {

			Class.forName("com.mysql.cj.jdbc.Driver");

		} catch (ClassNotFoundException e) {

			e.printStackTrace();

		}
		System.out.println("Driver is registered");
	}

	public static Connection getDBConnection() throws SQLException {
		String url = "jdbc:mysql://localhost:3306/your_schema_name";
		String username = "username";
		String password = "your_password";

		return DriverManager.getConnection(url, username, password);
	}

	public static void closeResources(Connection connect, Statement stmt) throws SQLException {
		if (connect != null) {
			connect.close();
		} 
		if (stmt != null) {
			stmt.close();
		}
	}
}
