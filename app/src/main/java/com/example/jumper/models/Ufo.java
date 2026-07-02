package com.example.jumper.models;

public class Ufo extends GameCharacter {
    // 死亡させるために衝突判定用の接続
    private Player player;
    private int xSpeed = 2;

    public Ufo(int y) {
        super((int) (Math.random() * 600), y + (int) (Math.random() * 400 - 200));
        this.xSize = 96;
        this.ySize = 66;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public void move() {
        x = x + xSpeed;

        if (x <= 0) {
            setxSpeed(2);
        } else if (x > 700 - xSize) {
            setxSpeed(-2);
        }

        // 衝突判定が正になったら死にます★
        if (overlap(player)) {
            player.dead();
        }
    }

    // setter
    // ------

    public void setxSpeed(int xSpeed) {
        this.xSpeed = xSpeed;
    }

    // getter
    // ------

    public int getxSpeed() {
        return xSpeed;
    }
}
