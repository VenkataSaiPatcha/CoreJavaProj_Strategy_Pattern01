package com.sai.factory;

import com.sai.comp.DesielEngine;
import com.sai.comp.ElectricEngine;
import com.sai.comp.IEngine;
import com.sai.comp.PetrolEngine;
import com.sai.comp.Vehicle;

public class VehicleFactory 
{
	public static Vehicle getInstance(String vehicleType)
	{
		IEngine engine = null;
		if(vehicleType.equals("petrol"))
			engine = new PetrolEngine();
		else if(vehicleType.equals("desiel"))
			engine = new DesielEngine();
		else if (vehicleType.equals("electric"))
			engine = new ElectricEngine();
		else 
			throw new IllegalArgumentException("Invalid input value");
		
		Vehicle vehicle = new Vehicle();
		vehicle.setEngine(engine);
		return vehicle;
	}
}
