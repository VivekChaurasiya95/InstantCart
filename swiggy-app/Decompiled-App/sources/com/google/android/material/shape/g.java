package com.google.android.material.shape;

/* JADX INFO: loaded from: classes.dex */
public final class g implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f22300a;

    public g(float f2) {
        this.f22300a = f2;
    }

    @Override // com.google.android.material.shape.n
    public final c a(c cVar) {
        return cVar instanceof k ? cVar : new b(this.f22300a, cVar);
    }
}
