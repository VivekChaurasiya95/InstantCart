package com.google.android.exoplayer2.source.chunk;

import com.google.android.exoplayer2.source.d1;
import com.google.android.exoplayer2.source.e1;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f18217a;
    public final d1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f18219d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f18220e;

    public f(g gVar, g gVar2, d1 d1Var, int i2) {
        this.f18220e = gVar;
        this.f18217a = gVar2;
        this.b = d1Var;
        this.f18218c = i2;
    }

    @Override // com.google.android.exoplayer2.source.e1
    public final void a() {
    }

    public final void b() {
        if (this.f18219d) {
            return;
        }
        g gVar = this.f18220e;
        com.android.volley.toolbox.d dVar = gVar.f18226g;
        int[] iArr = gVar.b;
        int i2 = this.f18218c;
        dVar.b(iArr[i2], gVar.f18222c[i2], 0, null, gVar.t);
        this.f18219d = true;
    }

    @Override // com.google.android.exoplayer2.source.e1
    public final boolean isReady() {
        g gVar = this.f18220e;
        return !gVar.x() && this.b.s(gVar.w);
    }

    @Override // com.google.android.exoplayer2.source.e1
    public final int l(long j2) {
        g gVar = this.f18220e;
        if (gVar.x()) {
            return 0;
        }
        boolean z = gVar.w;
        d1 d1Var = this.b;
        int iQ = d1Var.q(j2, z);
        a aVar = gVar.v;
        if (aVar != null) {
            iQ = Math.min(iQ, aVar.c(this.f18218c + 1) - d1Var.o());
        }
        d1Var.B(iQ);
        if (iQ > 0) {
            b();
        }
        return iQ;
    }

    @Override // com.google.android.exoplayer2.source.e1
    public final int q(in.swiggy.android.widget.compact.item.compose.factory.j jVar, com.google.android.exoplayer2.decoder.e eVar, int i2) {
        g gVar = this.f18220e;
        if (gVar.x()) {
            return -3;
        }
        a aVar = gVar.v;
        d1 d1Var = this.b;
        if (aVar != null && aVar.c(this.f18218c + 1) <= d1Var.o()) {
            return -3;
        }
        b();
        return d1Var.x(jVar, eVar, i2, gVar.w);
    }
}
