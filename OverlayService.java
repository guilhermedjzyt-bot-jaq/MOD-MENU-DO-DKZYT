package com.dkzyt.external;

import android.app.Service;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.PixelFormat;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.IBinder;
import android.view.Gravity;
import android.view.WindowManager;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class OverlayService extends Service {
    private WindowManager wm;
    private View root;
    private boolean menuOpen = false;
    private int dp(float v) { return (int)(v * getResources().getDisplayMetrics().density + 0.5f); }

    @Override public void onCreate() {
        super.onCreate();
        wm = (WindowManager) getSystemService(WINDOW_SERVICE);
        buildOverlay();
    }

    private int overlayType() {
        return Build.VERSION.SDK_INT >= 26
                ? WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
                : WindowManager.LayoutParams.TYPE_PHONE;
    }

    private GradientDrawable bg(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(radius));
        d.setStroke(dp(1), Color.rgb(190, 35, 65));
        return d;
    }

    private TextView text(String value, int size) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextColor(Color.WHITE);
        t.setTextSize(size);
        t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        t.setGravity(Gravity.CENTER);
        return t;
    }

    private void buildOverlay() {
        LinearLayout container = new LinearLayout(this);
        container.setOrientation(LinearLayout.VERTICAL);
        container.setPadding(dp(8), dp(8), dp(8), dp(8));
        container.setBackground(bg(Color.rgb(18, 13, 20), 16));

        Button toggle = new Button(this);
        toggle.setText("DK");
        toggle.setTextColor(Color.WHITE);
        toggle.setBackground(bg(Color.rgb(210, 20, 55), 50));
        toggle.setOnClickListener(v -> {
            menuOpen = !menuOpen;
            updateMenu();
        });
        container.addView(toggle, new LinearLayout.LayoutParams(dp(64), dp(52)));

        LinearLayout menu = new LinearLayout(this);
        menu.setOrientation(LinearLayout.VERTICAL);
        menu.setPadding(dp(5), dp(8), dp(5), dp(4));
        menu.setVisibility(View.GONE);
        menu.addView(text("DKZYT EXTERNAL", 15));
        TextView desc = text("PAINEL DE DEMONSTRAÇÃO", 10);
        desc.setTextColor(Color.LTGRAY);
        menu.addView(desc);

        Button demo = new Button(this);
        demo.setText("Exibir ESP fictício");
        demo.setOnClickListener(v -> {
            Intent i = new Intent(this, DemoOverlayActivity.class);
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(i);
        });
        menu.addView(demo);

        Button settings = new Button(this);
        settings.setText("Configurações");
        settings.setOnClickListener(v -> {
            Intent i = new Intent(this, ConfigActivity.class);
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(i);
        });
        menu.addView(settings);

        Button close = new Button(this);
        close.setText("Encerrar overlay");
        close.setOnClickListener(v -> stopSelf());
        menu.addView(close);
        container.addView(menu);
        this.menu = menu;
        root = container;

        WindowManager.LayoutParams p = new WindowManager.LayoutParams(
                dp(220), WindowManager.LayoutParams.WRAP_CONTENT, overlayType(),
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
                        | WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
                PixelFormat.TRANSLUCENT);
        p.gravity = Gravity.TOP | Gravity.START;
        p.x = dp(16);
        p.y = dp(100);
        try { wm.addView(root, p); } catch (Exception ignored) { stopSelf(); }
    }

    private LinearLayout menu;

    private void updateMenu() {
        if (menu != null) menu.setVisibility(menuOpen ? View.VISIBLE : View.GONE);
    }

    @Override public int onStartCommand(Intent intent, int flags, int startId) {
        return START_NOT_STICKY;
    }

    @Override public void onDestroy() {
        try {
            if (wm != null && root != null) wm.removeView(root);
        } catch (Exception ignored) {}
        root = null;
        super.onDestroy();
    }

    @Override public IBinder onBind(Intent intent) { return null; }
}
