package com.rafaelcore;

import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.rafaelcore.MainDesktopLauncher;

public class DesktopLauncher {
    public static void main(String[] args) {
        Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
        config.setTitle("Cubo Mágico Desktop");
        config.setWindowedMode(800, 600);
        new Lwjgl3Application(new MainDesktopLauncher(), config);
    }
}
