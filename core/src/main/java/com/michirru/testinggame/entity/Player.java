package com.michirru.testinggame.entity;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;

public class Player extends BaseCharacter{

    private Texture texture;
    private Texture shadow;

    public Player(Vector2 pos, float spd, float width, float height) {
        super(pos, spd, width, height);
        texture = new Texture("test_character.png");
        shadow = new Texture("shadow.png");
        
    }

    public void moveUp(float dt) {
        position.y += speed * dt;
    }

    public void moveDown(float dt) {
        position.y -= speed * dt;
    }

    public void moveLeft(float dt) {
        position.x -= speed * dt;
    }

    public void moveRight(float dt) {
        position.x += speed * dt;
    }

    @Override
    public void update(float dt) {
        body.setPosition(position);
    }

    @Override
    public void render(SpriteBatch sb) {
        sb.draw(shadow, position.x, position.y - 5);
        sb.draw(texture, position.x, position.y);
    }

    @Override
    public void action() {
        
    }
}
