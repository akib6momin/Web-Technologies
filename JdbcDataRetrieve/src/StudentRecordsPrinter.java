import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class StudentRecordsPrinter {
	
	Connection con = null;
	ResultSet rs = null;
	Statement stmt = null;
	
	public void display() {
		
		JdbcUtil jdbc = new JdbcUtil();
		
		try {
			
			
			con = jdbc.getCon();
			
			String sql = "select * from students_info";
			
			stmt = con.createStatement();
			rs = stmt.executeQuery(sql);
			
			while(rs.next()) {
				System.out.println(rs.getInt("stud_id")+ " : "+ rs.getString("stud_name")+ " : " +rs.getString("class")+ " : " +rs.getString("division") + " : " + rs.getString("city"));
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			jdbc.closeCons(con, stmt);
			try {
				rs.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		

	}

}
