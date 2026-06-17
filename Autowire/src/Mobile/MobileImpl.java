package Mobile;

import org.springframework.beans.factory.annotation.Autowired;

import Camera.CameraImpl;
import Processor.ProcessorImpl;

public class MobileImpl implements MobileInterface {
	private String mName;
	@Autowired
	private CameraImpl c;
	private ProcessorImpl p;
	

	
	public MobileImpl(CameraImpl c, ProcessorImpl p, String mName) {
		super();
		this.c = c;
		this.p = p;
		this.mName = mName;
	}

	public MobileImpl() {
		
	}
	@Override
	public void getMobileDetails() {
		System.out.println("Mobile Name :"+mName);
		System.out.println("Front Camera :"+c.getFrontCameraDetails());
		System.out.println("Rear Camera :"+c.getRearCameraDetails());
		System.out.println("Processor Type :"+p.getProcessorType());
		System.out.println("Processor Speed :"+p.getProcessorSpeed());

	}
	

	public String getmName() {
		return mName;
	}

	public void setmName(String mName) {
		this.mName = mName;
	}

	public CameraImpl getC() {
		return c;
	}
	public void setC(CameraImpl c) {
		this.c = c;
	}

	public ProcessorImpl getP() {
		return p;
	}

	public void setP(ProcessorImpl p) {
		this.p = p;
	}

	
}
