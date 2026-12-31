package com.javed.ai;

import android.os.Bundle;
import android.widget.TextView;
import android.view.Gravity;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        TextView textView = new TextView(this);
        textView.setText("Javed AI Taiyaar Hai!");
        textView.setTextSize(24);
        textView.setGravity(Gravity.CENTER);
        setContentView(textView);
    }
}
