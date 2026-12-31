package com.fireaimx.panel.store;

import android.content.Context;
import com.fireaimx.panel.model.SensitivityPreset;
import org.json.JSONArray;
import org.json.JSONObject;

public class PresetRepository {
    private final PrefsStore prefs;
    public PresetRepository(Context ctx) { prefs = new PrefsStore(ctx); }

    public void saveNamed(SensitivityPreset p) {
        try {
            JSONArray arr = new JSONArray(prefs.raw().getString("presets", "[]"));
            arr.put(p.toJson());
            prefs.raw().edit().putString("presets", arr.toString()).apply();
        } catch (Exception ignored) {}
    }

    public JSONArray list() {
        try { return new JSONArray(prefs.raw().getString("presets", "[]")); }
        catch (Exception e) { return new JSONArray(); }
    }

    public String exportAll() {
        try {
            JSONObject root = new JSONObject();
            root.put("active", prefs.loadSensitivity().toJson());
            root.put("all", list());
            return root.toString();
        } catch (Exception e) { return "{}"; }
    }

    public boolean importAll(String json) {
        try {
            JSONObject root = new JSONObject(json);
            if (root.has("active")) {
                prefs.saveSensitivity(
                    SensitivityPreset.fromJson(root.getJSONObject("active")));
            }
            if (root.has("all") && root.get("all") instanceof JSONArray) {
                prefs.raw().edit()
                    .putString("presets", root.getJSONArray("all").toString())
                    .apply();
            }
            return true;
        } catch (Exception e) { return false; }
    }
}
