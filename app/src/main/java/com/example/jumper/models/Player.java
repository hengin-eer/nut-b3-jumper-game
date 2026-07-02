package com.example.jumper.models;

public class Player extends GameCharacter {
    private int xSpeed = 0;
    private float ySpeed = 0;
    private int yMax = 0;
    private boolean jumpFlag = false;
    private boolean deadFlag = false;
    private boolean clearFlag = false;
    private int point = 0;

    public Player(int x, int y) {
        super(x, y);
        this.x = x;
        this.y = y;
        this.xSize = 96;
        this.ySize = 96;
        this.xSpeed = 3;
        this.ySpeed = 0;
        this.yMax = 0;
        this.jumpFlag = false;
        this.point = 0;
    }

    public void jump() {
        ySpeed = 10.4f;
        jumpFlag = true;
    }

    public void highJump() {
        ySpeed = 14.0f;
        jumpFlag = true;
    }

    public int getPoint() {
        return point;
    }

    public void addPoint(int p) {
        point += p;
    }

    public void move() {
        if (jumpFlag == false) {
            jump();
        }

        x = x + xSpeed;
        y = (int) (y + ySpeed);

        ySpeed = ySpeed - 0.1f;

        if (x > 700) {
            x = 0 - xSize;
        } else if (x + xSize < 0) {
            x = 700;
        }

        // 最高到達点を更新
        if (y > yMax) {
            yMax = y;
        }

        if (y <= 0) {
            y = 0;
            ySpeed = 0;
            jumpFlag = false;
        }
    }

    public boolean isDead() {
        return deadFlag;
    }

    public void dead() {
        deadFlag = true;
    }

    public boolean isClear() {
        return clearFlag;
    }

    public void clear() {
        clearFlag = true;
    }

    // setter
    // ------

    public void setxSpeed(int xSpeed) {
        this.xSpeed = xSpeed;
    }

    // getter
    // ------

    public float getySpeed() {
        return ySpeed;
    }

    public int getyMax() {
        return yMax;
    }
}
