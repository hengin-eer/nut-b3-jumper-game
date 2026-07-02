package com.example.jumper.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.constraintlayout.widget.ConstraintLayout;

import com.example.jumper.MainActivity;
import com.example.jumper.R;
import com.example.jumper.helpers.BaseView;
import com.example.jumper.models.BrokenPlatform;
import com.example.jumper.models.Castle;
import com.example.jumper.models.Coin;
import com.example.jumper.models.GameCharacter;
import com.example.jumper.models.MovingPlatform;
import com.example.jumper.models.Platform;
import com.example.jumper.models.Player;
import com.example.jumper.models.Spring;
import com.example.jumper.models.Ufo;
import com.example.jumper.models.World;

import java.util.LinkedList;
import java.util.List;

public class MainView extends BaseView {

    ConstraintLayout constraintLayout;
    Context context;
    MainActivity mainActivity;

    // 画像
    // ---
    Bitmap playerRightImage;
    Bitmap playerLeftImage;
    // Movingの0用に残す
    Bitmap platformImage;
    Bitmap coinImage1;
    Bitmap coinImage2;
    Bitmap coinImage3;
    Bitmap springImage;
    Bitmap castleImage;
    Bitmap movingPlatformImage;
    Bitmap ufoRightImage;
    Bitmap ufoLeftImage;
    Bitmap brokenPlatformImage1;
    Bitmap brokenPlatformImage2;
    Bitmap brokenPlatformImage3;


    // ビュー
    // -----
    private ImageView playerImageView;
    // private ImageView platformImageView;
    private ImageView castleImageView;
    // private ImageView movingPlatformImageView;
    // private ImageView ufoImageView;
    // private ImageView brokenPlatformImageView;
    private TextView scoreTextView;
    private TextView gameEndTextView;

    private List<ImageView> platformImageViewList;
    private List<ImageView> coinImageViewList;
    private List<ImageView> springImageViewList;
    private List<ImageView> movingPlatformImageViewList;
    private List<ImageView> brokenPlatformImageViewList;
    private List<ImageView> ufoImageViewList;

    public MainView(Context context) {
        super(context);
        this.context = context;
        this.mainActivity=(MainActivity)context;
        this.constraintLayout = baseActivity.findViewById(R.id.main);

        // load images
        // -----------
        playerRightImage = loadImage(R.drawable.player_right);
        playerLeftImage = loadImage(R.drawable.player_left);
        platformImage = loadImage(R.drawable.platform);
        coinImage1 = loadImage(R.drawable.coin1);
        coinImage2 = loadImage(R.drawable.coin2);
        coinImage3 = loadImage(R.drawable.coin3);
        springImage = loadImage(R.drawable.spring);
        castleImage = loadImage(R.drawable.castle);
        movingPlatformImage = loadImage(R.drawable.platform);
        ufoRightImage = loadImage(R.drawable.ufo_right);
        ufoLeftImage = loadImage(R.drawable.ufo_left);
        // 崩れる足場たち
        brokenPlatformImage1 = loadImage(R.drawable.platform1);
        brokenPlatformImage2 = loadImage(R.drawable.platform2);
        brokenPlatformImage3 = loadImage(R.drawable.platform3);


        // generate view
        // -------------
        playerImageView= new ImageView(context);
        constraintLayout.addView(playerImageView);

        // platformImageView = new ImageView(context);
        // constraintLayout.addView(platformImageView);

        // リストでの実装に変更
        platformImageViewList = new LinkedList<>();
        for (int i = 0; i < World.PLATFORM_COUNTS; i++) {
            ImageView platformImageView = new ImageView(context);
            platformImageViewList.add(platformImageView);
            constraintLayout.addView(platformImageView);
        }

        // coin
        coinImageViewList = new LinkedList<>();
        for (int i = 0; i < World.COIN_COUNTS; i++) {
            ImageView coinImageView = new ImageView(context);
            coinImageViewList.add(coinImageView);
            constraintLayout.addView(coinImageView);
        }

        // spring
        springImageViewList = new LinkedList<>();
        for (int i = 0; i < World.SPRING_COUNTS; i++) {
            ImageView springImageView = new ImageView(context);
            springImageViewList.add(springImageView);
            constraintLayout.addView(springImageView);
        }

        // castle
        castleImageView = new ImageView(context);
        constraintLayout.addView(castleImageView);

        // moving platform
        // movingPlatformImageView = new ImageView(context);
        // constraintLayout.addView(movingPlatformImageView);

        // リストでの実装に変更
        movingPlatformImageViewList = new LinkedList<>();
        for (int i = 0; i < World.MOVING_PLATFORM_COUNTS; i++) {
            ImageView movingPlatformImageView = new ImageView(context);
            movingPlatformImageViewList.add(movingPlatformImageView);
            constraintLayout.addView(movingPlatformImageView);
        }


        // ufo(right&left)
        // ufoImageView = new ImageView(context);
        // constraintLayout.addView(ufoImageView);

        // リストでの実装に変更
        ufoImageViewList = new LinkedList<>();
        for (int i = 0; i < World.UFO_COUNTS; i++) {
            ImageView ufoImageView = new ImageView(context);
            ufoImageViewList.add(ufoImageView);
            constraintLayout.addView(ufoImageView);
        }

        // broken platform
        // brokenPlatformImageView = new ImageView(context);
        // constraintLayout.addView(brokenPlatformImageView);

        // リストでの実装に変更
        brokenPlatformImageViewList = new LinkedList<>();
        for (int i = 0; i < World.BROKEN_PLATFORM_COUNTS; i++) {
            ImageView brokenPlatformImageView = new ImageView(context);
            brokenPlatformImageViewList.add(brokenPlatformImageView);
            constraintLayout.addView(brokenPlatformImageView);
        }

        // score text
        scoreTextView = new TextView(context);
        constraintLayout.addView(scoreTextView);

        // gameend text
        gameEndTextView = new TextView(context);
        constraintLayout.addView(gameEndTextView);
        gameEndTextView.setVisibility(GONE);
    }

