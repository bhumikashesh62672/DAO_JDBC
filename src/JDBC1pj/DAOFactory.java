package JDBC1pj;

public class DAOFactory {
	static CustomerDAO cdao;
	
	static {
		cdao = new CustomerDAOImpl();
	}
	
	public static CustomerDAO getCustomerDAO() {
		System.out.println("dao factory");
		return cdao;
	}

}
