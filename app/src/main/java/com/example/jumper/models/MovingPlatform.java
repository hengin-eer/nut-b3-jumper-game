package com.example.jumper.models;

public class MovingPlatform extends GameCharacter {
    // playerとの接続
    private Player player;
    private int xSpeed = 2;

    public MovingPlatform(int y) {
        super((int) (Math.random() * 500), y + (int) (Math.random() * 100 - 50));
        this.xSize = 192;
        this.ySize = 42;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }


    public void move() {
        x = x + xSpeed;

        // TODO: なぜか止まってしまうやつらがいるので対処しよう
        if (x <= 50) {
            setxSpeed(2);
        } else if (x > 550 - xSize) {
            setxSpeed(-2);
        }

        if (overlap(player) && player.getySpeed() <= 0) {
            player.jump();
        }
    }

    // setter
    // ------

    public void setxSpeed(int xSpeed) {
        this.xSpeed = xSpeed;
    }
}
