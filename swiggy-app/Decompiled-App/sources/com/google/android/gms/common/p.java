package com.google.android.gms.common;

import android.content.pm.PackageManager;
import android.util.Log;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes4.dex */
public class p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p f20846d = new p(null, null, true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f20847a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Throwable f20848c;

    public p(String str, Throwable th, boolean z) {
        this.f20847a = z;
        this.b = str;
        this.f20848c = th;
    }

    public static p b(String str) {
        return new p(str, null, false);
    }

    public static p c(String str, Exception exc) {
        return new p(str, exc, false);
    }

    public static p e() {
        return new p(null, null, true);
    }

    public static p f(String str, PackageManager.NameNotFoundException nameNotFoundException) {
        return new p(str, nameNotFoundException, false);
    }

    public String a() {
        return this.b;
    }

    public final void d() {
        if (this.f20847a || !Log.isLoggable("GoogleCertificatesRslt", 3)) {
            return;
        }
        Throwable th = this.f20848c;
        if (th != null) {
            LogInstrumentation.d("GoogleCertificatesRslt", a(), th);
        } else {
            LogInstrumentation.d("GoogleCertificatesRslt", a());
        }
    }
}
