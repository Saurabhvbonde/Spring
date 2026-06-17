package Processor;

public class ProcessorImpl implements ProcessorInterface {
	private String PType;
	private String PSpeed;

	public ProcessorImpl(String pType, String pSpeed) {
		super();
		PType = pType;
		PSpeed = pSpeed;
	}
	
	public ProcessorImpl() {
		
	}

	public String getPType() {
		return PType;
	}

	public void setPType(String pType) {
		PType = pType;
	}

	public String getPSpeed() {
		return PSpeed;
	}

	public void setPSpeed(String pSpeed) {
		PSpeed = pSpeed;
	}

	@Override
	public String getProcessorType() {
		return PType;
	}

	@Override
	public String getProcessorSpeed() {
		return PSpeed;
	}

}
