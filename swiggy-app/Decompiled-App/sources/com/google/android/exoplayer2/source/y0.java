package com.google.android.exoplayer2.source;

/* JADX INFO: loaded from: classes3.dex */
public final class y0 implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.exoplayer2.upstream.i f18961a;
    public final androidx.camera.core.b0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.bumptech.glide.load.data.h f18962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.exoplayer2.upstream.w f18963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f18964e;

    public y0(com.google.android.exoplayer2.upstream.i iVar, com.google.android.exoplayer2.extractor.h hVar) {
        androidx.camera.core.b0 b0Var = new androidx.camera.core.b0(hVar, 25);
        com.bumptech.glide.load.data.h hVar2 = new com.bumptech.glide.load.data.h();
        com.google.android.exoplayer2.upstream.w wVar = new com.google.android.exoplayer2.upstream.w();
        this.f18961a = iVar;
        this.b = b0Var;
        this.f18962c = hVar2;
        this.f18963d = wVar;
        this.f18964e = 1048576;
    }

    @Override // com.google.android.exoplayer2.source.g0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final z0 a(com.google.android.exoplayer2.x0 x0Var) {
        x0Var.b.getClass();
        Object obj = x0Var.b.f19776f;
        return new z0(x0Var, this.f18961a, this.b, this.f18962c.b(x0Var), this.f18963d, this.f18964e);
    }
}
