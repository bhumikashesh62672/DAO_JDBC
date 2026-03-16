package JDBC_new;

import java.sql.*;

import org.apache.commons.dbcp2.BasicDataSource;

public class BasicDS {

	public static void main(String[] args) {

		Connection conn=null;

		PreparedStatement ps=null;

		ResultSet rs=null;
		// DataSource ds=null;
		
       BasicDataSource dbcp=null;
		 

		try{
			dbcp=new BasicDataSource();

		dbcp.setDriverClassName("com.mysql.cj.jdbc.Driver");

		dbcp.setUrl("jdbc:Mysql://localhost:3306/sdits");

		dbcp.setUsername("root");

		dbcp.setPassword("");

		conn= dbcp.getConnection();

		String SQL="select * from friend";

		ps=conn.prepareStatement(SQL);

		rs=ps.executeQuery();

		while(rs.next()){
			
				 String name=rs.getString(1);
				 int ph=rs.getInt(2);
				 String add=rs.getString(3);
				 System.out.println(name+"\t"+ph+"\t"+add);
		        
           }
		System.out.println("Connection Created With DataSource");

		}
		catch (Exception e) {
			e.printStackTrace();
		}
			
		finally {
			try {
			if(rs!=null)rs.close();
			if(ps!=null)ps.close();
			if(dbcp!=null)dbcp.close();
			if(conn!=null)conn.close();
		  } 
	     catch (Exception e) {
			e.printStackTrace();
		}  
      }
		
	}

}
