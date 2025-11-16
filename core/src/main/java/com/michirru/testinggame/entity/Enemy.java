package com.michirru.testinggame.entity;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;

public class Enemy extends BaseCharacter {

    private Player player;
    private Texture texture;

    public Enemy(Vector2 pos, float spd, float width, float height, Player player) {
        super(pos, spd, width, height);
        this.player = player;
        texture = new Texture("test_character.png");
    }

    @Override
    public void update(float dt) {
        Vector2 direction = new Vector2(player.position).sub(position);
        if(direction.len() > 1e-3)
            direction.nor();
        position.add(direction.scl(speed * dt));
        body.setPosition(position);
    }

    @Override
    public void render(SpriteBatch sb) {
        sb.draw(texture, position.x, position.y);
    }

    @Override
    public void action() {
        
    }

}
