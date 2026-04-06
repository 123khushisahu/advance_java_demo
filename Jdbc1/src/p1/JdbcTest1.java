package p1;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class JdbcTest1 {

	public static void main(String[] args)  {
		// TODO Auto-generated method stub
		try {
			 Class.forName("oracle.jdbc.OracleDriver");

	            // 2. Create Connection
			 
	            Connection con = DriverManager.getConnection(
	                    "jdbc:oracle:thin:@localhost:1521:orcl",
	                    "mydb11am",
	                    "123");
	            
	            Statement stmt = con.createStatement();

	            // 4. SQL Query
	            String sql = "create table student(id number(5), name varchar2(20), city varchar2(20))";

	            // 5. Execute Query
	            stmt.executeUpdate(sql);

	            System.out.println("Table Created Successfully");
	            
	            if (con != null) {
	                System.out.println("Connection established successfully");
	            }
         
	            con.close();
      
		}
		catch (Exception e) {
			// TODO: handle exception
			
			e.printStackTrace();
		}
	}

}
