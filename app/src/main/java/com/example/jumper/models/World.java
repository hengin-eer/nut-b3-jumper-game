package com.example.jumper.models;

import java.util.LinkedList;
import java.util.List;

public class World {
    public static final int PLATFORM_COUNTS = 5;
    public static final int MOVING_PLATFORM_COUNTS = 5;
    public static final int BROKEN_PLATFORM_COUNTS = 5;
    public static final int UFO_COUNTS = 6;
    public static final int COIN_COUNTS = 7;
    public static final int SPRING_COUNTS = 3;

    private Player player;
    // private Platform platform;
    private Castle castle;
    // private MovingPlatform movingPlatform;
    // private Ufo ufo;
    // private BrokenPlatform brokenPlatform;
    private List<Platform> platformList;
    private List<MovingPlatform> movingPlatformList;
    private List<BrokenPlatform> brokenPlatformList;
    private List<Ufo> ufoList;
    private List<Coin> coinList;
    private List<Spring> springList;

    public World() {
        player = new Player(0, 60);
        // platform = new Platform(400, 320);
        castle = new Castle(500, 6500);
        // movingPlatform = new MovingPlatform(50, 700);
        // ufo = new Ufo(0, 1100);
        // brokenPlatform = new BrokenPlatform(50, 1000);

        // 複数のプラットフォーム
        platformList = new LinkedList<>();
        for (int i = 0; i < PLATFORM_COUNTS; i++) {
            Platform platform = new Platform(400 + i * 1200);
            platformList.add(platform);
        }

        movingPlatformList = new LinkedList<>();
        for (int i = 0; i < MOVING_PLATFORM_COUNTS; i++) {
            MovingPlatform movingPlatform = new MovingPlatform(800 + i * 1200);
            movingPlatformList.add(movingPlatform);
        }

        brokenPlatformList = new LinkedList<>();
        for (int i = 0; i < BROKEN_PLATFORM_COUNTS; i++) {
            BrokenPlatform brokenPlatform = new BrokenPlatform(1200 + i * 1200);
            brokenPlatformList.add(brokenPlatform);
        }

        ufoList = new LinkedList<>();
        for (int i = 0; i < UFO_COUNTS; i++) {
            Ufo ufo = new Ufo(1100 + i * 1000);
            ufoList.add(ufo);
        }

        coinList = new LinkedList<>();
        for (int i = 0; i < COIN_COUNTS; i++) {
            Coin coin = new Coin(450 + i * 800);
            coinList.add(coin);
        }

        springList = new LinkedList<>();
        for (int i = 0; i < SPRING_COUNTS; i++) {
            Spring spring = new Spring(1800 + i * 1800);
            springList.add(spring);
        }

        // オブジェクトの接続
        // NOTE: 主に接触判定のため
        // platform.setPlayer(player);
        // movingPlatform.setPlayer(player);
        // ufo.setPlayer(player);
        // brokenPlatform.setPlayer(player);
        castle.setPlayer(player);
        coinList.stream().forEach(coin -> coin.setPlayer(player));
        springList.stream().forEach(spring -> spring.setPlayer(player));
        platformList.stream().forEach(platform -> platform.setPlayer(player));
        movingPlatformList.stream().forEach(movingPlatform -> movingPlatform.setPlayer(player));
        brokenPlatformList.stream().forEach(brokenPlatform -> brokenPlatform.setPlayer(player));
        ufoList.stream().forEach(ufo -> ufo.setPlayer(player));
    }

    public void setPlayerXspeed(int xSpeed) {
        player.setxSpeed(xSpeed);
    }

    public void move() {
        player.move();
        // platform.move();
        // movingPlatform.move();
        // ufo.move();
        // brokenPlatform.move();
        castle.move();
        coinList.stream().forEach(coin -> coin.move());
        springList.stream().forEach(spring -> spring.move());
        platformList.stream().forEach(platform -> platform.move());
        movingPlatformList.stream().forEach(movingPlatform -> movingPlatform.move());
        brokenPlatformList.stream().forEach(brokenPlatform -> brokenPlatform.move());
        ufoList.stream().forEach(ufo -> ufo.move());
    }

    // getter
    // ------

    public Player getPlayer() {
        return player;
    }

    // public Platform getPlatform() {
    //     return platform;
    // }

    public List<Platform> getPlatformList() {
        return platformList;
    }

    public Castle getCastle() {
        return castle;
    }

    public List<Coin> getCoinList() {
        return coinList;
    }

    public List<Spring> getSpringList() {
        return springList;
    }

    // public MovingPlatform getMovingPlatform() {
    //     return movingPlatform;
    // }

    public List<MovingPlatform> getMovingPlatformList() {
        return movingPlatformList;
    }

    // public Ufo getUfo() {
    //     return ufo;
    // }

    public List<Ufo> getUfoList() {
        return ufoList;
    }

    // public BrokenPlatform getBrokenPlatform() {
    //     return brokenPlatform;
    // }

    public List<BrokenPlatform> getBrokenPlatformList() {
        return brokenPlatformList;
    }
}
