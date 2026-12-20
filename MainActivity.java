package com.example.brawldodgeai;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private LinearLayout root;
    private boolean proDodge = true;
    private boolean projectile = true;
    private boolean aimTrainer = true;
    private boolean soundAlerts = false;

    private int dp(float value) {
        return (int)(value * getResources().getDisplayMetrics().density + 0.5f);
    }

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        showHome();
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        t.setPadding(0, dp(7), 0, dp(7));
        return t;
    }

    private void setup(String subtitle) {
        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_FULLSCREEN | View.SYSTEM_UI_FLAG_LAYOUT_STABLE);
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(22), dp(24), dp(22), dp(20));
        root.setBackgroundColor(Color.rgb(10, 10, 10));
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.addView(root);
        setContentView(scroll);

        root.addView(text("BrawlDodgeAI", 27, Color.WHITE, true));
        root.addView(text(subtitle, 14, Color.LTGRAY, false));
        View line = new View(this);
        line.setBackgroundColor(Color.rgb(55,55,55));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, dp(1));
        lp.topMargin = dp(12); lp.bottomMargin = dp(16);
        root.addView(line, lp);
    }

    private void addSwitch(String title, String detail, boolean checked, Toggle callback) {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.VERTICAL);
        row.setPadding(dp(14), dp(10), dp(14), dp(10));
        row.setBackgroundColor(Color.rgb(25,25,25));
        LinearLayout.LayoutParams rowLp = new LinearLayout.LayoutParams(-1, -2);
        rowLp.bottomMargin = dp(10);
        root.addView(row, rowLp);
        Switch sw = new Switch(this);
        sw.setText(title);
        sw.setTextColor(Color.WHITE);
        sw.setTextSize(16);
        sw.setChecked(checked);
        row.addView(sw);
        row.addView(text(detail, 12, Color.GRAY, false));
        sw.setOnCheckedChangeListener((button, value) -> callback.changed(value));
    }

    interface Toggle { void changed(boolean value); }

    private Button button(String label, Runnable action) {
        Button b = new Button(this);
        b.setText(label);
        b.setTextColor(Color.WHITE);
        b.setAllCaps(false);
        b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.rgb(48,48,48)));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, dp(52));
        lp.topMargin = dp(9);
        root.addView(b, lp);
        b.setOnClickListener(v -> action.run());
        return b;
    }

    private void showHome() {
        setup("PRO TRAINING • автономный тренажёр");
        root.addView(text("МОДУЛИ", 13, Color.GRAY, true));
        addSwitch("PRO Dodge", "Автоматическое уклонение внутри тренировочной арены", proDodge, v -> proDodge = v);
        addSwitch("Projectile Detector", "Показ учебных снарядов и их направлений", projectile, v -> projectile = v);
        addSwitch("Aim Trainer", "Тренировка наведения на учебные цели", aimTrainer, v -> aimTrainer = v);
        addSwitch("Sound alerts", "Звуковые уведомления тренажёра", soundAlerts, v -> soundAlerts = v);
        button("Открыть тренировку", () -> showTraining());
        button("Настройки", () -> showSettings());
        root.addView(text("Это отдельный тренажёр. Он не управляет матчами Brawl Stars.", 12, Color.GRAY, false));
    }

    private void showTraining() {
        setup("ТРЕНИРОВОЧНАЯ АРЕНА");
        root.addView(text("Упражнение: уклонение от снарядов", 19, Color.WHITE, true));
        root.addView(text("В этой сборке показан базовый автономный экран тренировки. Настоящий экран Brawl Stars не считывается.", 14, Color.LTGRAY, false));
        if (proDodge) root.addView(text("PRO Dodge: ВКЛЮЧЁН", 15, Color.GREEN, true));
        else root.addView(text("PRO Dodge: ВЫКЛЮЧЕН", 15, Color.GRAY, true));
        if (projectile) root.addView(text("Детектор учебных снарядов: ВКЛЮЧЁН", 14, Color.WHITE, false));
        if (aimTrainer) root.addView(text("Тренировка прицела: ВКЛЮЧЕНА", 14, Color.WHITE, false));
        button("Запустить упражнение", () -> Toast.makeText(this, "Тренировка запущена", Toast.LENGTH_SHORT).show());
        button("Назад", () -> showHome());
    }

    private void showSettings() {
        setup("НАСТРОЙКИ");
        root.addView(text("Профиль: Minimal / тёмная тема", 16, Color.WHITE, true));
        root.addView(text("Версия приложения: 1.0", 14, Color.LTGRAY, false));
        root.addView(text("Совместимость: Android 6.0 и новее (API 23+).", 14, Color.LTGRAY, false));
        button("Назад", () -> showHome());
    }
}
