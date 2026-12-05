package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class v implements com.bumptech.glide.util.pool.b {
    public static final com.google.android.material.shape.e w = new com.google.android.material.shape.e(11);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f15291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.core.util.c f15292d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q f15294f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.bumptech.glide.load.engine.executor.e f15295g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.bumptech.glide.load.engine.executor.e f15296h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.bumptech.glide.load.engine.executor.e f15297i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public w f15299k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f15300l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f15301m;
    public boolean n;
    public c0 o;
    public DataSource p;
    public boolean q;
    public GlideException r;
    public boolean s;
    public x t;
    public l u;
    public volatile boolean v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f15290a = new u(new ArrayList(2));
    public final com.bumptech.glide.util.pool.e b = new com.bumptech.glide.util.pool.e();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AtomicInteger f15298j = new AtomicInteger();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.material.shape.e f15293e = w;

    public v(com.bumptech.glide.load.engine.executor.e eVar, com.bumptech.glide.load.engine.executor.e eVar2, com.bumptech.glide.load.engine.executor.e eVar3, com.bumptech.glide.load.engine.executor.e eVar4, q qVar, q qVar2, androidx.work.impl.model.z zVar) {
        this.f15295g = eVar;
        this.f15296h = eVar2;
        this.f15297i = eVar4;
        this.f15294f = qVar;
        this.f15291c = qVar2;
        this.f15292d = zVar;
    }

    public final synchronized void a(com.bumptech.glide.request.h hVar, Executor executor) {
        try {
            this.b.a();
            this.f15290a.f15289a.add(new t(hVar, executor));
            if (this.q) {
                d(1);
                executor.execute(new s(this, hVar));
            } else if (this.s) {
                d(1);
                executor.execute(new r(this, hVar));
            } else {
                com.bumptech.glide.e.f(!this.v, "Cannot add callbacks to a cancelled EngineJob");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bumptech.glide.util.pool.b
    public final com.bumptech.glide.util.pool.e b() {
        return this.b;
    }

    public final void c() {
        x xVar;
        synchronized (this) {
            try {
                this.b.a();
                com.bumptech.glide.e.f(e(), "Not yet complete!");
                int iDecrementAndGet = this.f15298j.decrementAndGet();
                com.bumptech.glide.e.f(iDecrementAndGet >= 0, "Can't decrement below 0");
                if (iDecrementAndGet == 0) {
                    xVar = this.t;
                    f();
                } else {
                    xVar = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (xVar != null) {
            xVar.e();
        }
    }

    public final synchronized void d(int i2) {
        x xVar;
        com.bumptech.glide.e.f(e(), "Not yet complete!");
        if (this.f15298j.getAndAdd(i2) == 0 && (xVar = this.t) != null) {
            xVar.b();
        }
    }

    public final boolean e() {
        return this.s || this.q || this.v;
    }

    public final synchronized void f() {
        boolean zA;
        if (this.f15299k == null) {
            throw new IllegalArgumentException();
        }
        this.f15290a.f15289a.clear();
        this.f15299k = null;
        this.t = null;
        this.o = null;
        this.s = false;
        this.v = false;
        this.q = false;
        l lVar = this.u;
        k kVar = lVar.f15262g;
        synchronized (kVar) {
            kVar.f15255a = true;
            zA = kVar.a();
        }
        if (zA) {
            lVar.k();
        }
        this.u = null;
        this.r = null;
        this.p = null;
        this.f15292d.a(this);
    }

    public final synchronized void g(com.bumptech.glide.request.h hVar) {
        try {
            this.b.a();
            this.f15290a.f15289a.remove(new t(hVar, com.bumptech.glide.util.f.b));
            if (this.f15290a.f15289a.isEmpty()) {
                if (!e()) {
                    this.v = true;
                    l lVar = this.u;
                    lVar.E = true;
                    h hVar2 = lVar.C;
                    if (hVar2 != null) {
                        hVar2.cancel();
                    }
                    q qVar = this.f15294f;
                    w wVar = this.f15299k;
                    synchronized (qVar) {
                        h0 h0Var = qVar.f15280a;
                        h0Var.getClass();
                        HashMap map = (HashMap) (this.n ? h0Var.b : h0Var.f15234a);
                        if (this == map.get(wVar)) {
                            map.remove(wVar);
                        }
                    }
                }
                if (this.q || this.s) {
                    if (this.f15298j.get() == 0) {
                        f();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
