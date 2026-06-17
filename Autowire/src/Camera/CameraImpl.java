package Camera;

public class CameraImpl implements CameraInterface {
	private String FCamera;
	private String RCamera;
	
	
	public CameraImpl(String fCamera, String rCamera) {
		super();
		FCamera = fCamera;
		RCamera = rCamera;
	}
	
	public CameraImpl() {
		
	}

	public String getFCamera() {
		return FCamera;
	}

	public void setFCamera(String fCamera) {
		FCamera = fCamera;
	}

	public String getRCamera() {
		return RCamera;
	}

	public void setRCamera(String rCamera) {
		RCamera = rCamera;
	}

	@Override
	public String getFrontCameraDetails() {
		
		return FCamera;
	}

	@Override
	public String getRearCameraDetails() {
		
		return RCamera;
	}

}
