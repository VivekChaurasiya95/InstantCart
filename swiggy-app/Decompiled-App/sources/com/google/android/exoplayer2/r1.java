package com.google.android.exoplayer2;

import android.os.Looper;
import android.os.SystemClock;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes3.dex */
public final class r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q1 f18123a;
    public final p1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.exoplayer2.util.t f18124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c2 f18125d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f18126e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f18127f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Looper f18128g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f18129h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f18130i = -9223372036854775807L;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f18131j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f18132k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f18133l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f18134m;

    public r1(p1 p1Var, q1 q1Var, c2 c2Var, int i2, com.google.android.exoplayer2.util.t tVar, Looper looper) {
        this.b = p1Var;
        this.f18123a = q1Var;
        this.f18125d = c2Var;
        this.f18128g = looper;
        this.f18124c = tVar;
        this.f18129h = i2;
    }

    public final synchronized void a(long j2) {
        boolean z;
        com.google.android.exoplayer2.util.c.i(this.f18131j);
        com.google.android.exoplayer2.util.c.i(this.f18128g.getThread() != Thread.currentThread());
        this.f18124c.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() + j2;
        while (true) {
            z = this.f18133l;
            if (z || j2 <= 0) {
                break;
            }
            this.f18124c.getClass();
            wait(j2);
            this.f18124c.getClass();
            j2 = jElapsedRealtime - SystemClock.elapsedRealtime();
        }
        if (!z) {
            throw new TimeoutException("Message delivery timed out.");
        }
    }

    public final synchronized void b(boolean z) {
        this.f18132k = z | this.f18132k;
        this.f18133l = true;
        notifyAll();
    }

    public final void c() {
        com.google.android.exoplayer2.util.c.i(!this.f18131j);
        this.f18131j = true;
        l0 l0Var = (l0) this.b;
        synchronized (l0Var) {
            if (!l0Var.y && l0Var.f17890i.isAlive()) {
                l0Var.f17889h.a(14, this).b();
                return;
            }
            LogInstrumentation.w("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            b(false);
        }
    }
}
