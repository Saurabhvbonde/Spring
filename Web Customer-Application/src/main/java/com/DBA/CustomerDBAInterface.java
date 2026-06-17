package com.DBA;

import java.util.List;

import com.Modal.Customer;

public interface CustomerDBAInterface {

	public boolean login(String em,String ps);
	public void addNewCustomer(Customer cu);
	public void updateCustomer(String con,int cid);
	public void deleteCustomer(int id);
	public  List<Customer> disp();
	
}
