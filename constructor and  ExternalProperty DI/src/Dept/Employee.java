package Dept;

public class Employee implements DeptDetails {
		private int empno;
		private String ename;
		private String sal;
		DepartmentImpl de;
			
	public Employee(int empno, String ename, String sal, DepartmentImpl de) {
			super();
			this.empno = empno;
			this.ename = ename;
			this.sal = sal;
			this.de = de;
		}

	public Employee() {
		
	}

	@Override
	public void getDetails() {
		System.out.println("Empno :-"+empno);
		System.out.println("Ename :-"+ename);
		System.out.println("Salary :-"+sal);
		System.out.println("Dname :-"+de.getDname());
		System.out.println("DCode :-"+de.getCode());
		System.out.println("DLocation :-"+de.getDlocation());
		
	}

	public int getEmpno() {
		return empno;
	}

	public void setEmpno(int empno) {
		this.empno = empno;
	}

	public String getEname() {
		return ename;
	}

	public void setEname(String ename) {
		this.ename = ename;
	}

	public String getSal() {
		return sal;
	}

	public void setSal(String sal) {
		this.sal = sal;
	}

	public DepartmentImpl getDe() {
		return de;
	}

	public void setDe(DepartmentImpl de) {
		this.de = de;
	}

	
}
