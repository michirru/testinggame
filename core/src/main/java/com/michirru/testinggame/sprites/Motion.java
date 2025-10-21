package com.michirru.testinggame.sprites;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Logger;

public class Motion {
    private static final Logger log = new Logger(Motion.class.getName(), Logger.DEBUG);

    private final Vector2 pos;

    private Animation<TextureRegion> animation;
    private Sprite sprite;
    private TextureRegion frame;

    private boolean flipX;

    public Motion(Texture texture, int frameCount, float duration, Vector2 position) {
        setTexture(texture, frameCount, duration);
        pos = position;
    }

    public final void setTexture(Texture texture, int frameCount, float duration) {
        TextureRegion[][] tmp = TextureRegion.split(texture, texture.getWidth() / frameCount, texture.getHeight());
        TextureRegion[] frames = new TextureRegion[frameCount];

        System.arraycopy(tmp[0], 0, frames, 0, frameCount);

        animation = new Animation<>(duration, frames);
        sprite = new Sprite(animation.getKeyFrame(0));
    }

    public void setFlipX(boolean flip) {
        if(flipX != flip) {
            flipX = !flipX;
        }
    }

    public void update(float deltaTime) {
        frame = animation.getKeyFrame(deltaTime, true);
        log.debug(frame.toString());
    }

    public TextureRegion getKeyFrame() {
        return frame;
    }

    public Sprite getSprite() {
        return sprite;
    }

    public Vector2 getPosition() {
        return pos;
    }
}
