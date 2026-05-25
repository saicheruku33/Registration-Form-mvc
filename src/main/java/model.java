import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class model {
	private String name;
	private String email;
	private String password;
	private String city;
	private Connection connection;
	private PreparedStatement pstmnt;
	private int rows;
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
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	
	public int register() throws SQLException{
		connection=JdbcUtil.getConnection();
		String sql="INSERT INTO formdata (name,email,password,city) VALUES (?,?,?,?)";
		try {
			pstmnt=connection.prepareStatement(sql);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		pstmnt.setString(1,name);
		pstmnt.setString(2,email);
		pstmnt.setString(3,password);
		pstmnt.setString(4,city);
		rows=pstmnt.executeUpdate();
		pstmnt.close();
		connection.close();
		return rows;
	}

}
