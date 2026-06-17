package Storage;

public class MainStorageImpl implements MainStorage {
		private String capacity;
	
	public MainStorageImpl(String capacity) {
			super();
			this.capacity = capacity;
		}
	public MainStorageImpl() {
		
	}
	
	public String getCapacity() {
			return capacity;
		}
	public void setCapacity(String capacity) {
			this.capacity = capacity;
		}

	@Override
	public String getStorageCapacity() {
		// TODO Auto-generated method stub
		return capacity;
	}

}
