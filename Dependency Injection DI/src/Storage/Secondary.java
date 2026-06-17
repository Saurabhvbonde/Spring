package Storage;

public class Secondary implements SecondaryStorage {
	private String type;
	private String speed;
	private String s_capacity;
	
	public Secondary(String type, String speed, String s_capacity) {
		super();
		this.type = type;
		this.speed = speed;
		this.s_capacity = s_capacity;
	}
	public Secondary() {
		
	}
	public String getS_capacity() {
		return s_capacity;
	}

	public void setS_capacity(String s_capacity) {
		this.s_capacity = s_capacity;
	}

	public void setType(String type) {
		this.type = type;
	}

	public void setSpeed(String speed) {
		this.speed = speed;
	}

	@Override
	public String getType() {
		// TODO Auto-generated method stub
		return type;
	}

	@Override
	public String getSpeed() {
		// TODO Auto-generated method stub
		return speed;
	}

	@Override
	public String getStorageCapacity() {
		// TODO Auto-generated method stub
		return s_capacity;
	}

}
