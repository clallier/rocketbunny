package com.me.rocketbunny.sprites;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.Texture.TextureFilter;
import com.badlogic.gdx.graphics.g2d.Sprite;

public class PipeCenter extends Sprite {
	Texture center;
	
	public PipeCenter() {
		super();
		center = new Texture(Gdx.files.internal("data/pipe_center.png"));
		center.setFilter(TextureFilter.Nearest, TextureFilter.Nearest);

		setRegion(center);
		setSize(center.getWidth(), center.getHeight());
		setOrigin(center.getWidth() / 2, center.getHeight() / 2);
		setScale(2);
	}
}
