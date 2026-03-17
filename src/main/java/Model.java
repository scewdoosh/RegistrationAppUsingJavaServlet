import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Model {
	int res;
	private String name;
	private String email;
	private String password;
	private String animal;
	private PreparedStatement prstmt;
	private Connection connect;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getAnimal() {
		return animal;
	}
	public void setAnimal(String animal) {
		this.animal = animal;
	}
	
	public int register() {
		
		try {
			connect = JdbcUtil.getDBConnection();
			String sql = "INSERT INTO regi_application (name,email,password,animal) VALUES (?,?,?,?)";
			
			prstmt = connect.prepareStatement(sql);
			prstmt.setString(1, name);
			prstmt.setString(2, email);
			prstmt.setString(3, password);
			prstmt.setString(4, animal);
			
			
			res = prstmt.executeUpdate();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				JdbcUtil.closeResources(connect, prstmt);
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		return res;
	}
	
}
