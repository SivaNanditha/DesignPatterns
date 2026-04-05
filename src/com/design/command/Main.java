package com.design.command;

public class Main {
	
	public static void main(String[] args) {
		
		Stereo strereo = new Stereo();
		TV tv = new TV();
		
		Command adjustVolume = new AdjustVolumeCommand(strereo);
		Command turnOnTv = new TurnOnCommand(tv);
		Command turnOffTv = new TurnOffCommand(tv);
		Command turnOnStereo = new TurnOnCommand(strereo);
		Command turnOffStereo= new TurnOffCommand(strereo);
		Command changeChannel = new ChangeChannelCommand(tv);
		
		RemoteControl remote = new RemoteControl();
		
		
		
		remote.setCommand(turnOnTv);
		remote.pressButton();
		
		remote.setCommand(changeChannel);
		remote.pressButton();
		
			
		remote.setCommand(turnOffTv);
		remote.pressButton();
		
		remote.setCommand(turnOnStereo);
		remote.pressButton();
		
		remote.setCommand(adjustVolume);
		remote.pressButton();
						
		remote.setCommand(turnOffStereo);
		remote.pressButton();
		
		
	}

}
