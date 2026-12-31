package com.fireaimx.panel.model;

public class AimStats {
    public long timestamp;
    public int score;
    public int hits;
    public int misses;
    public long avgReactionMs;

    public AimStats(long timestamp, int score, int hits, int misses, long avgReactionMs) {
        this.timestamp = timestamp; this.score = score;
        this.hits = hits; this.misses = misses;
        this.avgReactionMs = avgReactionMs;
    }
    public double accuracy() {
        int total = hits + misses;
        return total == 0 ? 0 : (hits * 100.0) / total;
    }
}
