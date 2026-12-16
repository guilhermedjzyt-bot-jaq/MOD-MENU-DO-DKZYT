package com.dkzyt.external;

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class ConfigActivity extends Activity {
    private SharedPreferences prefs;
    private int dp(float v) { return (int)(v * getResources().getDisplayMetrics().density + 0.5f); }

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        prefs = getSharedPreferences("dkzyt_config", MODE_PRIVATE);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(22), dp(28), dp(22), dp(20));
        root.setBackgroundColor(Color.rgb(15, 12, 17));

        TextView title = new TextView(this);
        title.setText("DKZYT • CONFIGURAÇÕES");
        title.setTextColor(Color.WHITE);
        title.setTextSize(21);
        root.addView(title);

        TextView label = new TextView(this);
        label.setText("Cor principal em HEX (ex.: #FF1744)");
        label.setTextColor(Color.LTGRAY);
        label.setPadding(0, dp(22), 0, dp(8));
        root.addView(label);

        EditText color = new EditText(this);
        color.setSingleLine(true);
        color.setTextColor(Color.WHITE);
        color.setHintTextColor(Color.GRAY);
        color.setHint("#FF1744");
        color.setText(prefs.getString("accent", "#FF1744"));
        root.addView(color);

        Button save = new Button(this);
        save.setText("SALVAR CONFIGURAÇÃO");
        save.setOnClickListener(v -> {
            String value = color.getText().toString().trim();
            try {
                Color.parseColor(value);
                prefs.edit().putString("accent", value).apply();
                Toast.makeText(this, "Configuração salva.", Toast.LENGTH_SHORT).show();
            } catch (IllegalArgumentException ex) {
                Toast.makeText(this, "HEX inválido. Exemplo: #FF1744", Toast.LENGTH_SHORT).show();
            }
        });
        root.addView(save);

        TextView info = new TextView(this);
        info.setText("\nAs preferências são armazenadas localmente no aplicativo.");
        info.setTextColor(Color.GRAY);
        root.addView(info);
        setContentView(root);
    }
}
