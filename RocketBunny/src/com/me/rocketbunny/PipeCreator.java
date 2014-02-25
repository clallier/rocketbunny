package com.me.rocketbunny;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.Texture.TextureFilter;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.scenes.scene2d.Actor;

public class PipeCreator extends Actor {
	Texture top, center, bottom;
	Sprite topSprite, centerSprite, bottomSprite;

	public PipeCreator() {
		top = new Texture(Gdx.files.internal("data/pipe_top.png"));
		top.setFilter(TextureFilter.Nearest, TextureFilter.Nearest);
		topSprite = new Sprite(top);
		topSprite.setPosition(0, 64*2);
		topSprite.setScale(2);
		
		center = new Texture(Gdx.files.internal("data/pipe_center.png"));
		center.setFilter(TextureFilter.Nearest, TextureFilter.Nearest);
		centerSprite = new Sprite(center);
		centerSprite.setPosition(0, 32*2);
		centerSprite.setScale(2);
		
		bottom = new Texture(Gdx.files.internal("data/pipe_bottom.png"));
		bottom.setFilter(TextureFilter.Nearest, TextureFilter.Nearest);
		bottomSprite = new Sprite(bottom);
		bottomSprite.setPosition(0, 0);
		bottomSprite.setScale(2);
	}
	
	@Override
    public void draw (Batch batch, float parentAlpha) {
		super.draw(batch, parentAlpha);
		topSprite.draw(batch);
		centerSprite.draw(batch);
		bottomSprite.draw(batch);
    }
}
