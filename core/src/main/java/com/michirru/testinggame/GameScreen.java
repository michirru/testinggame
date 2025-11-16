package com.michirru.testinggame;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;
import com.michirru.testinggame.entity.Arrow;
import com.michirru.testinggame.entity.BaseCharacter;
import com.michirru.testinggame.entity.Enemy;
import com.michirru.testinggame.entity.Player;
import com.michirru.testinggame.utils.CollisionUtils;

public class GameScreen implements Screen {

    private final Awiwi game;

    private final Player player;
    private final Array<BaseCharacter> characters = new Array<>();
    public InputManager inputManager;
    private final Array<Arrow> arrows = new Array<>();
    
    public GameScreen(final Awiwi game) {
        this.game = game;
        game.assetManager.load("test_character.png", Texture.class);
        game.assetManager.finishLoading();
        player = new Player(new Vector2(0, 0), 150f, 32f, 32f);
        BaseCharacter enemy = new Enemy(new Vector2(1024, 768), 125f, 32f, 32f, player);
        characters.add(enemy);
        inputManager = new InputManager(player);
        Gdx.input.setInputProcessor(inputManager);
    }

    private float getAngleFromTouch(Vector2 touchPos) {
        Vector2 screenCenter = new Vector2(Gdx.graphics.getWidth() / 2, Gdx.graphics.getHeight() / 2);
        return (float) Math.atan2(touchPos.y - screenCenter.y, touchPos.x - screenCenter.x);
    }

    private void spawnArrow(Vector2 pos, float spd, float width, float height, float angle) {
        arrows.add(new Arrow(pos, spd, width, height, angle, 200, game.assetManager.get("test_character.png")));
        System.out.println(arrows.size);
    }

    @Override
    public void show() {
        
    }

    @Override
    public void render(float delta) {
        inputManager.update(delta);
        if (Gdx.input.isTouched()) {
            Vector2 touchPos = new Vector2(Gdx.input.getX(), Gdx.input.getY());
            // Vector2 touchPos = new Vector2(500, 500);
            float angle = getAngleFromTouch(touchPos);
            System.out.println("Touch Position: " + touchPos);
            System.out.println("Calculated Angle: " + angle); // Print the calculated angle for debugging
            spawnArrow(touchPos, 200, 10, 10, angle);
        }
        update(delta);
        draw();
    }

    private void update(float delta) {
        player.update(delta);
        characters.forEach(character -> character.update(delta));
        characters.forEach(character -> {
            if(character.overlaps(player.body)) {
                CollisionUtils.separate(character.body, player.body, character.position, player.position);
            }
        });

        for (int i = 0; i < arrows.size; i++) {
            Arrow arrow = arrows.get(i);
            arrow.update(delta);
            if(!arrow.isActive()) {
                arrow.dispose();
                arrows.removeIndex(i);
                continue;
            }

            for(BaseCharacter enemy : characters) {
                if(arrow.overlaps(enemy.body)) {
                    CollisionUtils.separate(arrow.body, enemy.body, arrow.position, enemy.position);
                    arrow.action();
                    arrow.dispose();
                    arrows.removeIndex(i);
                    break;
                }
            }
        }
    }

    private void draw() {
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        game.batch.begin();
        player.render(game.batch);
        characters.forEach(character -> character.render(game.batch));
        arrows.forEach(arrow -> arrow.render(game.batch));
        game.batch.end();
    }

    @Override
    public void resize(int width, int height) {
        game.viewport.update(width, height, true);
        
    }

    @Override
    public void pause() {
        
    }

    @Override
    public void resume() {
        
    }

    @Override
    public void hide() {
        
    }

    @Override
    public void dispose() {
        
    }

}
