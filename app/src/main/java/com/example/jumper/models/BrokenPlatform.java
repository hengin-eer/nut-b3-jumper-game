package com.example.jumper.models;

public class BrokenPlatform extends GameCharacter {
    // Playerとの接続に必要
    private Player player;

    private int count = 0;
    private int state = 0;
    private boolean brokenFlag = false;

    public BrokenPlatform(int y) {
        super((int) (Math.random() * 500), y + (int) (Math.random() * 100 - 50));
        this.xSize = 192;
        this.ySize = 42;
        this.brokenFlag = false;
    }

    // method
    // ------

    public int getState() {
        return state;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public void move() {
        if (brokenFlag) {
            count += 1;
            if (count <= 10) {
                state = 0;
            } else if (count <= 20) {
                state = 1;
            } else if (count <= 30) {
                state = 2;
            } else if (count <= 40) {
                state = 3;
            } else {
                state = 4;
            }
        }

        // NOTE: 足場が表示されなくなったらジャンプできなくする
        if (overlap(player) && player.getySpeed() <= 0 && state != 4) {
            brokenFlag = true;
            player.jump();
        }
    }
}
