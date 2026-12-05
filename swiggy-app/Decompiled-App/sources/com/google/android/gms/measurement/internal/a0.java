package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes4.dex */
public final class a0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f21318f = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21319a;
    public final z b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f21320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f21321d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Object f21322e = null;

    public a0(String str, Object obj, z zVar) {
        this.f21319a = str;
        this.f21320c = obj;
        this.b = zVar;
    }

    public final Object a(Object obj) {
        synchronized (this.f21321d) {
        }
        if (obj != null) {
            return obj;
        }
        if (r1.f21602e == null) {
            return this.f21320c;
        }
        synchronized (f21318f) {
            try {
                if (com.google.android.gms.ads.internal.client.o.a()) {
                    return this.f21322e == null ? this.f21320c : this.f21322e;
                }
                try {
                    for (a0 a0Var : t.f21622a) {
                        if (com.google.android.gms.ads.internal.client.o.a()) {
                            throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                        }
                        Object objZza = null;
                        try {
                            z zVar = a0Var.b;
                            if (zVar != null) {
                                objZza = zVar.zza();
                            }
                        } catch (IllegalStateException unused) {
                        }
                        synchronized (f21318f) {
                            a0Var.f21322e = objZza;
                        }
                    }
                } catch (SecurityException unused2) {
                }
                z zVar2 = this.b;
                if (zVar2 == null) {
                    return this.f21320c;
                }
                try {
                    return zVar2.zza();
                } catch (IllegalStateException unused3) {
                    return this.f21320c;
                } catch (SecurityException unused4) {
                    return this.f21320c;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
