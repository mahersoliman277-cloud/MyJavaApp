package com.my.javaapp;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    int count = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setBackgroundColor(Color.parseColor("#121212"));

        TextView title = new TextView(this);
        title.setText("أول تطبيق Java من Termux 🚀");
        title.setTextColor(Color.WHITE);
        title.setTextSize(22);
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        final TextView counterText = new TextView(this);
        counterText.setText("0");
        counterText.setTextColor(Color.parseColor("#00D8FF"));
        counterText.setTextSize(60);
        counterText.setGravity(Gravity.CENTER);
        counterText.setPadding(0, 40, 0, 40);
        layout.addView(counterText);

        Button btn = new Button(this);
        btn.setText("اضغط للعد +1");
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                count++;
                counterText.setText(String.valueOf(count));
            }
        });
        layout.addView(btn);

        setContentView(layout);
    }
}
