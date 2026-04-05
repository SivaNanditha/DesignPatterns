package com.design.mediator;

public class AirportControlTower implements AirTrafficControlTower {

	@Override
	public void requestTakeoff(Airplane airplane) {
		airplane.notifyAirTrafficControl("Requesting Take off clearance");
		
	}

	@Override
	public void requestLanding(Airplane airplane) {
		airplane.notifyAirTrafficControl("requesting landing clearance");
		
	}

}
