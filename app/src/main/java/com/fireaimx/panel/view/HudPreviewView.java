package com.fireaimx.panel.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

import java.util.ArrayList;
import java.util.List;

public class HudPreviewView extends View {

    public static class HudButton {
        public float x, y, r;
        public String label;
        public HudButton(float x, float y, float r, String label) {
            this.x = x; this.y = y; this.r = r; this.label = label;
        }
    }

    private List<HudButton> buttons = new ArrayList<>();
    private Paint circle = new Paint(Paint.ANTI_ALIAS_FLAG);
    private Paint text = new Paint(Paint.ANTI_ALIAS_FLAG);

    public HudPreviewView(Context c) { super(c); init(); }
    public HudPreviewView(Context c, AttributeSet a) { super(c, a); init(); }
    public HudPreviewView(Context c, AttributeSet a, int d) { super(c, a, d); init(); }

    private void init() {
        circle.setColor(0xFFFF1E1E);
        circle.setStyle(Paint.Style.STROKE);
        circle.setStrokeWidth(4f);
        circle.setAlpha(180);
        text.setColor(0xFFFFFFFF);
        text.setTextSize(28f);
        text.setTextAlign(Paint.Align.CENTER);
    }

    public void setButtons(List<HudButton> b) { buttons = b; invalidate(); }

    @Override protected void onDraw(Canvas cv) {
        super.onDraw(cv);
        float w = getWidth(), h = getHeight();
        // Reference grid
        circle.setAlpha(40);
        for (int i = 1; i < 10; i++) {
            cv.drawLine(w * i / 10f, 0, w * i / 10f, h, circle);
            cv.drawLine(0, h * i / 10f, w, h * i / 10f, circle);
        }
        circle.setAlpha(180);
        for (HudButton b : buttons) {
            cv.drawCircle(w * b.x, h * b.y, b.r, circle);
            cv.drawText(b.label, w * b.x, h * b.y + 10, text);
        }
    }

    public static List<HudButton> twoFinger() {
        List<HudButton> l = new ArrayList<>();
        l.add(new HudButton(0.85f, 0.75f, 90, "FIRE"));
        l.add(new HudButton(0.15f, 0.80f, 70, "MOVE"));
        return l;
    }
    public static List<HudButton> threeFinger() {
        List<HudButton> l = new ArrayList<>();
        l.add(new HudButton(0.85f, 0.75f, 90, "FIRE"));
        l.add(new HudButton(0.75f, 0.55f, 70, "AIM"));
        l.add(new HudButton(0.15f, 0.80f, 70, "MOVE"));
        return l;
    }
    public static List<HudButton> fourFinger() {
        List<HudButton> l = new ArrayList<>();
        l.add(new HudButton(0.85f, 0.75f, 90, "FIRE"));
        l.add(new HudButton(0.75f, 0.55f, 70, "AIM"));
        l.add(new HudButton(0.15f, 0.80f, 70, "MOVE"));
        l.add(new HudButton(0.15f, 0.55f, 70, "JUMP"));
        return l;
    }
}
