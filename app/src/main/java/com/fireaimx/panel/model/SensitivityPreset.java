package com.fireaimx.panel.model;

import org.json.JSONException;
import org.json.JSONObject;

public class SensitivityPreset {
    public String name;
    public int general, redDot, scope2x, scope4x, sniper, freeLook;

    public SensitivityPreset() {}

    public SensitivityPreset(String name, int general, int redDot, int scope2x,
                             int scope4x, int sniper, int freeLook) {
        this.name = name;
        this.general = general;
        this.redDot = redDot;
        this.scope2x = scope2x;
        this.scope4x = scope4x;
        this.sniper = sniper;
        this.freeLook = freeLook;
    }

    public JSONObject toJson() {
        try {
            JSONObject o = new JSONObject();
            o.put("name", name); o.put("general", general);
            o.put("redDot", redDot); o.put("scope2x", scope2x);
            o.put("scope4x", scope4x); o.put("sniper", sniper);
            o.put("freeLook", freeLook);
            return o;
        } catch (JSONException e) { return new JSONObject(); }
    }

    public static SensitivityPreset fromJson(JSONObject o) {
        return new SensitivityPreset(
            o.optString("name", "custom"),
            o.optInt("general", 50), o.optInt("redDot", 50),
            o.optInt("scope2x", 50), o.optInt("scope4x", 50),
            o.optInt("sniper", 50), o.optInt("freeLook", 50));
    }
}
