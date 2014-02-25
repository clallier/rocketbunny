package com.me.rocketbunny;

public class PlayerScreen extends RocketBunnyScreen {

    PipeCreator pipe;

    public PlayerScreen() {
        super();
        this.pipe = new PipeCreator();
        this.stage.addActor(this.pipe);
    }

}
