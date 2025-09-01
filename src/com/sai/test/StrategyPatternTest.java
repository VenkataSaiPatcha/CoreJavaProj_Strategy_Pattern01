package com.sai.test;

import com.sai.comp.Vehicle;
import com.sai.factory.VehicleFactory;

public class StrategyPatternTest 
{
	public static void main(String[] args) 
	{	
		Vehicle vehicle = VehicleFactory.getInstance("electric");
			vehicle.journey("Hyderabad", "Kavali");
		
		
	}

}
