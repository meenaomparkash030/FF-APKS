package com.fireaimx.panel.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

import java.util.HashMap;
import java.util.Map;

public class TouchTestView extends View {

    public interface Listener {
        void onPointCount(int activePoints, long latencyMs);
    }

    private Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
    private Map<Integer, float[]> points = new HashMap<>();
    private Map<Integer, Long> downTs = new HashMap<>();
    private Listener listener;

    public TouchTestView(Context c) { super(c); init(); }
    public TouchTestView(Context c, AttributeSet a) { super(c, a); init(); }
    public TouchTestView(Context c, AttributeSet a, int d) { super(c, a, d); init(); }

    private void init() {
        p.setColor(0xFFFF1E1E);
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeWidth(5f);
        p.setShadowLayer(14, 0, 0, 0xFFFF1E1E);
    }

    public void setListener(Listener l) { listener = l; }

    @Override public boolean onTouchEvent(MotionEvent e) {
        int action = e.getActionMasked();
        long now = SystemClock.uptimeMillis();

        switch (action) {
            case MotionEvent.ACTION_DOWN:
            case MotionEvent.ACTION_POINTER_DOWN: {
                int idx = e.getActionIndex();
                int id = e.getPointerId(idx);
                points.put(id, new float[]{e.getX(idx), e.getY(idx)});
                downTs.put(id, now);
                break;
            }
            case MotionEvent.ACTION_MOVE: {
                for (int i = 0; i < e.getPointerCount(); i++) {
                    int id = e.getPointerId(i);
                    points.put(id, new float[]{e.getX(i), e.getY(i)});
                }
                break;
            }
            case MotionEvent.ACTION_UP:
            case MotionEvent.ACTION_POINTER_UP: {
                int idx = e.getActionIndex();
                int id = e.getPointerId(idx);
                Long down = downTs.remove(id);
                long latency = down == null ? 0 : now - down;
                points.remove(id);
                if (listener != null) listener.onPointCount(e.getPointerCount(), latency);
                break;
            }
            case MotionEvent.ACTION_CANCEL: {
                points.clear();
                downTs.clear();
                if (listener != null) listener.onPointCount(0, 0);
                break;
            }
        }
        invalidate();
        return true;
    }

    @Override protected void onDraw(Canvas cv) {
        super.onDraw(cv);
        for (Map.Entry<Integer, float[]> en : points.entrySet()) {
            float[] xy = en.getValue();
            cv.drawCircle(xy[0], xy[1], 70, p);
            p.setStyle(Paint.Style.FILL);
            cv.drawCircle(xy[0], xy[1], 10, p);
            p.setStyle(Paint.Style.STROKE);
        }
    }
}
