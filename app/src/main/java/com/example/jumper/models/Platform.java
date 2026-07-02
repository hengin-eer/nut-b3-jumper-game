package com.example.jumper.models;

public class Platform extends GameCharacter {

    // Playerとの接続に必要
    private Player player;

    public Platform(int y) {
        super((int) (Math.random() * 500), y + (int) (Math.random() * 100 - 50));
        this.xSize = 192;
        this.ySize = 42;
    }

    // method
    // ------

    public void setPlayer(Player player) {
        this.player = player;
    }

    public void move() {
        if (overlap(player) && player.getySpeed() <= 0) {
            player.jump();
        }
    }
}
