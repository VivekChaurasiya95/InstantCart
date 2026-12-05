package com.google.android.gms.common.internal;

import android.util.Log;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20771a;
    public final String b;

    public k(String str, String str2) {
        c0.c(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        this.f20771a = str;
        this.b = (str2 == null || str2.length() <= 0) ? null : str2;
    }

    public final void a(String str, String str2) {
        if (Log.isLoggable(this.f20771a, 3)) {
            LogInstrumentation.d(str, f(str2));
        }
    }

    public final void b(String str, String str2) {
        if (Log.isLoggable(this.f20771a, 6)) {
            LogInstrumentation.e(str, f(str2));
        }
    }

    public final void c(String str, String str2, Exception exc) {
        if (Log.isLoggable(this.f20771a, 6)) {
            LogInstrumentation.e(str, f(str2), exc);
        }
    }

    public final void d(String str, String str2) {
        if (Log.isLoggable(this.f20771a, 4)) {
            LogInstrumentation.i(str, f(str2));
        }
    }

    public final void e(String str, String str2) {
        if (Log.isLoggable(this.f20771a, 5)) {
            LogInstrumentation.w(str, f(str2));
        }
    }

    public final String f(String str) {
        String str2 = this.b;
        return str2 == null ? str : str2.concat(str);
    }
}
