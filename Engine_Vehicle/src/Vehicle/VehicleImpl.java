package Vehicle;

import Engine.EngineImpl;

public class VehicleImpl implements VehicleIner {
		private EngineImpl eml;
		
	public VehicleImpl(EngineImpl eml) {
			super();
			this.eml = eml;
		}



	@Override
	public void showDetails() {
		System.out.println("TYPE :"+eml.getengineType());
		System.out.println("E_NUMBER :"+eml.getNumber());

	}

}
