package com.bureau.base;

import android.content.pm.PackageManager;
import android.os.Build;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {
    public static boolean a(PackageManager packageManager, String str) {
        packageManager.getClass();
        str.getClass();
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                packageManager.getPackageInfo(str, PackageManager.PackageInfoFlags.of(128L));
                return true;
            }
            packageManager.getPackageInfo(str, 128);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
