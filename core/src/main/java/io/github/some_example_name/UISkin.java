package io.github.some_example_name;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton.TextButtonStyle;

public class UISkin extends Skin {

    public UISkin() {
        super();

        // Create a default font
        BitmapFont font = new BitmapFont();
        this.add("default", font);

        // Create a texture for buttons
        Pixmap pixmap = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        pixmap.setColor(Color.WHITE);
        pixmap.fill();
        this.add("background", new Texture(pixmap));

        // Create a button style
        TextButtonStyle textButtonStyle = new TextButtonStyle();
        textButtonStyle.up = this.newDrawable("background", Color.GRAY);
        textButtonStyle.down = this.newDrawable("background", Color.DARK_GRAY);
        textButtonStyle.checked = this.newDrawable("background", Color.DARK_GRAY);
        textButtonStyle.over = this.newDrawable("background", Color.LIGHT_GRAY);
        textButtonStyle.font = this.getFont("default");
        this.add("default", textButtonStyle);
    }
}
