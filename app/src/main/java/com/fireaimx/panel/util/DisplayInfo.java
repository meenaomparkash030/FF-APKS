package com.fireaimx.panel.util;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.WindowManager;

public class DisplayInfo {
    public static DisplayMetrics metrics(Context ctx) {
        WindowManager wm = (WindowManager) ctx.getSystemService(Context.WINDOW_SERVICE);
        DisplayMetrics dm = new DisplayMetrics();
        wm.getDefaultDisplay().getRealMetrics(dm);
        return dm;
    }

    public static String resolution(Context ctx) {
        DisplayMetrics dm = metrics(ctx);
        return dm.widthPixels + " x " + dm.heightPixels;
    }

    public static int dpi(Context ctx) {
        return metrics(ctx).densityDpi;
    }
}
