package aop;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
	@Table(name="account")
public class Account {
	@Id
	@Column(name="acc_no")
	private int acc_no;
	@Column(name="name")
	private String name;
	@Column(name="acc_type")
	private int acc_type;
	
	public Account(int acc_no, String name, int acc_type) {
		super();
		this.acc_no = acc_no;
		this.name = name;
		this.acc_type = acc_type;
	}
	public Account() {
		
	}
	public int getAcc_no() {
		return acc_no;
	}
	public void setAcc_no(int acc_no) {
		this.acc_no = acc_no;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAcc_type() {
		return acc_type;
	}
	public void setAcc_type(int acc_type) {
		this.acc_type = acc_type;
	}
}
