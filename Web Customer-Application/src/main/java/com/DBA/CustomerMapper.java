package com.DBA;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.Modal.Customer;

public class CustomerMapper implements RowMapper<Customer> {
	
	@Override
	public Customer mapRow(ResultSet rs,int arg1) throws SQLException{
		
		Customer cu = new Customer();
		
		cu.setCid(rs.getInt(1));
		cu.setCname(rs.getString(2));
		cu.setAddress(rs.getString(3));
		cu.setContact(rs.getString(4));
		cu.setEmail(rs.getString(5));
		cu.setPassword(rs.getString(6));
		
		return cu;
		
	}
	
}
