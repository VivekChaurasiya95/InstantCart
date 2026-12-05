package com.google.android.material.shape;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends e {
    public final f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f22325c;

    public j(f fVar, float f2) {
        super(0);
        this.b = fVar;
        this.f22325c = f2;
    }

    @Override // com.google.android.material.shape.e
    public final boolean o() {
        return true;
    }

    @Override // com.google.android.material.shape.e
    public final void p(float f2, float f3, float f4, y yVar) {
        this.b.p(f2, f3 - this.f22325c, f4, yVar);
    }
}
