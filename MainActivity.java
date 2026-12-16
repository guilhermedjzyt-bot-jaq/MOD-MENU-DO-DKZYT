package com.dkzyt.external;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.graphics.Color;

public class MainActivity extends Activity {
    private int dp(float value) {
        return (int) (value * getResources().getDisplayMetrics().density + 0.5f);
    }

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().getDecorView().setBackgroundColor(Color.rgb(12, 10, 14));

        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(24), dp(32), dp(24), dp(24));
        page.setBackgroundColor(Color.rgb(12, 10, 14));

        TextView title = new TextView(this);
        title.setText("DKZYT  /  NATIVE PRO");
        title.setTextColor(Color.WHITE);
        title.setTextSize(24);
        title.setPadding(0, 0, 0, dp(12));
        page.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Framework Android • Java + JNI + C++17");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setTextSize(14);
        page.addView(subtitle);

        TextView nativeStatus = new TextView(this);
        nativeStatus.setTextColor(Color.rgb(255, 70, 95));
        nativeStatus.setPadding(0, dp(22), 0, dp(22));
        nativeStatus.setText(NativeBridge.status());
        page.addView(nativeStatus);

        Button start = new Button(this);
        start.setText("ATIVAR MENU FLUTUANTE");
        start.setOnClickListener(v -> {
            if (!Settings.canDrawOverlays(this)) {
                Intent permission = new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:" + getPackageName()));
                startActivity(permission);
                return;
            }
            startService(new Intent(this, OverlayService.class));
            finish();
        });
        page.addView(start);

        Button config = new Button(this);
        config.setText("CONFIGURAÇÕES");
        config.setOnClickListener(v -> startActivity(new Intent(this, ConfigActivity.class)));
        page.addView(config);

        TextView note = new TextView(this);
        note.setText("\nEste framework usa apenas dados gráficos fictícios para demonstrar o overlay. Não lê nem altera a memória de jogos ou processos de terceiros.");
        note.setTextColor(Color.GRAY);
        note.setTextSize(12);
        page.addView(note);

        setContentView(page);
    }
}
