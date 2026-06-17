package POJOClass;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
	@Table(name="person")
	public class Person {
	
	@Id
	@Column(name="p_id")
	private int P_id;
	@Column(name="name")
	private String name;
	@Column(name="city")
	private String city;
	@Column(name="adhar")
	private String adhar;
	@Column(name="annual_income")
	private int annual_income;
	@Column(name="email")
	private String email;
	
	public Person(int p_id, String name, String city, String adhar, int annual_income, String email) {
		super();
		P_id = p_id;
		this.name = name;
		this.city = city;
		this.adhar = adhar;
		this.annual_income = annual_income;
		this.email = email;
	}
	public Person() {
		
	}
	public int getP_id() {
		return P_id;
	}
	public void setP_id(int p_id) {
		P_id = p_id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getAdhar() {
		return adhar;
	}
	public void setAdhar(String adhar) {
		this.adhar = adhar;
	}
	public int getAnnual_income() {
		return annual_income;
	}
	public void setAnnual_income(int annual_income) {
		this.annual_income = annual_income;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}

}
