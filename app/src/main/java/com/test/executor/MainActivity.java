package com.test.executor;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setBackgroundColor(Color.rgb(18, 18, 24));

        TextView title = new TextView(this);
        title.setText("Executor");
        title.setTextSize(36);
        title.setTextColor(Color.WHITE);
        title.setPadding(0, 0, 0, 48);

        Button install = new Button(this);
        install.setText("Install");
        install.setOnClickListener(v -> new AlertDialog.Builder(this)
                .setTitle("Root required")
                .setMessage("Installing requires root (superuser) access. You can set this up later.")
                .setPositiveButton("OK", null)
                .show());

        layout.addView(title);
        layout.addView(install, new LinearLayout.LayoutParams(400, LinearLayout.LayoutParams.WRAP_CONTENT));
        setContentView(layout);
    }
}
