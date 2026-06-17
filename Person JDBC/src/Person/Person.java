package Person;

public class Person {
	private int pid;
	private String name;
	private String city;
	private String adhar;
	private int annual_income;
	private String email;
	
	public Person(int pid, String name, String city, String adhar, int annual_income, String email) {
		super();
		this.pid = pid;
		this.name = name;
		this.city = city;
		this.adhar = adhar;
		this.annual_income = annual_income;
		this.email = email;
	}
	public Person() {
		
	}
	public int getPid() {
		return pid;
	}
	public void setPid(int pid) {
		this.pid = pid;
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
