package com.Modal;



public class Customer {

	private int cid;
	private String cname;
	private String address;
	private String contact;
	private String email;
	private String password;
	public Customer(int cid, String cname, String address, String contact, String email, String password) {
		super();
		this.cid = cid;
		this.cname = cname;
		this.address = address;
		this.contact = contact;
		this.email = email;
		this.password = password;
	}
	
	public Customer() {
		// TODO Auto-generated constructor stub
	}

	public int getCid() {
		return cid;
	}
	public void setCid(int cid) {
		this.cid = cid;
	}
	public String getCname() {
		return cname;
	}
	public void setCname(String cname) {
		this.cname = cname;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getContact() {
		return contact;
	}
	public void setContact(String contact) {
		this.contact = contact;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
}
