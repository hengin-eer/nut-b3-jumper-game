package com.example.jumper.models;

public class Castle extends GameCharacter {
    private Player player;

    public Castle(int x, int y) {
        super(x, y);
        this.xSize = 192;
        this.ySize = 192;
    }

    // method
    // ------
    public void move() {
        // 衝突判定が正になったらゲームクリア
        if (overlap(player)) {
            player.clear();
        }
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

}
