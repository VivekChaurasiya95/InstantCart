package com.bumptech.glide.load.engine.cache;

import android.content.SharedPreferences;
import android.util.Log;
import androidx.compose.foundation.lazy.layout.r1;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.measurement.internal.f1;
import com.google.android.gms.measurement.internal.q0;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f15185a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f15186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f15187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f15188e;

    public e(q0 q0Var, long j2) {
        this.f15188e = q0Var;
        c0.f("health_monitor");
        c0.a(j2 > 0);
        this.b = "health_monitor:start";
        this.f15186c = "health_monitor:count";
        this.f15187d = "health_monitor:value";
        this.f15185a = j2;
    }

    public synchronized com.bumptech.glide.disklrucache.d a() {
        try {
            if (((com.bumptech.glide.disklrucache.d) this.f15188e) == null) {
                this.f15188e = com.bumptech.glide.disklrucache.d.u(this.f15185a, (File) this.f15186c);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (com.bumptech.glide.disklrucache.d) this.f15188e;
    }

    public void b() {
        q0 q0Var = (q0) this.f15188e;
        q0Var.v();
        ((f1) q0Var.b).n.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor editorEdit = q0Var.E().edit();
        editorEdit.remove((String) this.f15186c);
        editorEdit.remove((String) this.f15187d);
        editorEdit.putLong((String) this.b, jCurrentTimeMillis);
        editorEdit.apply();
    }

    @Override // com.bumptech.glide.load.engine.cache.b
    public File l(com.bumptech.glide.load.d dVar) {
        String strJ = ((androidx.work.impl.model.e) this.b).j(dVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            LogInstrumentation.v("DiskLruCacheWrapper", "Get: Obtained: " + strJ + " for for Key: " + dVar);
        }
        try {
            com.google.android.gms.auth.api.signin.internal.h hVarR = a().r(strJ);
            if (hVarR != null) {
                return ((File[]) hVarR.b)[0];
            }
            return null;
        } catch (IOException e2) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            LogInstrumentation.w("DiskLruCacheWrapper", "Unable to get from disk cache", e2);
            return null;
        }
    }

    @Override // com.bumptech.glide.load.engine.cache.b
    public void q(com.bumptech.glide.load.d dVar, com.facebook.applinks.c cVar) {
        String strJ = ((androidx.work.impl.model.e) this.b).j(dVar);
        androidx.work.impl.model.c cVar2 = (androidx.work.impl.model.c) this.f15187d;
        cVar2.b(strJ);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                LogInstrumentation.v("DiskLruCacheWrapper", "Put: Obtained: " + strJ + " for for Key: " + dVar);
            }
            try {
                com.bumptech.glide.disklrucache.d dVarA = a();
                if (dVarA.r(strJ) != null) {
                    cVar2.k(strJ);
                    return;
                }
                r1 r1VarK = dVarA.k(strJ);
                if (r1VarK == null) {
                    throw new IllegalStateException("Had two simultaneous puts for: ".concat(strJ));
                }
                try {
                    if (((com.bumptech.glide.load.a) cVar.b).n(cVar.f16241c, r1VarK.n(), (com.bumptech.glide.load.g) cVar.f16242d)) {
                        r1VarK.h();
                    }
                    r1VarK.b();
                    cVar2.k(strJ);
                } catch (Throwable th) {
                    r1VarK.b();
                    throw th;
                }
            } catch (IOException e2) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    LogInstrumentation.w("DiskLruCacheWrapper", "Unable to put to disk cache", e2);
                }
            }
        } catch (Throwable th2) {
            cVar2.k(strJ);
            throw th2;
        }
    }

    public e(File file) {
        this.f15187d = new androidx.work.impl.model.c(6);
        this.f15186c = file;
        this.f15185a = 262144000L;
        this.b = new androidx.work.impl.model.e(6);
    }
}
