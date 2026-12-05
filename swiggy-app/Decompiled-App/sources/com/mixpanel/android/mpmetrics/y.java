package com.mixpanel.android.mpmetrics;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.hardware.display.DisplayManager;
import android.util.DisplayMetrics;
import android.view.Display;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public final class y {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static y f23588g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f23589h = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f23590a;
    public final Boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Boolean f23591c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DisplayMetrics f23592d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f23593e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f23594f;

    public y(Context context) {
        String str;
        Integer numValueOf;
        Method method;
        Boolean bool;
        Boolean bool2;
        this.f23590a = context;
        PackageManager packageManager = context.getPackageManager();
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
            str = packageInfo.versionName;
            try {
                numValueOf = Integer.valueOf(packageInfo.versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
                coil3.svg.internal.a.a0("MixpanelAPI.SysInfo", "System information constructed with a context that apparently doesn't exist.");
                numValueOf = null;
            }
        } catch (PackageManager.NameNotFoundException unused2) {
            str = null;
        }
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        int i2 = applicationInfo.labelRes;
        this.f23593e = str;
        this.f23594f = numValueOf;
        if (i2 == 0) {
            CharSequence charSequence = applicationInfo.nonLocalizedLabel;
            if (charSequence != null) {
                charSequence.toString();
            }
        } else {
            context.getString(i2);
        }
        try {
            method = packageManager.getClass().getMethod("hasSystemFeature", String.class);
        } catch (NoSuchMethodException unused3) {
            method = null;
        }
        if (method != null) {
            try {
                bool = (Boolean) method.invoke(packageManager, "android.hardware.nfc");
                try {
                    bool2 = (Boolean) method.invoke(packageManager, "android.hardware.telephony");
                } catch (IllegalAccessException unused4) {
                    coil3.svg.internal.a.a0("MixpanelAPI.SysInfo", "System version appeared to support PackageManager.hasSystemFeature, but we were unable to call it.");
                    bool2 = null;
                } catch (InvocationTargetException unused5) {
                    coil3.svg.internal.a.a0("MixpanelAPI.SysInfo", "System version appeared to support PackageManager.hasSystemFeature, but we were unable to call it.");
                    bool2 = null;
                }
            } catch (IllegalAccessException unused6) {
                bool = null;
            } catch (InvocationTargetException unused7) {
                bool = null;
            }
        } else {
            bool2 = null;
            bool = null;
        }
        this.b = bool;
        this.f23591c = bool2;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.f23592d = displayMetrics;
        DisplayManager displayManager = (DisplayManager) this.f23590a.getSystemService("display");
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (display != null) {
            display.getMetrics(displayMetrics);
        } else {
            displayMetrics.setTo(this.f23590a.getResources().getDisplayMetrics());
        }
    }
}
