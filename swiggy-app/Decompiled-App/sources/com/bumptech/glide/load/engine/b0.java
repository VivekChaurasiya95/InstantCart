package com.bumptech.glide.load.engine;

/* JADX INFO: loaded from: classes.dex */
public final class b0 implements c0, com.bumptech.glide.util.pool.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final androidx.work.impl.model.z f15148e = com.bumptech.glide.util.pool.d.a(20, new com.moengage.pushbase.a(11));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.bumptech.glide.util.pool.e f15149a = new com.bumptech.glide.util.pool.e();
    public c0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f15150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f15151d;

    @Override // com.bumptech.glide.load.engine.c0
    public final int a() {
        return this.b.a();
    }

    @Override // com.bumptech.glide.util.pool.b
    public final com.bumptech.glide.util.pool.e b() {
        return this.f15149a;
    }

    @Override // com.bumptech.glide.load.engine.c0
    public final synchronized void c() {
        this.f15149a.a();
        this.f15151d = true;
        if (!this.f15150c) {
            this.b.c();
            this.b = null;
            f15148e.a(this);
        }
    }

    @Override // com.bumptech.glide.load.engine.c0
    public final Class d() {
        return this.b.d();
    }

    public final synchronized void e() {
        this.f15149a.a();
        if (!this.f15150c) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f15150c = false;
        if (this.f15151d) {
            c();
        }
    }

    @Override // com.bumptech.glide.load.engine.c0
    public final Object get() {
        return this.b.get();
    }
}
