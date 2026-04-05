package com.design.bridge;

public class YoutubeVideo extends Video{
    public YoutubeVideo(VideoProcessor processor) {
        super(processor);
    }

    @Override
    public void play(String videoFile) {
        videoProcessor.process(videoFile); //Processed as per given processor
        //Now play
    }
}
