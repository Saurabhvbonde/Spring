package Dept;

public class DepartmentImpl implements DepartmentInterface {
		private String dname;
		private String code;
		private String dlocation;
		
		
		
	public DepartmentImpl(String dname, String code, String dlocation) {
			super();
			this.dname = dname;
			this.code = code;
			this.dlocation = dlocation;
		}
	
	public DepartmentImpl() {
		
	}

	@Override
	public String getDeptCodeAndName() {
		// TODO Auto-generated method stub
		return dname+" "+code; 
	}

	@Override
	public String getDepartmentLocation() {
		// TODO Auto-generated method stub
		return dlocation;
	}

	public String getDname() {
		return dname;
	}

	public void setDname(String dname) {
		this.dname = dname;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getDlocation() {
		return dlocation;
	}

	public void setDlocation(String dlocation) {
		this.dlocation = dlocation;
	}
	
	

}
