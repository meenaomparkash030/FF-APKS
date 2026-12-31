package com.fireaimx.panel.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

public class CrosshairView extends View {
    private int shape = 0;
    private int color = 0xFFFF1E1E;
    private int size = 20;
    private int thickness = 3;
    private int alpha = 255;
    private int rotation = 0;
    private boolean glow = true;

    private Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);

    public CrosshairView(Context c) { super(c); }
    public CrosshairView(Context c, AttributeSet a) { super(c, a); }
    public CrosshairView(Context c, AttributeSet a, int d) { super(c, a, d); }

    public void setShape(int s)     { shape = s; invalidate(); }
    public void setColor(int c)     { color = c; invalidate(); }
    public void setSize(int s)      { size = s; invalidate(); }
    public void setThickness(int t) { thickness = t; invalidate(); }
    public void setAlpha(int a)     { alpha = a; invalidate(); }
    public void setRotation(int r)  { rotation = r; invalidate(); }
    public void setGlow(boolean g) {
        glow = g;
        if (g) setLayerType(LAYER_TYPE_SOFTWARE, null);
        else   setLayerType(LAYER_TYPE_HARDWARE, null);
        invalidate();
    }

    @Override protected void onDraw(Canvas cv) {
        super.onDraw(cv);
        float cx = getWidth() / 2f;
        float cy = getHeight() / 2f;

        int col = Color.argb(alpha, Color.red(color), Color.green(color), Color.blue(color));
        p.setColor(col);
        p.setStrokeWidth(thickness);
        p.setStyle(Paint.Style.STROKE);

        if (glow) p.setShadowLayer(12, 0, 0, col);
        else      p.clearShadowLayer();

        cv.save();
        cv.rotate(rotation, cx, cy);

        switch (shape) {
            case 0:
                p.setStyle(Paint.Style.FILL);
                cv.drawCircle(cx, cy, size / 4f, p);
                break;
            case 1:
                cv.drawLine(cx - size, cy, cx - size / 3f, cy, p);
                cv.drawLine(cx + size / 3f, cy, cx + size, cy, p);
                cv.drawLine(cx, cy - size, cx, cy - size / 3f, p);
                cv.drawLine(cx, cy + size / 3f, cx, cy + size, p);
                break;
            case 2:
                cv.drawCircle(cx, cy, size, p);
                break;
            case 3:
                cv.drawLine(cx - size, cy, cx + size, cy, p);
                cv.drawLine(cx, cy, cx, cy + size, p);
                break;
            case 4:
                cv.drawLine(cx, cy - size, cx + size, cy, p);
                cv.drawLine(cx + size, cy, cx, cy + size, p);
                cv.drawLine(cx, cy + size, cx - size, cy, p);
                cv.drawLine(cx - size, cy, cx, cy - size, p);
                break;
            case 5:
                cv.drawLine(cx - size, cy, cx + size, cy, p);
                cv.drawLine(cx, cy - size, cx, cy + size, p);
                break;
        }
        cv.restore();
    }
}
