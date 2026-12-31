package com.fireaimx.panel.util;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;

public class BatteryInfo {
    public static int percent(Context ctx) {
        Intent i = ctx.registerReceiver(null,
            new IntentFilter(Intent.ACTION_BATTERY_CHANGED));
        if (i == null) return -1;
        int level = i.getIntExtra(BatteryManager.EXTRA_LEVEL, -1);
        int scale = i.getIntExtra(BatteryManager.EXTRA_SCALE, 100);
        return (int)((level * 100f) / scale);
    }

    public static float temperatureC(Context ctx) {
        Intent i = ctx.registerReceiver(null,
            new IntentFilter(Intent.ACTION_BATTERY_CHANGED));
        if (i == null) return -1f;
        return i.getIntExtra(BatteryManager.EXTRA_TEMPERATURE, 0) / 10f;
    }

    public static String charging(Context ctx) {
        Intent i = ctx.registerReceiver(null,
            new IntentFilter(Intent.ACTION_BATTERY_CHANGED));
        if (i == null) return "unknown";
        int status = i.getIntExtra(BatteryManager.EXTRA_STATUS, -1);
        return (status == BatteryManager.BATTERY_STATUS_CHARGING ||
                status == BatteryManager.BATTERY_STATUS_FULL) ? "charging" : "unplugged";
    }
}
