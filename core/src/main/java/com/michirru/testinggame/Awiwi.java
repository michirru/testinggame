package com.michirru.testinggame;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Logger;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class Awiwi extends  Game {
    private static final Logger log = new Logger(Awiwi.class.getName(), Logger.DEBUG);

    public SpriteBatch batch;
	  public BitmapFont font;
	  public FitViewport viewport;
    public AssetManager assetManager;

    @Override
    public void create() {
		batch = new SpriteBatch();
		font = new BitmapFont();
		viewport = new FitViewport(1280, 768);
    assetManager = new AssetManager();
    setScreen(new GameScreen(this));
    }

    @Override
    public void render() {
        super.render();
    }

    @Override
    public void dispose() {
		batch.dispose();
		font.dispose(); 
    }
}

