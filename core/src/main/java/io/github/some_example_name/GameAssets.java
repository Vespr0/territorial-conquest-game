package io.github.some_example_name;

import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.audio.Sound;

// A singleton class to manage all your game assets.
public class GameAssets {

    private static final GameAssets instance = new GameAssets();
    public final AssetManager manager = new AssetManager();

    // Define paths to your assets as constants for easy access and to avoid typos.
    public static final String CITY_TEXTURE = "city.png";
    public static final String BOAT_TEXTURE = "boat.png";
    public static final String EXPLOSION_SOUND = "explosion.wav";


    // Private constructor to prevent instantiation.
    private GameAssets() {}

    public static GameAssets getInstance() {
        return instance;
    }

    // Queues all assets for loading.
    public void load() {
        manager.load(CITY_TEXTURE, Texture.class);
        manager.load(BOAT_TEXTURE, Texture.class);
        manager.load(EXPLOSION_SOUND, Sound.class);
    }

    // Disposes of all assets.
    public void dispose() {
        manager.dispose();
    }
}
