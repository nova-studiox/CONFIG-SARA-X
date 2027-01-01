package com.configsara.x;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {

    private TextView configText;
    private static final int PICK_CONFIG = 100;

    private int dp(float v) {
        return (int)(v * getResources().getDisplayMetrics().density);
    }

    private GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(radius));
        return d;
    }

    private TextView text(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER);
        return t;
    }

    private Button button(String value) {
        Button b = new Button(this);
        b.setText(value);
        b.setTextColor(Color.WHITE);
        b.setTextSize(15);
        b.setAllCaps(false);
        b.setBackground(shape(Color.rgb(0, 174, 220), 16));
        return b;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(Color.rgb(7, 15, 35));
        getWindow().setNavigationBarColor(Color.rgb(7, 15, 35));

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(22), dp(25), dp(22), dp(20));
        root.setBackgroundColor(Color.rgb(7, 15, 35));

        TextView title = text("CONFIG SARA X", 27, Color.WHITE);
        title.setTypeface(null, Typeface.BOLD);
        root.addView(title, new LinearLayout.LayoutParams(-1, dp(65)));

        TextView subtitle = text("SECURE CONNECTION • YOUR CONFIG MANAGER", 10,
                Color.rgb(0, 210, 245));
        root.addView(subtitle);

        TextView logo = text("C", 76, Color.rgb(0, 220, 255));
        logo.setTypeface(null, Typeface.BOLD);
        logo.setBackground(shape(Color.rgb(13, 35, 70), 35));

        LinearLayout.LayoutParams logoParams =
                new LinearLayout.LayoutParams(dp(145), dp(145));
        logoParams.gravity = Gravity.CENTER;
        logoParams.setMargins(0, dp(28), 0, dp(25));
        root.addView(logo, logoParams);

        LinearLayout status = new LinearLayout(this);
        status.setOrientation(LinearLayout.VERTICAL);
        status.setGravity(Gravity.CENTER);
        status.setPadding(dp(15), dp(18), dp(15), dp(18));
        status.setBackground(shape(Color.rgb(17, 32, 58), 20));

        status.addView(text("وضعیت اتصال", 16, Color.LTGRAY));
        status.addView(text("● قطع", 23, Color.rgb(255, 105, 105)));

        root.addView(status, new LinearLayout.LayoutParams(-1, dp(110)));

        configText = text("هنوز کانفیگی انتخاب نشده است", 14,
                Color.rgb(190, 205, 225));
        configText.setPadding(dp(8), dp(18), dp(8), dp(18));
        root.addView(configText);

        Button importButton = button("＋  افزودن کانفیگ");
        root.addView(importButton, new LinearLayout.LayoutParams(-1, dp(55)));

        importButton.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
            intent.setType("*/*");
            intent.addCategory(Intent.CATEGORY_OPENABLE);
            startActivityForResult(intent, PICK_CONFIG);
        });

        Button connectButton = button("اتصال");
        LinearLayout.LayoutParams cp =
                new LinearLayout.LayoutParams(-1, dp(55));
        cp.setMargins(0, dp(12), 0, 0);
        root.addView(connectButton, cp);

        connectButton.setOnClickListener(v ->
                Toast.makeText(this,
                "هسته اتصال VPN هنوز در حال توسعه است.",
                Toast.LENGTH_LONG).show());

        TextView footer = text("CONFIG SARA X  •  VERSION 1.0.0",
                11, Color.GRAY);
        LinearLayout.LayoutParams fp =
                new LinearLayout.LayoutParams(-1, dp(55));
        fp.setMargins(0, dp(15), 0, 0);
        root.addView(footer, fp);

        setContentView(root);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode,
                                    Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_CONFIG && resultCode == RESULT_OK
                && data != null) {
            Uri uri = data.getData();
            if (uri != null) {
                configText.setText("فایل انتخاب شد:\n" + uri.getLastPathSegment());
            }
        }
    }
}
