package io.github.some_example_name;

import com.badlogic.gdx.Screen;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.Timer;

public class LoadingScreen implements Screen {

    private final Main game;
    private boolean timerFinished = false;
    private static final float MIN_LOADING_TIME = 1.0f; // 2 seconds delay

    public LoadingScreen(Main game) {
        this.game = game;
        // Queue assets for loading
        GameAssets.getInstance().load();

        // Start a timer for the minimum loading time
        Timer.schedule(new Timer.Task(){
            @Override
            public void run() {
                timerFinished = true;
            }
        }, MIN_LOADING_TIME);
    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);

        // The update() method returns true when all assets are loaded.
        boolean assetsLoaded = GameAssets.getInstance().manager.update();

        // Switch to the main menu screen only when both assets are loaded and the timer is finished.
        if (assetsLoaded && timerFinished) {
            game.setScreen(new MainMenuScreen(game));
            dispose();
            return; // Exit render method to avoid drawing loading text for one frame
        }

        // Display loading progress
        float progress = GameAssets.getInstance().manager.getProgress();
        game.batch.begin();
        game.font.draw(game.batch, "Loading... " + (int)(progress * 100) + "%", 280, 240);
        game.batch.end();
    }

    @Override
    public void resize(int width, int height) {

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

