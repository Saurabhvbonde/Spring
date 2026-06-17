package com.DBA;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;

import com.Modal.Customer;

public class ImplCustomerDBA implements CustomerDBAInterface {

	private JdbcTemplate jdbcTemp;
	
	public ImplCustomerDBA(JdbcTemplate jdbcTemp) {
		super();
		this.jdbcTemp = jdbcTemp;
	}
	public ImplCustomerDBA() {
		
	}
	
	public JdbcTemplate getJdbcTemp() {
		return jdbcTemp;
	}

	public void setJdbcTemp(JdbcTemplate jdbcTemp) {
		this.jdbcTemp = jdbcTemp;
	}

	
	
	public boolean login(String em,String ps) {
		
		Customer cu = new Customer();
		boolean temp = false;
		if(cu.getEmail().equals(em) && cu.getPassword().equals(ps))
		{
			temp = true;
		}
		
		
			return temp;
		
	}
	
	@Override
	public void addNewCustomer(Customer cu) {
		
		String qry = "insert into customer values("+cu.getCid()+",'"+cu.getCname()+"','"+cu.getAddress()+"','"+cu.getContact()+"','"+cu.getEmail()+"','"+cu.getPassword()+"')";
		int c = jdbcTemp.update(qry);
		
		if(c>0)
		{
			System.out.println("Customer Register Successfully");
		}
		else
		{
			System.out.println("Something Went Wrong");
		}
	}

	@Override
	public void updateCustomer(String con,int cid) {
		
		String u = "update customer set phone="+con+"where cid="+cid;
		int c = jdbcTemp.update(u);
		if(c>0)
		{
			System.out.println("Customer Update Successfully");
		}
		else
		{
			System.out.println("Something Went Wrong");
		}
		

	}

	@Override
	public void deleteCustomer(int id) {
		
		String d ="delete from customer where cid="+id;
		int c = jdbcTemp.update(d);

		if(c>0)
		{
			System.out.println("Customer Delete Successfully");
		}
		else
		{
			System.out.println("Something Went Wrong");
		}
	}

	@Override
	public List<Customer> disp() {
		
		return (List<Customer>) jdbcTemp.query("select * from customer", new CustomerMapper());
		
	}

}
