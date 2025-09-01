package com.sai.comp;

public class ElectricEngine  implements IEngine
{
	@Override
	public void startEngine() 
	{
		System.out.println("Electric engine is started");
	}
	@Override
	public void endEngine() 
	{
	System.out.println("Electric engine is ended");	
	}

}
