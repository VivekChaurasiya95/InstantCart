package com.google.android.gms.common.api.internal;

/* JADX INFO: loaded from: classes4.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f20661a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f20662c;

    public q(o oVar, boolean z, int i2) {
        this.f20661a = oVar;
        this.b = z;
        this.f20662c = i2;
    }

    public final m a() {
        return this.f20661a.b();
    }

    public abstract void b(com.google.android.gms.common.api.b bVar, com.google.android.gms.tasks.i iVar);

    public final int c() {
        return this.f20662c;
    }
}
