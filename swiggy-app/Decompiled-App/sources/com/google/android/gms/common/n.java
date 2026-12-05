package com.google.android.gms.common;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.internal.b0;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.z;
import com.google.android.gms.dynamite.DynamiteModule$LoadingException;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f20841a;
    public static final i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile b0 f20842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f20843d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Context f20844e;

    static {
        new i(j.k("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u007f¢fú§p\u0085xb±"), 0);
        new i(j.k("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014QÕÛ\u0004÷XçB\u0086<"), 1);
        new i(j.k("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"), 2);
        new i(j.k("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"), 3);
        f20841a = new i(j.k("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"), 4);
        b = new i(j.k("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"), 5);
        f20843d = new Object();
    }

    public static void a() {
        if (f20842c != null) {
            return;
        }
        c0.i(f20844e);
        synchronized (f20843d) {
            try {
                if (f20842c == null) {
                    f20842c = a0.d(com.google.android.gms.dynamite.e.c(f20844e, com.google.android.gms.dynamite.e.f20926e, "com.google.android.gms.googlecertificates").b("com.google.android.gms.common.GoogleCertificatesImpl"));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static p b(String str, k kVar, boolean z, boolean z2) {
        try {
            a();
            c0.i(f20844e);
            try {
                return ((z) f20842c).d(new zzt(str, kVar, z, z2), new com.google.android.gms.dynamic.b(f20844e.getPackageManager())) ? p.f20846d : new o(new l(z, str, kVar));
            } catch (RemoteException e2) {
                LogInstrumentation.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
                return p.c("module call", e2);
            }
        } catch (DynamiteModule$LoadingException e3) {
            LogInstrumentation.e("GoogleCertificates", "Failed to get Google certificates from remote", e3);
            return p.c("module init: ".concat(String.valueOf(e3.getMessage())), e3);
        }
    }
}
