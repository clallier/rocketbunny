package com.me.rocketbunny;

import com.badlogic.gdx.Game;

/**
 * TOdo multi screen => 1 stage by screen
 * @author Godjam
 *
 */
public class RocketBunny extends Game {

	RocketBunnyScreen screen;

	@Override
	public void create() {
        this.screen = new PlayerScreen();
		setScreen(this.screen);
	}

	@Override
	public void resume() {
		this.screen.resume();
	}

}
