package com.bumptech.glide.load.engine;

/* JADX INFO: loaded from: classes.dex */
public final class x implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f15310a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c0 f15311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f15312d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.bumptech.glide.load.d f15313e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f15314f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f15315g;

    public x(c0 c0Var, boolean z, boolean z2, com.bumptech.glide.load.d dVar, q qVar) {
        com.bumptech.glide.e.h(c0Var, "Argument must not be null");
        this.f15311c = c0Var;
        this.f15310a = z;
        this.b = z2;
        this.f15313e = dVar;
        com.bumptech.glide.e.h(qVar, "Argument must not be null");
        this.f15312d = qVar;
    }

    @Override // com.bumptech.glide.load.engine.c0
    public final int a() {
        return this.f15311c.a();
    }

    public final synchronized void b() {
        if (this.f15315g) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f15314f++;
    }

    @Override // com.bumptech.glide.load.engine.c0
    public final synchronized void c() {
        if (this.f15314f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.f15315g) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.f15315g = true;
        if (this.b) {
            this.f15311c.c();
        }
    }

    @Override // com.bumptech.glide.load.engine.c0
    public final Class d() {
        return this.f15311c.d();
    }

    public final void e() {
        boolean z;
        synchronized (this) {
            int i2 = this.f15314f;
            if (i2 <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z = true;
            int i3 = i2 - 1;
            this.f15314f = i3;
            if (i3 != 0) {
                z = false;
            }
        }
        if (z) {
            this.f15312d.e(this.f15313e, this);
        }
    }

    @Override // com.bumptech.glide.load.engine.c0
    public final Object get() {
        return this.f15311c.get();
    }

    public final synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f15310a + ", listener=" + this.f15312d + ", key=" + this.f15313e + ", acquired=" + this.f15314f + ", isRecycled=" + this.f15315g + ", resource=" + this.f15311c + '}';
    }
}
