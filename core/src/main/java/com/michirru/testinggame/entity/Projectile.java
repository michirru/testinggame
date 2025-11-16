package com.michirru.testinggame.entity;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Intersector;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

public abstract class Projectile {

    public Rectangle body;
    public Vector2 velocity;
    public Vector2 position;
    public float speed;
    public float width;
    public float height;
    public boolean active;

    public Projectile(Vector2 pos, float spd, float width, float height, float angle) {
    // public Projectile(Vector2 pos, float spd, float width, float height) {
        position = pos;
        speed = spd;
        position = pos;
        this.width = width;
        this.height = height;
        velocity = new Vector2(spd * (float)Math.cos(angle), spd * (float)Math.sin(angle));
        body = new Rectangle(position.x, position.y, width, height);
        active = true;
    }
    
    public boolean isActive() {
        return active;
    }

    public boolean overlaps(Rectangle foreignBody) {
        return Intersector.overlaps(body, foreignBody);
    }

    public abstract void action();
    public abstract void update(float dt);
    public abstract void render(SpriteBatch sb);
    public abstract void dispose();
}
