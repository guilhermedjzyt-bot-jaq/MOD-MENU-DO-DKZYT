package com.dkzyt.external;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;

public class DemoOverlayActivity extends Activity {
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().getDecorView().setBackgroundColor(Color.rgb(10, 10, 14));
        setContentView(new DemoView());
    }

    private class DemoView extends View {
        private final Paint p = new Paint(3);
        DemoView() { super(DemoOverlayActivity.this); }
        @Override protected void onDraw(Canvas c) {
            super.onDraw(c);
            float w = getWidth(), h = getHeight();
            p.setColor(Color.WHITE); p.setTextSize(18);
            c.drawText("DKZYT • ESP DE DEMONSTRAÇÃO", 24, 48, p);
            p.setColor(Color.rgb(255, 35, 75)); p.setStyle(Paint.Style.STROKE); p.setStrokeWidth(3);
            c.drawRect(w * .34f, h * .28f, w * .66f, h * .72f, p);
            c.drawLine(w * .5f, 0, w * .5f, h * .28f, p);
            p.setStyle(Paint.Style.FILL); p.setColor(Color.GREEN);
            c.drawRect(w * .36f, h * .24f, w * .64f, h * .255f, p);
            p.setColor(Color.WHITE); p.setTextSize(13);
            c.drawText("ALVO FICTÍCIO • HP 100%", w * .34f, h * .76f, p);
            p.setTextSize(12); p.setColor(Color.GRAY);
            c.drawText("Somente desenho local; sem dados de jogo.", 24, h - 30, p);
        }
    }
}
