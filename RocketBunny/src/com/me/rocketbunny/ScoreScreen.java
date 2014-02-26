package com.me.rocketbunny;

import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.me.rocketbunny.actors.TextActor;


public class ScoreScreen extends RocketBunnyScreen {

	TextActor score;
	TextActor retry;
	
	public ScoreScreen(RocketBunny game) {
		super(game);
		
		score = new TextActor("Score is over" + 9000, GV.screen_width/2-GV.k*2, GV.screen_height/2);
		retry = new TextActor("touch to try again", GV.screen_width/2-GV.k*2, GV.screen_height/2-GV.k*2);
		retry.setBounds(0, 0, GV.screen_width, GV.screen_height);
		
		retry.addListener(new ClickListener() {
			@Override
			public void clicked(InputEvent event, float x, float y) {
				GV.screen.game.gotoPlayerScreen();
				super.clicked(event, x, y);
			}
		});
		
		stage.addActor(score);
		stage.addActor(retry);
	}
 
}
