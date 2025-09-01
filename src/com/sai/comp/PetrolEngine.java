package com.sai.comp;

public class PetrolEngine implements IEngine
{
	@Override
	public void startEngine() 
	{
		System.out.println("Petrol engine is started");
	}
	
	@Override
	public void endEngine()
	{
		System.out.println("Petrol engine is ended");
	}
	
}
