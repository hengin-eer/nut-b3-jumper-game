package com.example.jumper.models;

public class GameCharacter {
    protected int x = 0;
    protected int y = 0;
    protected int xSize = 0;
    protected int ySize = 0;

    public GameCharacter(int x, int y) {
        this.x = x;
        this.y = y;
        this.xSize = 96;
        this.ySize = 96;
    }

    // getter
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getxSize() {
        return xSize;
    }

    public int getySize() {
        return ySize;
    }

    public void move() {}

    // キャラクターの衝突判定について
    public int getRight() {
        return x + xSize - 1;
    }

    public int getLeft() {
        return x;
    }

    public int getTop() {
        return y + ySize - 1;
    }

    public int getBottom() {
        return y;
    }

    public boolean overlapX(GameCharacter target) {
        if (getRight() < target.getLeft()) {
            return false;
        }

        if (target.getRight() < getLeft()) {
            return false;
        }

        return true;
    }

    public boolean overlapY(GameCharacter target) {
        if (getTop() < target.getBottom()) {
            return false;
        }

        if (target.getTop() < getBottom()) {
            return false;
        }

        return true;
    }

    // 上下左右合わせた衝突判定
    public boolean overlap(GameCharacter target) {
        return overlapX(target) && overlapY(target);
    }
}
