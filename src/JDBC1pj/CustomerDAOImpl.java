package JDBC1pj;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAOImpl implements CustomerDAO {

	
	
	@Override
	public int addCustomer(Customer cust) {
		
		Connection conn=null;
		PreparedStatement ps=null;
		//ResultSet rs=null;
		int x=0;
		
		try {
		 conn=DataSourceUtil.getConnection();
		 String sql="insert into Customers values(?,?,?,?,?)";
		 ps=conn.prepareStatement(sql);
		 
		 ps.setInt(1, cust.getCid());
		 ps.setString(2, cust.getCname());
		 ps.setString(3, cust.getEmail());
		 ps.setLong(4, cust.getPhone());
		 ps.setString(5, cust.getCity());
		 
		 x=ps.executeUpdate();
		 
		}catch (Exception e) {
			e.printStackTrace();
		}
		finally {
			DataSourceUtil.clean(ps, conn);
		}
		return x;
	}

	@Override
	public int UpdateCutomer(Customer cust) {
		Connection conn=null;
		PreparedStatement ps=null;
		//ResultSet rs=null;
		int x=0;
		
		try {
			System.out.println("start");
		 conn=DataSourceUtil.getConnection();
		 String sql="update Customers set Cname=?,email=?,phone=?,city=? where Cid=?";
		 ps=conn.prepareStatement(sql);
		 
		
		 ps.setString(1, cust.getCname());
		 ps.setString(2, cust.getEmail());
		 ps.setLong(3, cust.getPhone());
		 ps.setString(4, cust.getCity());
		 ps.setInt(5, cust.getCid());
		 
		 x=ps.executeUpdate();
		 System.out.println("record updated");
		 
		}catch (Exception e) {
			e.printStackTrace();
		}
		finally {
			DataSourceUtil.clean(ps, conn);
		}
		return x;
	}

	@Override
	public int DeleteCustomer(int cid) {
		Connection conn=null;
		PreparedStatement ps=null;
		//ResultSet rs=null;
		int x=0;
		
		try {
		 conn=DataSourceUtil.getConnection();
		 String sql="delete from customers where cid=?";
		 ps=conn.prepareStatement(sql);
		 
		 ps.setInt(1, cid);
		
		 
		 x=ps.executeUpdate();
		 
		}catch (Exception e) {
			e.printStackTrace();
		}
		finally {
			DataSourceUtil.clean(ps, conn);
		}
		return x;
	}

	@Override
	public Customer getCustomerById(int cid) {
		Connection conn=null;
		PreparedStatement ps=null;
		ResultSet rs=null;
		Customer cust=null;
		
		try {
		 conn=DataSourceUtil.getConnection();
		 String sql="select * from Customers where cid=?";
		 ps=conn.prepareStatement(sql);
		 
		 ps.setInt(1, cid);
		
		 
		 rs=ps.executeQuery();
		 
		 if(rs.next()) {
			 cust=new Customer();
			 cust.setCid(rs.getInt(1));
			 cust.setCname(rs.getString(2));
			 cust.setEmail(rs.getString(3));
			 cust.setPhone(rs.getLong(4));
			 cust.setCity(rs.getString(5));
			 
		 }
		 
		}catch (Exception e) {
			e.printStackTrace();
		}
		finally {
			DataSourceUtil.clean(ps, conn);
		}
		return cust;
	}

	
	@Override
	public Customer getCustomerByEmail(String email) {
		Connection conn=null;
		PreparedStatement ps=null;
		ResultSet rs=null;
		Customer cust=null;
		
		try {
		 conn=DataSourceUtil.getConnection();
		 String sql="select * from Customers where email=?";
		 ps=conn.prepareStatement(sql);
		 
		 ps.setString(1, email);
		
		 
		 rs=ps.executeQuery();
		 
		 if(rs.next()) {
			 cust=new Customer();
			 cust.setCid(rs.getInt(1));
			 cust.setCname(rs.getString(2));
			 cust.setEmail(rs.getString(3));
			 cust.setPhone(rs.getLong(4));
			 cust.setCity(rs.getString(5));
			 
		 }
		 
		}catch (Exception e) {
			e.printStackTrace();
		}
		finally {
			DataSourceUtil.clean(ps, conn);
		}
		return cust;
	}

	@Override
	public List<Customer> getAllCustomer() {
		Connection conn=null;
		PreparedStatement ps=null;
		ResultSet rs=null;
		
		List<Customer> custlist=null;
		
		try {
		 conn=DataSourceUtil.getConnection();
		 String sql="select * from Customers";
		 ps=conn.prepareStatement(sql);
		 
		 
		
		 
		 rs=ps.executeQuery();
		
		 custlist= new ArrayList<Customer>();
		 while(rs.next()) {
			 Customer cust=new Customer();
			 cust.setCid(rs.getInt(1));
			 cust.setCname(rs.getString(2));
			 cust.setEmail(rs.getString(3));
			 cust.setPhone(rs.getLong(4));
			 cust.setCity(rs.getString(5));
			 
			 custlist.add(cust);
			 
		 }
		 
		 
		 
		}catch (Exception e) {
			e.printStackTrace();
		}
		finally {
			DataSourceUtil.clean(ps, conn);
		}
		return custlist;
	}

}
