package Engine;

public class EngineImpl implements EngineInterface {
		private String etype;
		private int number;
		
	public EngineImpl(String etype, int number) {
			super();
			this.etype = etype;
			this.number = number;
		}

	    
	
	public String getEtype() {
		return etype;
	}


	public void setEtype(String etype) {
		this.etype = etype;
	}

	public void setNumber(int number) {
		this.number = number;
	}


	@Override
	public String getengineType() {
		// TODO Auto-generated method stub
		return etype;
	}

	@Override
	public int getNumber() {
		// TODO Auto-generated method stub
		return number;
	}

}
