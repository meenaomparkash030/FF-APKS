package com.fireaimx.panel.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

import java.util.Random;

public class AimTargetView extends View {

    public interface Listener {
        void onHit(int score);
        void onMiss();
        void onStats(int hits, int misses, long avgReaction);
    }

    private Paint targetPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private Paint hitPaint = new Paint(Paint.ANTI_ALIAS_FLAG);

    private float tx, ty;
    private float radius = 60f;
    private int score = 0, hits = 0, misses = 0;
    private long lastHitTs = 0;
    private long reactionSum = 0;
    private int reactionCount = 0;
    private boolean running = false;

    private int lastW = 0, lastH = 0;
    private Listener listener;
    private final Random rng = new Random();

    public AimTargetView(Context c) { super(c); init(); }
    public AimTargetView(Context c, AttributeSet a) { super(c, a); init(); }
    public AimTargetView(Context c, AttributeSet a, int d) { super(c, a, d); init(); }

    private void init() {
        targetPaint.setColor(0xFFFF1E1E);
        targetPaint.setStyle(Paint.Style.STROKE);
        targetPaint.setStrokeWidth(6f);
        targetPaint.setShadowLayer(16, 0, 0, 0xFFFF1E1E);

        hitPaint.setColor(0xFFFF3B3B);
        hitPaint.setStyle(Paint.Style.FILL);
    }

    public void setListener(Listener l) { listener = l; }

    public void reset() {
        score = hits = misses = 0;
        reactionSum = reactionCount = 0;
        lastHitTs = System.currentTimeMillis();
        running = true;
        spawn();
        invalidate();
    }

    public void stop() { running = false; invalidate(); }

    public boolean isRunning() { return running; }
    public int getScore() { return score; }
    public int getHits() { return hits; }
    public int getMisses() { return misses; }
    public long getAvgReaction() {
        return reactionCount == 0 ? 0 : reactionSum / reactionCount;
    }

    @Override protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        lastW = w; lastH = h;
        if (running) { spawn(); invalidate(); }
    }

    private void spawn() {
        int w = lastW > 0 ? lastW : getWidth();
        int h = lastH > 0 ? lastH : getHeight();
        if (w <= 0 || h <= 0) { tx = 400; ty = 800; return; }
        int minX = (int)(radius + 4);
        int maxX = Math.max(minX + 1, w - (int)(radius + 4));
        int minY = (int)(radius + 4);
        int maxY = Math.max(minY + 1, h - (int)(radius + 4));
        tx = minX + rng.nextInt(maxX - minX);
        ty = minY + rng.nextInt(maxY - minY);
    }

    @Override protected void onDraw(Canvas cv) {
        super.onDraw(cv);
        if (!running) return;
        cv.drawCircle(tx, ty, radius, targetPaint);
        cv.drawCircle(tx, ty, radius * 0.4f, hitPaint);
    }

    @Override public boolean onTouchEvent(MotionEvent e) {
        if (!running) return super.onTouchEvent(e);
        if (e.getAction() == MotionEvent.ACTION_DOWN) {
            float dx = e.getX() - tx;
            float dy = e.getY() - ty;
            long now = System.currentTimeMillis();
            if (dx * dx + dy * dy <= radius * radius) {
                hits++;
                score += 10;
                if (lastHitTs > 0) {
                    reactionSum += (now - lastHitTs);
                    reactionCount++;
                }
                lastHitTs = now;
                if (listener != null) listener.onHit(score);
                spawn();
                invalidate();
            } else {
                misses++;
                if (listener != null) listener.onMiss();
                invalidate();
            }
            if (listener != null) {
                long avg = reactionCount == 0 ? 0 : reactionSum / reactionCount;
                listener.onStats(hits, misses, avg);
            }
            return true;
        }
        return super.onTouchEvent(e);
    }
}
