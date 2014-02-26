package com.me.rocketbunny;

import com.me.rocketbunny.actors.TextActor;


public class ScoreScreen extends RocketBunnyScreen {

	TextActor score;
	
	public ScoreScreen(RocketBunny game) {
		super(game);
		
		score = new TextActor("Score is over" + 9000, GV.screen_width/2-GV.k*2, GV.screen_height/2);
		stage.addActor(score);
	}
 
}
