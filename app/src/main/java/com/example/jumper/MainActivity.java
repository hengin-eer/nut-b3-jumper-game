package com.example.jumper;

import android.content.pm.ActivityInfo;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.jumper.helpers.BaseActivity;
import com.example.jumper.models.World;
import com.example.jumper.views.MainView;

public class MainActivity extends BaseActivity {

    // model
    // -----
    World world;

    // view
    // ----
    MainView view;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // 加速度センサー
        gravityEnabled = true;
        super.onCreate(savedInstanceState);
//        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });

        // 画像を立て向きに固定する
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_SENSOR_PORTRAIT);

        world = new World();


        view = new MainView(this);
    }

    @Override
    protected void update() {
        // input to model
        int accelx = (int) accelerationController.x;
        world.setPlayerXspeed(-accelx);

        // update model
        world.move();

        // show model
        view.draw(world);
    }
}