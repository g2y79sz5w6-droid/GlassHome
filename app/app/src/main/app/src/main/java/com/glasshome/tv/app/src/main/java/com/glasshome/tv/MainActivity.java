
package com.glasshome.tv;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends Activity {

    LinearLayout root;
    TextView clock, date;
    Handler handler = new Handler();

    Runnable updateClock = new Runnable() {
        @Override
        public void run() {
            clock.setText(new SimpleDateFormat(
                "HH:mm", Locale.getDefault()
            ).format(new Date()));

            date.setText(new SimpleDateFormat(
                "EEEE, d MMMM", Locale.getDefault()
            ).format(new Date()));

            handler.postDelayed(this, 1000);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_FULLSCREEN |
            View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
        );

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(40, 30, 40, 30);

        GradientDrawable background = new GradientDrawable(
            GradientDrawable.Orientation.TL_BR,
            new int[]{
                Color.rgb(35, 66, 76),
                Color.rgb(79, 112, 111),
                Color.rgb(25, 48, 62)
            }
        );

        root.setBackground(background);

        TextView greeting = new TextView(this);
        greeting.setText("Добро пожаловать");
        greeting.setTextColor(Color.WHITE);
        greeting.setTextSize(22);
        root.addView(greeting);

        clock = new TextView(this);
        clock.setTextColor(Color.WHITE);
        clock.setTextSize(76);
        clock.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        root.addView(clock);

        date = new TextView(this);
        date.setTextColor(Color.WHITE);
        date.setTextSize(19);
        root.addView(date);

        TextView weather = new TextView(this);
        weather.setText("Погода  •  GlassHome");
        weather.setTextColor(Color.LTGRAY);
        weather.setTextSize(16);
        weather.setPadding(0, 15, 0, 35);
        root.addView(weather);

        LinearLayout dock = new LinearLayout(this);
        dock.setGravity(Gravity.CENTER);
        dock.setOrientation(LinearLayout.HORIZONTAL);
        dock.setPadding(20, 18, 20, 18);

        GradientDrawable glass = new GradientDrawable();
        glass.setColor(Color.argb(105, 255, 255, 255));
        glass.setCornerRadius(35);
        glass.setStroke(2, Color.argb(100, 255, 255, 255));
        dock.setBackground(glass);

        String[] apps = {
            "YouTube", "Netflix", "Prime Video",
            "Disney+", "Apps", "Settings"
        };

        for (String app : apps) {
            TextView item = new TextView(this);
            item.setText(app);
            item.setTextColor(Color.WHITE);
            item.setTextSize(16);
            item.setGravity(Gravity.CENTER);
            item.setFocusable(true);
            item.setPadding(20, 25, 20, 25);

            item.setOnFocusChangeListener((v, focused) -> {
                v.setScaleX(focused ? 1.12f : 1f);
                v.setScaleY(focused ? 1.12f : 1f);
            });

            LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                    0, LinearLayout.LayoutParams.WRAP_CONTENT, 1
                );

            dock.addView(item, params);
        }

        root.addView(dock);
        setContentView(root);

        updateClock.run();
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacks(updateClock);
        super.onDestroy();
    }
}
