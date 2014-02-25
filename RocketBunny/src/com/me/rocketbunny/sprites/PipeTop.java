package com.me.rocketbunny.sprites;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.Texture.TextureFilter;
import com.badlogic.gdx.graphics.g2d.Sprite;

public class PipeTop extends Sprite {

	Texture top;
	
	public PipeTop() {
		super();
		top = new Texture(Gdx.files.internal("data/pipe_top.png"));
		top.setFilter(TextureFilter.Nearest, TextureFilter.Nearest);
		
		setRegion(top);
		setSize(top.getWidth(), top.getHeight());
		setOrigin(top.getWidth() / 2, top.getHeight() / 2);
		setScale(2);
	}
}
