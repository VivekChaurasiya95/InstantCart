package com.google.android.gms.measurement.internal;

import android.os.Handler;
import com.google.android.gms.internal.measurement.zzdh;

/* JADX INFO: loaded from: classes4.dex */
public abstract class m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile zzdh f21525d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p1 f21526a;
    public final com.google.common.util.concurrent.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile long f21527c;

    public m(p1 p1Var) {
        com.google.android.gms.common.internal.c0.i(p1Var);
        this.f21526a = p1Var;
        this.b = new com.google.common.util.concurrent.h(this, p1Var, false, 10);
    }

    public final void a() {
        this.f21527c = 0L;
        d().removeCallbacks(this.b);
    }

    public final void b(long j2) {
        a();
        if (j2 >= 0) {
            ((com.google.android.gms.common.util.c) this.f21526a.zzb()).getClass();
            this.f21527c = System.currentTimeMillis();
            if (d().postDelayed(this.b, j2)) {
                return;
            }
            this.f21526a.zzj().f21443g.c("Failed to schedule delayed post. time", Long.valueOf(j2));
        }
    }

    public abstract void c();

    public final Handler d() {
        zzdh zzdhVar;
        if (f21525d != null) {
            return f21525d;
        }
        synchronized (m.class) {
            try {
                if (f21525d == null) {
                    f21525d = new zzdh(this.f21526a.zza().getMainLooper());
                }
                zzdhVar = f21525d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzdhVar;
    }
}
