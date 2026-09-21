package com.anthosmasher.arcadedojo;

public class Game {

    private String name;
    private String rom;
    private String emulator;

    public Game(String name, String rom, String emulator) {
        this.name = name;
        this.rom = rom;
        this.emulator = emulator;
    }

    public String getName() {
        return name;
    }

    public String getRom() {
        return rom;
    }

    public String getEmulator() {
        return emulator;
    }

    @Override
    public String toString() {
        return name;
    }
}
