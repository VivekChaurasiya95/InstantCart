package com.google.android.exoplayer2.source;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e1 f18172a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f18173c;

    public b(c cVar, e1 e1Var) {
        this.f18173c = cVar;
        this.f18172a = e1Var;
    }

    @Override // com.google.android.exoplayer2.source.e1
    public final void a() {
        this.f18172a.a();
    }

    @Override // com.google.android.exoplayer2.source.e1
    public final boolean isReady() {
        return !this.f18173c.a() && this.f18172a.isReady();
    }

    @Override // com.google.android.exoplayer2.source.e1
    public final int l(long j2) {
        if (this.f18173c.a()) {
            return -3;
        }
        return this.f18172a.l(j2);
    }

    @Override // com.google.android.exoplayer2.source.e1
    public final int q(in.swiggy.android.widget.compact.item.compose.factory.j jVar, com.google.android.exoplayer2.decoder.e eVar, int i2) {
        c cVar = this.f18173c;
        if (cVar.a()) {
            return -3;
        }
        if (this.b) {
            eVar.b = 4;
            return -4;
        }
        int iQ = this.f18172a.q(jVar, eVar, i2);
        if (iQ != -5) {
            long j2 = cVar.f18182f;
            if (j2 == Long.MIN_VALUE || ((iQ != -4 || eVar.f17158f < j2) && !(iQ == -3 && cVar.s() == Long.MIN_VALUE && !eVar.f17157e))) {
                return iQ;
            }
            eVar.e();
            eVar.b = 4;
            this.b = true;
            return -4;
        }
        com.google.android.exoplayer2.o0 o0Var = (com.google.android.exoplayer2.o0) jVar.f69688c;
        o0Var.getClass();
        int i3 = o0Var.C;
        int i4 = o0Var.B;
        if (i4 == 0 && i3 == 0) {
            return -5;
        }
        if (cVar.f18181e != 0) {
            i4 = 0;
        }
        if (cVar.f18182f != Long.MIN_VALUE) {
            i3 = 0;
        }
        com.google.android.exoplayer2.n0 n0VarA = o0Var.a();
        n0VarA.A = i4;
        n0VarA.B = i3;
        jVar.f69688c = new com.google.android.exoplayer2.o0(n0VarA);
        return -5;
    }
}
