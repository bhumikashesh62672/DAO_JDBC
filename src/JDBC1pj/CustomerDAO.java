package JDBC1pj;

import java.util.List;

public interface CustomerDAO {

	int addCustomer(Customer cust);
	int UpdateCutomer(Customer cust);
	int DeleteCustomer(int cid);
	Customer getCustomerById(int cid);
	Customer getCustomerByEmail(String email);
	List<Customer> getAllCustomer();
}
