package com.sai.comp;

import com.sai.comp.IEngine;
// target class
public class Vehicle 
{
	// Has a property
	private IEngine engine;
	
	public void setEngine(IEngine engine)
	{
		this.engine = engine;
	}
	public void journey(String startPlace, String endPlace)
	{
		engine.startEngine();
		System.out.println("Journey started from : "+startPlace);
		
		engine.endEngine();
		System.out.println("Journey ended at : "+endPlace);
	}

}