    public void draw(World world) {
        // 縦スクロール
        Player player = world.getPlayer();
        int yMax = player.getyMax();
        if (yMax < 750) {
            canvasBaseY = 0;
        } else {
            canvasBaseY = yMax - 750;
        }

        drawGameCharacter(player, playerRightImage, playerImageView);

        // Platform platform = world.getPlatform();
        // drawGameCharacter(platform, platformImage, platformImageView);

        // List化
        for (int i = 0; i < World.PLATFORM_COUNTS; i++) {
            Platform platform = world.getPlatformList().get(i);
            ImageView platformImageView = platformImageViewList.get(i);
            drawGameCharacter(platform, platformImage, platformImageView);
        }

        for (int i = 0; i < World.COIN_COUNTS; i++) {
            Coin coin = world.getCoinList().get(i);
            ImageView coinImageView = coinImageViewList.get(i);
            int coinState = coin.getState();
            switch (coinState) {
                case 0:
                    drawGameCharacter(coin, null, coinImageView);
                    break;
                case 1:
                    drawGameCharacter(coin, coinImage1, coinImageView);
                    break;
                case 2:
                    drawGameCharacter(coin, coinImage2, coinImageView);
                    break;
                case 3:
                    drawGameCharacter(coin, coinImage3, coinImageView);
                    break;
                default:
                    drawGameCharacter(coin, null, coinImageView);
                    break;
            }
        }

        for (int i = 0; i < World.SPRING_COUNTS; i++) {
            Spring spring = world.getSpringList().get(i);
            ImageView springImageView = springImageViewList.get(i);
            drawGameCharacter(spring, springImage, springImageView);
        }

        Castle castle = world.getCastle();
        drawGameCharacter(castle, castleImage, castleImageView);

        // MovingPlatform movingPlatform = world.getMovingPlatform();
        // drawGameCharacter(movingPlatform, movingPlatformImage, movingPlatformImageView);

        // List化
        for (int i = 0; i < World.MOVING_PLATFORM_COUNTS; i++) {
            MovingPlatform movingPlatform = world.getMovingPlatformList().get(i);
            ImageView movingPlatformImageView = movingPlatformImageViewList.get(i);
            // drawGameCharacter(movingPlatform, movingPlatformImage, movingPlatformImageView);
            drawGameCharacter(movingPlatform, movingPlatformImage, movingPlatformImageView);
        }

        // Ufo ufo = world.getUfo();
        // int ufoXSpeed = ufo.getxSpeed();
        // // TODO: 残像が出るのを治す
        // if (ufoXSpeed == 2) {
        //     drawGameCharacter(ufo, ufoRightImage, ufoImageView);
        // } else {
        //     drawGameCharacter(ufo, ufoLeftImage, ufoImageView);
        // }

        // List化
        for (int i = 0; i < World.UFO_COUNTS; i++) {
            Ufo ufo = world.getUfoList().get(i);
            ImageView ufoImageView = ufoImageViewList.get(i);
            int ufoXSpeed = ufo.getxSpeed();
            // TODO: 残像が出るのを治す
            if (ufoXSpeed == 2) {
                drawGameCharacter(ufo, ufoRightImage, ufoImageView);
            } else {
                drawGameCharacter(ufo, ufoLeftImage, ufoImageView);
            }
        }

        // BrokenPlatform brokenPlatform = world.getBrokenPlatform();
        // int brokenState = brokenPlatform.getState();
        // if (brokenState == 0) drawGameCharacter(brokenPlatform, platformImage, brokenPlatformImageView);
        // if (brokenState == 1) drawGameCharacter(brokenPlatform, brokenPlatformImage1, brokenPlatformImageView);
        // if (brokenState == 2) drawGameCharacter(brokenPlatform, brokenPlatformImage2, brokenPlatformImageView);
        // if (brokenState == 3) drawGameCharacter(brokenPlatform, brokenPlatformImage3, brokenPlatformImageView);
        // if (brokenState == 4) drawGameCharacter(brokenPlatform, null, brokenPlatformImageView);

        // List化
        for (int i = 0; i < World.BROKEN_PLATFORM_COUNTS; i++) {
            BrokenPlatform brokenPlatform = world.getBrokenPlatformList().get(i);
            ImageView brokenPlatformImageView = brokenPlatformImageViewList.get(i);
            int brokenState = brokenPlatform.getState();
            if (brokenState == 0) drawGameCharacter(brokenPlatform, platformImage, brokenPlatformImageView);
            if (brokenState == 1) drawGameCharacter(brokenPlatform, brokenPlatformImage1, brokenPlatformImageView);
            if (brokenState == 2) drawGameCharacter(brokenPlatform, brokenPlatformImage2, brokenPlatformImageView);
            if (brokenState == 3) drawGameCharacter(brokenPlatform, brokenPlatformImage3, brokenPlatformImageView);
            if (brokenState == 4) drawGameCharacter(brokenPlatform, null, brokenPlatformImageView);
        }

        // GameEndの表示
        scoreTextView.setText(String.valueOf(player.getPoint()));
        scoreTextView.setTextSize(32);
        scoreTextView.setTextColor(Color.BLUE);
        scoreTextView.setVisibility(View.VISIBLE);
        drawTextViewRight(canvasBaseX + canvasWidth - 20, canvasBaseY + canvasHeight - 70, scoreTextView);

        if (player.isDead()) {
            gameEndTextView.setText("Game Over !!");
            gameEndTextView.setTextSize(32);
            gameEndTextView.setTextColor(Color.RED);
            gameEndTextView.setVisibility(View.VISIBLE);
            drawTextViewCenter(350, player.getyMax(), gameEndTextView);
        }

        if (player.isClear()) {
            gameEndTextView.setText("Game Clear !!");
            gameEndTextView.setTextSize(32);
            gameEndTextView.setTextColor(Color.BLUE);
            gameEndTextView.setVisibility(View.VISIBLE);
            drawTextViewCenter(350, player.getyMax(), gameEndTextView);
        }
    }

    //======================
    // キャラクター表示用の関数
    //======================
    public void drawGameCharacter(GameCharacter gameCharacter, Bitmap image, ImageView imageView) {
        int x = gameCharacter.getX();
        int y = gameCharacter.getY();
        int xSize = gameCharacter.getxSize();
        int ySize = gameCharacter.getySize();
        drawImage(x, y, xSize, ySize, image, imageView);
    }
}
