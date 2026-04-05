package com.design.bridge;

public class NetflixVideo extends Video{
    public NetflixVideo(VideoProcessor processor) {
        super(processor);
    }

    @Override
    public void play(String videoFile) {
    	videoProcessor.process(videoFile);
    }
}