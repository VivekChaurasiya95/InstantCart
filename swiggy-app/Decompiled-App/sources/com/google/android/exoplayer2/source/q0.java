package com.google.android.exoplayer2.source;

/* JADX INFO: loaded from: classes3.dex */
public final class q0 implements e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e1 f18656a;
    public final long b;

    public q0(e1 e1Var, long j2) {
        this.f18656a = e1Var;
        this.b = j2;
    }

    @Override // com.google.android.exoplayer2.source.e1
    public final void a() {
        this.f18656a.a();
    }

    @Override // com.google.android.exoplayer2.source.e1
    public final boolean isReady() {
        return this.f18656a.isReady();
    }

    @Override // com.google.android.exoplayer2.source.e1
    public final int l(long j2) {
        return this.f18656a.l(j2 - this.b);
    }

    @Override // com.google.android.exoplayer2.source.e1
    public final int q(in.swiggy.android.widget.compact.item.compose.factory.j jVar, com.google.android.exoplayer2.decoder.e eVar, int i2) {
        int iQ = this.f18656a.q(jVar, eVar, i2);
        if (iQ == -4) {
            eVar.f17158f = Math.max(0L, eVar.f17158f + this.b);
        }
        return iQ;
    }
}
