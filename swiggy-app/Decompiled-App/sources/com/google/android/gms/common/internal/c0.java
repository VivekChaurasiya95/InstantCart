package com.google.android.gms.common.internal;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.core.view.d2;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
public abstract class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f20750a = new Object();
    public static boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f20751c;

    public static void a(boolean z) {
        if (z) {
            return;
        }
        kotlinx.io.a.w();
    }

    public static void b(boolean z, String str) {
        if (z) {
            return;
        }
        com.google.gson.internal.c.t(str);
    }

    public static void c(boolean z, String str, Object... objArr) {
        if (!z) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
    }

    public static void d(Handler handler) {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != handler.getLooper()) {
            String name = looperMyLooper != null ? looperMyLooper.getThread().getName() : "null current looper";
            String name2 = handler.getLooper().getThread().getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + String.valueOf(name2).length() + 35 + 1);
            androidx.compose.ui.unit.a.z(sb, "Must be called on ", name2, " thread, but got ", name);
            d2.l(sb, CLConstants.DOT_SALT_DELIMETER);
        }
    }

    public static void e(String str) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            return;
        }
        defpackage.e.f(str);
    }

    public static void f(String str) {
        if (TextUtils.isEmpty(str)) {
            com.google.gson.internal.c.t("Given String is empty or null");
        }
    }

    public static void g(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            com.google.gson.internal.c.t(str2);
        }
    }

    public static void h(String str) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return;
        }
        defpackage.e.f(str);
    }

    public static void i(Object obj) {
        if (obj != null) {
            return;
        }
        com.google.gson.internal.c.s("null reference");
    }

    public static void j(Object obj, String str) {
        if (obj != null) {
            return;
        }
        com.google.gson.internal.c.s(str);
    }

    public static void k(boolean z) {
        if (z) {
            return;
        }
        kotlinx.io.a.z();
    }

    public static void l(boolean z, String str) {
        if (z) {
            return;
        }
        defpackage.e.f(str);
    }
}
