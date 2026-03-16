package JDBC1pj;

import java.util.List;

public class CustCall {

	public static void main(String[] args) {
		
		/*
		 * 
		// for insert data
		Customer cust=new Customer(104, "kajal", "k@gmail.com",834546, "indore");
		CustomerDAO cdao=DAOFactory.getCustomerDAO();
		cdao.addCustomer(cust);
		*/
		
		/*
		 // for update data 
		Customer cust=new Customer(103, "anjali", "a@gmail.com",834546, "blore");
		CustomerDAO cdao=DAOFactory.getCustomerDAO();
		cdao.UpdateCutomer(cust);
		System.out.println("calling");
		*/
		
		//Customer cust=new Customer();
		/*
		 // for delete record
		
		CustomerDAO cdao=DAOFactory.getCustomerDAO();
		cdao.DeleteCustomer(104);
		*/
		
		/*
		CustomerDAO cdao=DAOFactory.getCustomerDAO();
		 Customer cust=cdao.getCustomerById(104);
		System.out.println(cust);
		
		
		
		CustomerDAO cdao=DAOFactory.getCustomerDAO();
		 Customer cust=cdao.getCustomerByEmail("bhumi@gmail.com");
		System.out.println(cust);
		
		*/
		
		CustomerDAO cdao=DAOFactory.getCustomerDAO();
		 List<Customer> cust=cdao.getAllCustomer();
		 for(Customer c:cust) {
		System.out.println(c);
		 }
		
	}

}
