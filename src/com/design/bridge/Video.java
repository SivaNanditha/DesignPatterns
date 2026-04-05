package com.design.bridge;

public abstract class Video {
	
	public VideoProcessor videoProcessor;
	
	public Video(VideoProcessor processor) {
		this.videoProcessor=processor;
	}
	
	public abstract void play(String videoFile);

}
