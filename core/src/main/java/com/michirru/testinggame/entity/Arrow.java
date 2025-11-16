package com.michirru.testinggame.entity;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;

public class Arrow extends Projectile {
    private Texture texture;
    public float range;
    private float distance;

    public Arrow(Vector2 pos, float spd, float width, float height, float angle, float range, Texture texture) {
        super(pos, spd, width, height, angle);
        distance = 0;
        this.range = range;
        this.texture = texture;
    }

    @Override
    public void action() {
        active = false;
    }

    @Override
    public void update(float dt) {
        position.add(velocity.cpy().scl(dt));
        body.setPosition(position);
        distance++;
        if(distance > range) {
            active = false;
        }
    }

    @Override
    public void render(SpriteBatch sb) {
        // width++;
        // height++;
        
        // System.out.println(width + " - " + height);
        sb.draw(texture, position.x, position.y, width, height);
    }

    @Override
    public void dispose() {
        body = null;
        velocity = null;
        position = null;
    }
}
