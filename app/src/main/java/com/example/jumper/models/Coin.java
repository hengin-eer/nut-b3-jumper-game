package com.example.jumper.models;

public class Coin extends GameCharacter {
    private int count = 0;
    private int state = 0;
    private Player player;
    private boolean disappearFlag = false;

    public Coin(int inity) {
        super((int) (Math.random() * 601), inity + (int) (Math.random() * 601 - 300));
        this.xSize = 75;
        this.ySize = 75;
        this.count = 0;
        this.state = 1;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public int getState() {
        return state;
    }

    public void move() {
        count++;

        // TODO: 1, 2, 3, 2, 1, ...の順になるようにする
        int phase = (count / 10) % 4;

        if (!disappearFlag) {
            switch (phase) {
                case 0:
                    state = 1;
                    break;
                case 1:
                    state = 2;
                    break;
                case 2:
                    state = 3;
                    break;
                case 3:
                    state = 2;
                    break;
            }
        }

        if (overlap(player) && !disappearFlag) {
            player.addPoint(10);
            state = 0;
            disappearFlag = true;
        }
    }
}
