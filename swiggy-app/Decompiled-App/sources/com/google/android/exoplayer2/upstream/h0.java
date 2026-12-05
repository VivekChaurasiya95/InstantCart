package com.google.android.exoplayer2.upstream;

import android.os.Looper;
import android.os.SystemClock;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes3.dex */
public final class h0 implements i0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.caverock.androidsvg.n f19583d = new com.caverock.androidsvg.n(-9223372036854775807L, 0, false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.caverock.androidsvg.n f19584e = new com.caverock.androidsvg.n(-9223372036854775807L, 2, false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.caverock.androidsvg.n f19585f = new com.caverock.androidsvg.n(-9223372036854775807L, 3, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f19586a;
    public e0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public IOException f19587c;

    public h0(String str) {
        String strConcat = str.length() != 0 ? "ExoPlayer:Loader:".concat(str) : new String("ExoPlayer:Loader:");
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        this.f19586a = Executors.newSingleThreadExecutor(new androidx.emoji2.text.a(strConcat, 1));
    }

    @Override // com.google.android.exoplayer2.upstream.i0
    public final void a() {
        IOException iOException = this.f19587c;
        if (iOException != null) {
            throw iOException;
        }
        e0 e0Var = this.b;
        if (e0Var != null) {
            int i2 = e0Var.f19564a;
            IOException iOException2 = e0Var.f19567e;
            if (iOException2 != null && e0Var.f19568f > i2) {
                throw iOException2;
            }
        }
    }

    public final void b() {
        e0 e0Var = this.b;
        com.google.android.exoplayer2.util.c.j(e0Var);
        e0Var.a(false);
    }

    public final boolean c() {
        return this.f19587c != null;
    }

    public final boolean d() {
        return this.b != null;
    }

    public final void e(g0 g0Var) {
        e0 e0Var = this.b;
        if (e0Var != null) {
            e0Var.a(true);
        }
        ExecutorService executorService = this.f19586a;
        if (g0Var != null) {
            executorService.execute(new androidx.appcompat.app.y(g0Var, 16));
        }
        executorService.shutdown();
    }

    public final long f(f0 f0Var, d0 d0Var, int i2) {
        Looper looperMyLooper = Looper.myLooper();
        com.google.android.exoplayer2.util.c.j(looperMyLooper);
        this.f19587c = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        e0 e0Var = new e0(this, looperMyLooper, f0Var, d0Var, i2, jElapsedRealtime);
        com.google.android.exoplayer2.util.c.i(this.b == null);
        this.b = e0Var;
        e0Var.f19567e = null;
        this.f19586a.execute(e0Var);
        return jElapsedRealtime;
    }
}
