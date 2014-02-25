package com.me.rocketbunny.sprites;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.Texture.TextureFilter;
import com.badlogic.gdx.graphics.g2d.Sprite;

public class PipeBottom extends Sprite {
	Texture bottom;
	
	public PipeBottom() {
		super();
		bottom = new Texture(Gdx.files.internal("data/pipe_bottom.png"));
		bottom.setFilter(TextureFilter.Nearest, TextureFilter.Nearest);

		setRegion(bottom);
		setOrigin(bottom.getWidth() / 2, bottom.getHeight() / 2);
		setScale(2);
	}
}
