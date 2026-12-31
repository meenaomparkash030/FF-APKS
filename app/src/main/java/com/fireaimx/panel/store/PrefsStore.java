package com.fireaimx.panel.store;

import android.content.Context;
import android.content.SharedPreferences;
import com.fireaimx.panel.model.SensitivityPreset;
import com.fireaimx.panel.model.AimStats;
import org.json.JSONArray;
import org.json.JSONObject;

public class PrefsStore {
    private final SharedPreferences sp;

    public PrefsStore(Context ctx) {
        sp = ctx.getApplicationContext()
                 .getSharedPreferences("fireaimx", Context.MODE_PRIVATE);
    }

    public SharedPreferences raw() { return sp; }

    public void saveSensitivity(SensitivityPreset p) {
        sp.edit().putString("sens_active", p.toJson().toString()).apply();
    }

    public SensitivityPreset loadSensitivity() {
        String s = sp.getString("sens_active", null);
        if (s == null) return new SensitivityPreset("default", 50, 50, 50, 50, 50, 50);
        try { return SensitivityPreset.fromJson(new JSONObject(s)); }
        catch (Exception e) { return new SensitivityPreset("default", 50, 50, 50, 50, 50, 50); }
    }

    public void appendStats(AimStats st) {
        try {
            JSONArray arr = new JSONArray(sp.getString("aim_stats", "[]"));
            JSONObject o = new JSONObject();
            o.put("ts", st.timestamp); o.put("score", st.score);
            o.put("hits", st.hits); o.put("misses", st.misses);
            o.put("react", st.avgReactionMs);
            arr.put(o);
            sp.edit().putString("aim_stats", arr.toString()).apply();
        } catch (Exception ignored) {}
    }

    public JSONArray stats() {
        try { return new JSONArray(sp.getString("aim_stats", "[]")); }
        catch (Exception e) { return new JSONArray(); }
    }

    public int bestScore() {
        JSONArray arr = stats();
        int best = 0;
        for (int i = 0; i < arr.length(); i++) {
            int s = arr.optJSONObject(i).optInt("score", 0);
            if (s > best) best = s;
        }
        return best;
    }
}
