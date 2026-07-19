package com.rafaelcore;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import core.model.Cube;
import core.model.Move;
import java.util.ArrayList;
import core.algo.Scrambler;

public class MainDesktopLauncher extends ApplicationAdapter {

    private Cube cube = new Cube();
    private ShapeRenderer shapeRenderer;
    
    @Override
    public void create() {
        Gdx.app.log("Main", "Application started");
        shapeRenderer = new ShapeRenderer();
        // generate simple scramble and apply some moves to show change
        ArrayList<Move> scramble = new ArrayList<>(new Scrambler().generate(5));
        for (Move m : scramble) {
            cube = cube.rotate(m);
        }
    }

    @Override
    public void render() {
        Gdx.gl.glClearColor(0f, 0f, 0f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        // draw cube faces in a simple 2D layout
        int faceSize = 30;
        int margin = 10;
        for (int face=0;face<6;face++) {
            int xBase = margin + face %3 * (faceSize*3+margin);
            int yBase = Gdx.graphics.getHeight() - margin - ((face/3)+1)*(faceSize*3+margin); // inverted Y
            for (int i=0;i<9;i++) {
                int colorIndex = cube.getSticker(face,i);
                Color col = new Color();
                switch(colorIndex){
                    case 0: col.set(1,0,0,1);break; // up - red
                    case 1: col.set(1,1,1,1);break; // down white
                    case 2: col.set(0,0,1,1);break; // left - blue
                    case 3: col.set(0,1,0,1);break; // right green
                    case 4: col.set(1,0.5f,0,1);break; // front orange
                    default: col.set(0,0,0,1);
                }
                int x = xBase + (i%3)*faceSize;
                int y = yBase + (2-(i/3))*faceSize;
                shapeRenderer.setColor(col);
                shapeRenderer.rect(x, y, faceSize-1, faceSize-1);
            }
        }
        shapeRenderer.end();
    }
}
