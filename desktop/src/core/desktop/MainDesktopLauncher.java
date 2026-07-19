package desktop;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;

public class MainDesktopLauncher extends ApplicationAdapter {
    @Override
    public void create() {
        Gdx.app.log("Main", "Application started");
        // TODO: Initialize renderer and set up scene
    }

    @Override
    public void render() {
        // placeholder: clear screen to white
        com.badlogic.gdx.graphics.GL10 gl = Gdx.gl;
        gl.glClearColor(0f, 0f, 0f, 1f);
        gl.glClear(GL10.GL_COLOR_BUFFER_BIT);
    }
}
