package com.skycore.ai;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        TextView screen = new TextView(this);
        screen.setText("SKYCORE AI\n\nAndroid App Started Successfully!");
        screen.setTextSize(22);
        screen.setTextColor(Color.WHITE);
        screen.setBackgroundColor(Color.rgb(5, 11, 22));
        screen.setGravity(Gravity.CENTER);

        setContentView(screen);
    }
}
