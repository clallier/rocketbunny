package com.me.rocketbunny;


public class CreatorScreen extends RocketBunnyScreen {
	
	PipeCreator pipe;
	
	public CreatorScreen() {
		super();
		pipe = new PipeCreator();
		stage.addActor(pipe);
	}
	
}
