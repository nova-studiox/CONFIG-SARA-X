package com.configsara.x;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {

    private final int BG = Color.rgb(7, 14, 31);
    private final int CARD = Color.rgb(17, 29, 53);
    private final int CYAN = Color.rgb(0, 210, 235);
    private final int WHITE = Color.WHITE;
    private final int MUTED = Color.rgb(155, 174, 200);

    private SharedPreferences prefs;
    private String language = "fa";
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

    private GradientDrawable gradient(int radius) {
        GradientDrawable d = new GradientDrawable(
            GradientDrawable.Orientation.TL_BR,
            new int[]{
                Color.rgb(0, 105, 145),
                Color.rgb(0, 190, 205),
                Color.rgb(15, 75, 125)
            }
        );
        d.setCornerRadius(dp(radius));
        return d;
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER_VERTICAL);
        if (bold) t.setTypeface(null, Typeface.BOLD);
        return t;
    }

    private TextView action(String value, int size, int color, int background) {
        TextView t = text(value, size, color, true);
        t.setGravity(Gravity.CENTER);
        t.setPadding(dp(14), dp(12), dp(14), dp(12));
        t.setBackground(shape(background, 16));
        t.setClickable(true);
        t.setFocusable(true);
        return t;
    }

    private LinearLayout column() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        return l;
    }

    private LinearLayout row() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.HORIZONTAL);
        l.setGravity(Gravity.CENTER_VERTICAL);
        return l;
    }

    private void setupWindow() {
        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);
        getWindow().getDecorView().setSystemUiVisibility(0);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        prefs = getSharedPreferences("config_sara_settings", MODE_PRIVATE);
        language = prefs.getString("language", "");

        setupWindow();

        if (language.isEmpty()) {
            showLanguageScreen();
        } else {
            showDashboard();
        }
    }

    private void selectLanguage(String lang) {
        language = lang;
        prefs.edit().putString("language", lang).apply();
        showDashboard();
    }

    private boolean isFa() {
        return language.equals("fa");
    }

    private String tr(String fa, String en) {
        return isFa() ? fa : en;
    }

    private LinearLayout createRoot() {
        LinearLayout root = column();
        root.setBackgroundColor(BG);
        root.setPadding(dp(22), dp(20), dp(22), dp(22));
        root.setLayoutDirection(isFa() ?
            View.LAYOUT_DIRECTION_RTL : View.LAYOUT_DIRECTION_LTR);
        return root;
    }

    private void showLanguageScreen() {
        LinearLayout root = column();
        root.setGravity(Gravity.CENTER);
        root.setPadding(dp(25), dp(25), dp(25), dp(25));
        root.setBackgroundColor(BG);

        TextView logo = text("C", 62, CYAN, true);
        logo.setGravity(Gravity.CENTER);
        logo.setBackground(shape(Color.rgb(15, 42, 70), 30));

        LinearLayout.LayoutParams lp =
            new LinearLayout.LayoutParams(dp(125), dp(125));
        lp.gravity = Gravity.CENTER;
        root.addView(logo, lp);

        TextView title = text("CONFIG SARA X", 25, WHITE, true);
        title.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams tp =
            new LinearLayout.LayoutParams(-1, dp(60));
        tp.topMargin = dp(22);
        root.addView(title, tp);

        TextView subtitle = text(
            "SECURE CONNECTION • YOUR CONFIG MANAGER",
            10, CYAN, true
        );
        subtitle.setGravity(Gravity.CENTER);
        root.addView(subtitle);

        TextView question = text("زبان خود را انتخاب کنید",
            22, WHITE, true);
        question.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams qp =
            new LinearLayout.LayoutParams(-1, dp(75));
        qp.topMargin = dp(55);
        root.addView(question, qp);

        TextView english = action(
            "🇬🇧     English", 17, WHITE, CARD
        );
        LinearLayout.LayoutParams ep =
            new LinearLayout.LayoutParams(-1, dp(62));
        ep.topMargin = dp(14);
        root.addView(english, ep);
        english.setOnClickListener(v -> selectLanguage("en"));

        TextView persian = action(
            "🇮🇷     فارسی", 17, WHITE, Color.rgb(0, 115, 145)
        );
        LinearLayout.LayoutParams pp =
            new LinearLayout.LayoutParams(-1, dp(62));
        pp.topMargin = dp(14);
        root.addView(persian, pp);
        persian.setOnClickListener(v -> selectLanguage("fa"));

        TextView footer = text("VERSION 1.0.0", 11, MUTED, false);
        footer.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams fp =
            new LinearLayout.LayoutParams(-1, dp(65));
        fp.topMargin = dp(35);
        root.addView(footer, fp);

        setContentView(root);
    }

    private void showDashboard() {
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(BG);

        LinearLayout root = createRoot();

        LinearLayout header = row();

        LinearLayout brand = column();
        TextView title = text("CONFIG SARA X", 22, WHITE, true);
        brand.addView(title);

        TextView subtitle = text(
            "SECURE CONNECTION", 9, CYAN, true
        );
        brand.addView(subtitle);

        header.addView(brand, new LinearLayout.LayoutParams(0, -2, 1));

        TextView languageButton = action(
            isFa() ? "EN" : "فا", 14, CYAN, CARD
        );
        header.addView(languageButton,
            new LinearLayout.LayoutParams(dp(54), dp(44)));
        languageButton.setOnClickListener(v -> showLanguageOptions());

        root.addView(header);

        TextView welcome = text(
            tr("مدیریت هوشمند کانفیگ‌ها", "Smart Config Manager"),
            17, MUTED, false
        );
        LinearLayout.LayoutParams wp =
            new LinearLayout.LayoutParams(-1, dp(55));
        wp.topMargin = dp(12);
        root.addView(welcome, wp);

        LinearLayout hero = column();
        hero.setPadding(dp(20), dp(22), dp(20), dp(22));
        hero.setBackground(gradient(25));

        TextView small = text(
            tr("وضعیت اتصال", "CONNECTION STATUS"),
            13, Color.WHITE, true
        );
        hero.addView(small);

        TextView status = text(
            tr("●  قطع", "●  DISCONNECTED"),
            25, WHITE, true
        );
        LinearLayout.LayoutParams sp =
            new LinearLayout.LayoutParams(-1, dp(58));
        hero.addView(status, sp);

        TextView info = text(
            tr("برای شروع، یک کانفیگ اضافه کنید",
               "Add a configuration to get started"),
            12, Color.WHITE, false
        );
        hero.addView(info);

        LinearLayout.LayoutParams hp =
            new LinearLayout.LayoutParams(-1, dp(175));
        hp.topMargin = dp(12);
        root.addView(hero, hp);

        TextView section = text(
            tr("کانفیگ‌های من", "MY CONFIGURATIONS"),
            17, WHITE, true
        );
        LinearLayout.LayoutParams secp =
            new LinearLayout.LayoutParams(-1, dp(58));
        secp.topMargin = dp(18);
        root.addView(section, secp);

        LinearLayout configCard = column();
        configCard.setPadding(dp(17), dp(17), dp(17), dp(17));
        configCard.setBackground(shape(CARD, 20));

        TextView configTitle = text(
            tr("کانفیگ انتخاب‌شده", "SELECTED CONFIGURATION"),
            12, CYAN, true
        );
        configCard.addView(configTitle);

        configText = text(
            tr("هنوز کانفیگی اضافه نشده است",
               "No configuration added yet"),
            14, WHITE, false
        );
        LinearLayout.LayoutParams ctp =
            new LinearLayout.LayoutParams(-1, dp(60));
        configCard.addView(configText, ctp);

        root.addView(configCard,
            new LinearLayout.LayoutParams(-1, -2));

        TextView addButton = action(
            tr("＋  افزودن کانفیگ", "＋  Add Configuration"),
            16, WHITE, Color.rgb(0, 125, 155)
        );
        LinearLayout.LayoutParams ap =
            new LinearLayout.LayoutParams(-1, dp(58));
        ap.topMargin = dp(15);
        root.addView(addButton, ap);
        addButton.setOnClickListener(v -> openConfigPicker());

        TextView connectButton = action(
            tr("اتصال", "CONNECT"), 17, WHITE,
            Color.rgb(0, 165, 190)
        );
        LinearLayout.LayoutParams cp =
            new LinearLayout.LayoutParams(-1, dp(58));
        cp.topMargin = dp(12);
        root.addView(connectButton, cp);
        connectButton.setOnClickListener(v ->
            Toast.makeText(this,
                tr("هسته اتصال VPN هنوز آماده نیست.",
                   "VPN connection core is not ready yet."),
                Toast.LENGTH_LONG).show()
        );

        TextView settings = action(
            tr("⚙  تنظیمات و تغییر زبان",
               "⚙  Settings & Language"),
            14, MUTED, CARD
        );
        LinearLayout.LayoutParams setp =
            new LinearLayout.LayoutParams(-1, dp(52));
        setp.topMargin = dp(22);
        root.addView(settings, setp);
        settings.setOnClickListener(v -> showLanguageOptions());

        TextView footer = text(
            "CONFIG SARA X  •  VERSION 1.0.0",
            10, MUTED, false
        );
        footer.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams fp =
            new LinearLayout.LayoutParams(-1, dp(65));
        root.addView(footer, fp);

        scroll.addView(root);
        setContentView(scroll);
    }

    private void showLanguageOptions() {
        final String[] options = {"فارسی", "English"};
        new android.app.AlertDialog.Builder(this)
            .setTitle(tr("انتخاب زبان", "Choose language"))
            .setItems(options, (dialog, which) -> {
                selectLanguage(which == 0 ? "fa" : "en");
            })
            .setNegativeButton(tr("لغو", "Cancel"), null)
            .show();
    }

    private void openConfigPicker() {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.setType("*/*");
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        startActivityForResult(intent, PICK_CONFIG);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode,
                                    Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_CONFIG && resultCode == RESULT_OK
                && data != null) {
            Uri uri = data.getData();
            if (uri != null) {
                try {
                    getContentResolver().takePersistableUriPermission(
                        uri, Intent.FLAG_GRANT_READ_URI_PERMISSION
                    );
                } catch (Exception ignored) {}

                String name = uri.getLastPathSegment();
                if (name == null) name = "Configuration";

                if (configText != null) {
                    configText.setText(
                        tr("فایل انتخاب شد: ", "Selected: ") + name
                    );
                }
            }
        }
    }
}
