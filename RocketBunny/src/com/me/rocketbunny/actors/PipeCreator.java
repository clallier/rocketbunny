package com.me.rocketbunny.actors;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.utils.Array;
import com.me.rocketbunny.GV;
import com.me.rocketbunny.sprites.PipeBottom;
import com.me.rocketbunny.sprites.PipeCenter;
import com.me.rocketbunny.sprites.PipeTop;

public class PipeCreator extends Actor {
	
	Array<Group> pipes;
	int currentX;
	//Sprite top, center, bottom;
	
	public PipeCreator() {
		super();
		/*
		top = new PipeTop();
		top .setPosition(0, GV.k*2);
		
		center = new PipeCenter();
		center.setPosition(0, GV.k);
		
		bottom = new PipeBottom();
		bottom.setPosition(0, 0);
		*/
		
		currentX = 0;
		pipes = new Array<Group>();
		for(int i=0; i<40; ++i)
			createPipeGroup();
		
		setBounds(0, 0, GV.screen_width, GV.screen_height);
	}
	
	public void createPipeGroup() {
		Group group = new Group();
		float holeSize = MathUtils.random(2, 10);
		int begin = MathUtils.floor(6 - holeSize/2);
		int end = MathUtils.floor(6 + holeSize/2);
			
		// parts
		boolean last = true;
		for(int i=0; i<12; ++i) {
			
			// nothing to add
			if(i> begin && i<=end) {				
				last = false;
			}
			
			// add top block
			else if(i == begin) {
				Image top = new Image(new PipeTop());
				top.scaleBy(2);
				group.addActor(top);
				top.setPosition(0, (i+1)*GV.k);
				last = true;
			}
			
			// add center block 
			else if(last == true) {
				Image center = new Image(new PipeCenter());
				center.scaleBy(2);
				group.addActor(center);
				center.setPosition(0, (i+1)*GV.k);
			}
			
			// add bottom block
			else if(i > end && last == false) {
				Image bottom = new Image(new PipeBottom());
				bottom.scaleBy(2);
				group.addActor(bottom);
				bottom.setPosition(0, (i+1)*GV.k);
				last = true;
			}
			
			
		}
		
		group.setPosition(currentX, pipes.size*12*GV.k);
		pipes.add(group);
	}
	
	@Override
	public void act(float delta) {
		super.act(delta);
		for(Group g: pipes)
			g.setY(g.getY() - 40);
	}
	
	@Override
    public void draw (Batch batch, float parentAlpha) {
		super.draw(batch, parentAlpha);
		for(Group g: pipes)
			g.draw(batch, parentAlpha);
	
	}

	public void nextPipe() {
		currentX += 4*GV.k;
		pipes = new Array<Group>();
		for(int i=0; i<40; ++i)
			createPipeGroup();
	}
}
