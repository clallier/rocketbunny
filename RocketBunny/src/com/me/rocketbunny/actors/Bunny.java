package com.me.rocketbunny.actors;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.Texture.TextureFilter;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.scenes.scene2d.Actor;

public class Bunny extends Actor {
    Texture bunny;
    Sprite bunnySprite;
    public Bunny() {
        super();
        this.bunny = new Texture(Gdx.files.internal("data/bunny1.png"));
        this.bunny.setFilter(TextureFilter.Nearest, TextureFilter.Nearest);

        this.bunnySprite = new Sprite(this.bunny);
        this.bunnySprite.setPosition(100, 100);
        // setRegion(this.bunny);
        // setOrigin(bunny.getWidth() / 2, bunny.getHeight() / 2);
        this.bunnySprite.setScale(6);
    }

    @Override
    public void draw(Batch batch, float parentAlpha) {
        super.draw(batch, parentAlpha);
        this.bunnySprite.draw(batch, parentAlpha);
    }

}
