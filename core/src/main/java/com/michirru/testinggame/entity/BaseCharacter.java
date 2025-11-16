package com.michirru.testinggame.entity;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Intersector;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

public abstract class BaseCharacter {

    public Rectangle body;
    public Vector2 position;
    public float speed;
    public float width;
    public float height;

    public BaseCharacter(Vector2 pos, float spd, float width, float height) {
        position = pos;
        speed = spd;
        body = new Rectangle(position.x, position.y, width, height);
    }

    public boolean overlaps(Rectangle foreignBody) {
        return Intersector.overlaps(body, foreignBody);
    }

    public abstract void action();
    public abstract void update(float dt);
    public abstract void render(SpriteBatch sb);
}
