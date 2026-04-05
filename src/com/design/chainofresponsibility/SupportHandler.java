package com.design.chainofresponsibility;

public interface SupportHandler {
	
	void handleRequest(Request request);
	void setNextHandler(SupportHandler handler);

}
