package com.example.jumper.models;

public class Spring extends GameCharacter {
    private Player player;

    public Spring(int inity) {
        super((int) (Math.random() * 601), inity + (int) (Math.random() * 401 - 200));
        this.xSize = 70;
        this.ySize = 120;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public void move() {
        if (overlap(player) && player.getySpeed() <= 0) {
            player.highJump();
        }
    }
}
