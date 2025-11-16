package com.michirru.testinggame;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.InputAdapter;
import com.michirru.testinggame.entity.Player;

public class InputManager extends InputAdapter{

    private final Player player;
    
    public InputManager(Player pl) {
        player = pl;
    }

    public void update(float dt) {
        if(Gdx.input.isKeyPressed(Keys.W)) player.moveUp(dt);
        if(Gdx.input.isKeyPressed(Keys.S)) player.moveDown(dt);
        if(Gdx.input.isKeyPressed(Keys.A)) player.moveLeft(dt);
        if(Gdx.input.isKeyPressed(Keys.D)) player.moveRight(dt);
    }
}
