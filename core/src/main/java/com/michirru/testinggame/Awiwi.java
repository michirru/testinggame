package com.michirru.testinggame;

import java.util.Random;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Logger;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class Awiwi implements ApplicationListener {
    private static final Logger log = new Logger(Awiwi.class.getName(), Logger.DEBUG);

    private int screenWidth;
    private int screenHeight;
    private Texture backgroundTexture;
    private Texture grassTexture;
    private TextureRegion plainGrass;
    private TextureRegion tallGrass;
    private boolean[][] tallGrassMap;

    private Texture playerTexture;
    private Texture coinTexture;
    private BitmapFont font;
    private SpriteBatch spriteBatch;
    private FitViewport viewport;

    private Animation<TextureRegion> playerAnimation;
    private Animation<TextureRegion> coinAnimation;

    private Rectangle coinRectangle;
    private Vector2 coinPos;
    private float coinWidth;
    private float coinHeight;

    private Rectangle playerRectangle;
    private Vector2 playerPos;
    private float playerWidth;
    private float playerHeight;
    private boolean facingRight;
    private TextureRegion playerTextureRegion;

    private int coins;
    private float stateTime;

    @Override
    public void create() {
        log.info("Initializing...");

        //background texture
        // backgroundTexture = new Texture("background2.png");
        // backgroundTexture.setWrap(Texture.TextureWrap.Repeat, Texture.TextureWrap.Repeat);
        screenWidth = 1280;
        screenHeight = 768;
        grassTexture = new Texture("grassBackground.png");
        TextureRegion[][] tiles = TextureRegion.split(grassTexture, grassTexture.getWidth() / 2, grassTexture.getHeight());
        plainGrass = tiles[0][0];
        tallGrass = tiles[0][1];
        Random random = new Random();
        tallGrassMap = new boolean[screenWidth / tallGrass.getRegionWidth()][screenHeight / tallGrass.getRegionHeight()];

        for (int i = 0; i < tallGrassMap.length; i++) {
            for (int j = 0; j < tallGrassMap[0].length; j++) {
                tallGrassMap[i][j] = random.nextFloat() < 0.15f;
            }
        }


        playerTexture = new Texture("default_character.png");
        coinTexture = new Texture("coin.png");
        font = new BitmapFont(Gdx.files.internal("fonts/oswald-32.fnt"));
        font.getData().setScale(0.5f);

        spriteBatch = new SpriteBatch();
        viewport = new FitViewport(screenWidth, screenHeight);
        
        playerAnimation = new Animation<>(0.5f, createTextureRegions(playerTexture, 2));
        coinAnimation = new Animation<>(0.2f, createTextureRegions(coinTexture, 6));

        playerPos = new Vector2();
        setRandomCoinPosition(playerPos);
        playerWidth = 32f;
        playerHeight = 32f;
        playerRectangle = new Rectangle(playerPos.x, playerPos.y, playerWidth, playerHeight);
        playerTextureRegion = playerAnimation.getKeyFrame(0);

        coinPos = new Vector2();
        setRandomCoinPosition(coinPos);
        coinWidth = 16f;
        coinHeight = 16f;
        coinRectangle = new Rectangle(coinPos.x, coinPos.y, coinWidth, coinHeight);

        coins = 0;
        stateTime = 0f;

        log.info("Initialization complete...");
    }

    private TextureRegion[] createTextureRegions(Texture texture, int regionCount) {
        TextureRegion[][] tmp = TextureRegion.split(texture, texture.getWidth() / regionCount, texture.getHeight());
        TextureRegion[] regions = new TextureRegion[regionCount];
        System.arraycopy(tmp[0], 0, regions, 0, regionCount);

        return regions;
    }

    private void setRandomCoinPosition(Vector2 pos) {
        pos.set(
            MathUtils.random(30f, 1250f),
            MathUtils.random(30f, 690f)
        );
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }

    @Override
    public void render() {
        
        log.debug("drawing background");
        stateTime += Gdx.graphics.getDeltaTime();
        input();
        logic();
        draw();
    }

    private void input() {
        if(Gdx.input.isKeyPressed(Keys.UP)) {
            playerPos.add(0, 1);
        }
        
        if(Gdx.input.isKeyPressed(Keys.DOWN)) {
            playerPos.add(0, -1);
        }
        
        if(Gdx.input.isKeyPressed(Keys.LEFT)) {
            playerPos.add(-1, 0);
            facingRight = false;
        }
        
        if(Gdx.input.isKeyPressed(Keys.RIGHT)) {
            playerPos.add(+1, 0);
            facingRight = true;
        }
    }

    private void logic() {
        if(playerPos.x < 0) playerPos.x = 0;
        if(playerPos.y < 0) playerPos.y = 0;
        if(playerPos.x > 1280 - playerWidth) playerPos.x = 1280 - playerWidth;
        if(playerPos.y > 720 - playerHeight) playerPos.y = 720 - playerHeight;
        playerRectangle.setPosition(playerPos);
        playerTextureRegion = playerAnimation.getKeyFrame(stateTime, true);
        if(facingRight && playerTextureRegion.isFlipX()) {
            playerTextureRegion.flip(true, false);
        }
        if(!facingRight && !playerTextureRegion.isFlipX()) {
            playerTextureRegion.flip(true, false);
        }
        
        if(playerRectangle.overlaps(coinRectangle)) {
            coins++;
            log.info("coin + 1");
            setRandomCoinPosition(coinPos);
            coinRectangle.setPosition(coinPos);
        }
    }

    private void draw() {
        ScreenUtils.clear(Color.BLACK);
        viewport.apply();
        spriteBatch.setProjectionMatrix(viewport.getCamera().combined);
        spriteBatch.begin();

        //===background
        {
        // spriteBatch.draw(backgroundTexture, 0, 0, 1280, 720);
        // float u = Gdx.graphics.getWidth() / 64f;
        // float v = Gdx.graphics.getHeight() / 64f;
        // spriteBatch.draw(backgroundTexture, 
        //     0, 0, 
        //     Gdx.graphics.getWidth(), Gdx.graphics.getHeight(), 
        //     0, 0, u, v);

        int tileSize = 64;
        for (int x = 0; x < screenWidth; x += tileSize) {
            for (int y = 0; y < screenHeight; y += tileSize) {
                spriteBatch.draw(plainGrass, x, y);
                if (tallGrassMap[x / tileSize][y / tileSize]) {
                    spriteBatch.draw(tallGrass, x, y);
                }
            }
        }
        log.debug("drawing background");

        }
        
        font.draw(spriteBatch, "Coins: " + coins, 20, 20);
        spriteBatch.draw(playerTextureRegion, playerPos.x, playerPos.y, playerWidth, playerHeight);
        spriteBatch.draw(coinAnimation.getKeyFrame(stateTime, true), coinPos.x, coinPos.y, coinWidth, coinHeight);

        spriteBatch.end();
    }

    @Override
    public void pause() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'pause'");
    }

    @Override
    public void resume() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'resume'");
    }

    @Override
    public void dispose() {
        playerTexture.dispose();
        coinTexture.dispose();
        backgroundTexture.dispose();
        grassTexture.dispose();
        font.dispose();
        spriteBatch.dispose();
    }


    
    /*
    private Texture backgroundTexture;
    private Texture characterTexture;

    private SpriteBatch spriteBatch;
    private FitViewport viewport;

    private float charPosX;
    private float charPosY;
    private float charSize;

    private Sprite charSprite;

    private float stateTime;

    private Player player;

    @Override
    public void create() {
        
        backgroundTexture = new Texture("background.png");
        characterTexture = new Texture("default_character.png");

        spriteBatch = new SpriteBatch();
        viewport = new FitViewport(16, 12);

        player = new Player("default_character.png", 2, 0, 0);

        // // pixel size 32x16
        // // 2 image only
        // TextureRegion[][] tmpFrames = TextureRegion.split(characterTexture, characterTexture.getWidth() / 2, characterTexture.getHeight());
        // TextureRegion[] idleFrames = new TextureRegion[2];
        // System.arraycopy(tmpFrames[0], 0, idleFrames, 0, 2);

        // idleAnimation = new Animation<>(1, idleFrames);

        // charPosX = 0.5f;
        // charPosY = 1.5f;
        // charSize = 0.5f;
        // characterBox = new Rectangle(charPosX, charPosY, charSize, charSize);

        // stateTime = 0f;

        // charSprite = new Sprite(idleAnimation.getKeyFrame(0));
        // charSprite.setSize(1f, 1f);
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }

    @Override
    public void render() {
        input();
        logic();
        draw();
    }

    private void input() {
        float speed = 0.5f;
        float delta = Gdx.graphics.getDeltaTime();
        stateTime += delta;
        boolean right = true;

        if(Gdx.input.isKeyPressed(Keys.RIGHT)) {
            charPosX += 0.1f;
            // charSprite.translateX(speed * delta);
            player.update(charPosX, charPosY);
            log.debug("Going right");
        }
        if(Gdx.input.isKeyPressed(Keys.LEFT)) {
            charPosX -= 0.1f;
            player.update(charPosX, charPosY);
            player.getAnimation().getSprite().flip(right, false);
            log.debug("Going left");
            // charSprite.flip(true, false);
            // charSprite.translateX(-speed * delta);
        }
        if(Gdx.input.isTouched()) {

        }
    }

    private void logic() {
        // characterBox.setPosition(charPosX, charPosY);
        player.getAnimation().update(stateTime);
        player.getAnimation().getSprite().setRegion(player.getAnimation().getKeyFrame());
    }

    private void draw() {
        ScreenUtils.clear(Color.BLACK);
        viewport.apply();
        spriteBatch.setProjectionMatrix(viewport.getCamera().combined);
        // TextureRegion currentFrame = idleAnimation.getKeyFrame(stateTime, true);
        // Motion charMotion = player.getAnimation();
        
        // charSprite.setRegion(currentFrame);


        spriteBatch.begin();

        float worldWidth = viewport.getWorldWidth();
        float worldHeight = viewport.getWorldHeight();
        spriteBatch.draw(backgroundTexture, 0,0, worldWidth, worldHeight);

        // character animation
        //spriteBatch.draw(currentFrame, charPosX, charPosY, charSize, charSize);

        // charSprite.draw(spriteBatch);
        // spriteBatch.draw(
        //     charMotion.getKeyFrame(), 
        //     charMotion.getPosition().x, 
        //     charMotion.getPosition().y,
        //     1f,
        //     1f
        // );
        player.getAnimation().getSprite().draw(spriteBatch);

        spriteBatch.end();

    }

    @Override
    public void pause() {
        return;
    }

    @Override
    public void resume() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'resume'");
    }

    @Override
    public void dispose() {
        log.debug("Disposing resources");
        spriteBatch.dispose();
        characterTexture.dispose();
    }

    */
}
