package com.me.rocketbunny;

import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.me.rocketbunny.actors.PipeCreator;


public class CreatorScreen extends RocketBunnyScreen {
	
	PipeCreator piper;
	
	public CreatorScreen(RocketBunny game) {
		super(game);
		piper = new PipeCreator();
		piper.addListener(new ClickListener() {
			public void clicked(InputEvent event, float x, float y) {
				piper.nextPipe();
				super.clicked(event, x, y);
			}
		});
		stage.addActor(piper);
	}
	
}
