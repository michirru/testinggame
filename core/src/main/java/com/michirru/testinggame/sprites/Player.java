package com.michirru.testinggame.sprites;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

public class Player {

    private final Vector2 position;
    private final Motion animation;
    private final Rectangle bounds;

    private Texture texture;


    public Player(String texturePath, int textureCount, int posX, int posY) {
        position = new Vector2(posX, posY);
        texture = new Texture(texturePath);
        animation = new Motion(texture, 2, 0.5f, position);
        bounds = new Rectangle(posX, posY, texture.getWidth() / textureCount, texture.getHeight());

    }

    public Player() {
        position = new Vector2(0, 0);
        texture = new Texture("default_character.png");
        animation = new Motion(texture, 2, 0.5f, position);
        bounds = new Rectangle(position.x, position.y, texture.getWidth() / 2, texture.getHeight());

    }
    
    public void update(float posX, float posY) {
        position.set(posX, posY);
        bounds.setPosition(position);
    }

    public Motion getAnimation() {
        return animation;
    }

    public void dispose() {
        texture.dispose();
    }
}
