package com.design.command;


//CONCRETE RECEIVER CLASS
public class TV implements Device{

	@Override
	public void turnOn() {
		System.out.println("TV is On");
		
	}

	@Override
	public void turnOff() {
		System.out.println("TV is off");
		
	}
	
	 public void changeChannel() {
	        System.out.println("Channel changed");
	    }

}
