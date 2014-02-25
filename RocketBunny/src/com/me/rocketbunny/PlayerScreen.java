package com.me.rocketbunny;

import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.me.rocketbunny.actors.Bunny;
import com.me.rocketbunny.actors.PipeCreator;


public class PlayerScreen extends RocketBunnyScreen {

    PipeCreator piper;
    Bunny bunny;

    public PlayerScreen() {
        super();
        this.piper = new PipeCreator();
        this.piper.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                PlayerScreen.this.piper.nextPipe();
                super.clicked(event, x, y);
            }
        });
        this.bunny = new Bunny();
        this.stage.addActor(this.piper);
        this.stage.addActor(this.bunny);
    }

}
