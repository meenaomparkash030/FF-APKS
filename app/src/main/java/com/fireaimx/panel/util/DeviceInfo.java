package com.fireaimx.panel.util;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.StatFs;

import java.io.File;

public class DeviceInfo {

    public static String manufacturerModel() {
        return Build.MANUFACTURER + " " + Build.MODEL;
    }

    public static String androidVersion() {
        return "Android " + Build.VERSION.RELEASE + " (API " + Build.VERSION.SDK_INT + ")";
    }

    public static String cpuAbi() {
        if (Build.SUPPORTED_ABIS != null && Build.SUPPORTED_ABIS.length > 0)
            return String.join(", ", Build.SUPPORTED_ABIS);
        return Build.CPU_ABI;
    }

    public static int cpuCores() {
        return Runtime.getRuntime().availableProcessors();
    }

    public static String totalRam(Context ctx) {
        ActivityManager am = (ActivityManager) ctx.getSystemService(Context.ACTIVITY_SERVICE);
        ActivityManager.MemoryInfo mi = new ActivityManager.MemoryInfo();
        am.getMemoryInfo(mi);
        return Format.bytes(mi.totalMem);
    }

    public static String availableRam(Context ctx) {
        ActivityManager am = (ActivityManager) ctx.getSystemService(Context.ACTIVITY_SERVICE);
        ActivityManager.MemoryInfo mi = new ActivityManager.MemoryInfo();
        am.getMemoryInfo(mi);
        return Format.bytes(mi.availMem);
    }

    public static String storageTotal() {
        StatFs sf = new StatFs(android.os.Environment.getDataDirectory().getAbsolutePath());
        return Format.bytes(sf.getBlockSizeLong() * sf.getBlockCountLong());
    }

    public static String storageFree() {
        StatFs sf = new StatFs(android.os.Environment.getDataDirectory().getAbsolutePath());
        return Format.bytes(sf.getBlockSizeLong() * sf.getAvailableBlocksLong());
    }
}
