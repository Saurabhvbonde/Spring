package Device;

import Storage.MainStorageImpl;
import Storage.Secondary;

public class DeviceDetails implements DeviceDetailsInterface {
	
	private MainStorageImpl mpl;
	private Secondary sd;
	

	public DeviceDetails(MainStorageImpl mpl, Secondary sd) {
		super();
		this.mpl = mpl;
		this.sd = sd;
	}
	
	public DeviceDetails() {
		
	}

	public MainStorageImpl getMpl() {
		return mpl;
	}

	public void setMpl(MainStorageImpl mpl) {
		this.mpl = mpl;
	}

	public Secondary getSd() {
		return sd;
	}

	public void setSd(Secondary sd) {
		this.sd = sd;
	}

	@Override
	public void getDeviceDetails() {
		System.out.println("RAM"+mpl.getStorageCapacity());
		System.out.println("EE"+sd.getType());
		System.out.println("Mbps"+sd.getSpeed());
		System.out.println("ROM"+sd.getS_capacity());

	}

}
