package com.google.android.gms.ads.internal.util.client;

import android.util.Log;
import com.google.android.gms.internal.ads.zzfvr;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final zzfvr f20225a = zzfvr.zza(4000);

    public static String a(String str) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        return stackTrace.length >= 4 ? androidx.compose.ui.unit.a.i(stackTrace[3].getLineNumber(), str, " @") : str;
    }

    public static void b(String str) {
        if (h(3)) {
            if (str.length() <= 4000) {
                LogInstrumentation.d("Ads", str);
                return;
            }
            boolean z = true;
            for (String str2 : f20225a.zzd(str)) {
                if (z) {
                    LogInstrumentation.d("Ads", str2);
                } else {
                    LogInstrumentation.d("Ads-cont", str2);
                }
                z = false;
            }
        }
    }

    public static void c(String str) {
        if (h(6)) {
            if (str.length() <= 4000) {
                LogInstrumentation.e("Ads", str);
                return;
            }
            boolean z = true;
            for (String str2 : f20225a.zzd(str)) {
                if (z) {
                    LogInstrumentation.e("Ads", str2);
                } else {
                    LogInstrumentation.e("Ads-cont", str2);
                }
                z = false;
            }
        }
    }

    public static void d(String str, Throwable th) {
        if (h(6)) {
            LogInstrumentation.e("Ads", str, th);
        }
    }

    public static void e(String str) {
        if (h(5)) {
            if (str == null || str.length() <= 4000) {
                LogInstrumentation.w("Ads", str);
                return;
            }
            boolean z = true;
            for (String str2 : f20225a.zzd(str)) {
                if (z) {
                    LogInstrumentation.w("Ads", str2);
                } else {
                    LogInstrumentation.w("Ads-cont", str2);
                }
                z = false;
            }
        }
    }

    public static void f(String str, Throwable th) {
        if (h(5)) {
            LogInstrumentation.w("Ads", str, th);
        }
    }

    public static void g(String str, Exception exc) {
        if (h(5)) {
            if (exc != null) {
                f(a(str), exc);
            } else {
                e(a(str));
            }
        }
    }

    public static boolean h(int i2) {
        return i2 >= 5 || Log.isLoggable("Ads", i2);
    }
}
