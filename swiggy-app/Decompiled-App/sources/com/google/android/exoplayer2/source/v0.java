package com.google.android.exoplayer2.source;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class v0 implements e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18934a;
    public final /* synthetic */ x0 b;

    public v0(x0 x0Var, int i2) {
        this.b = x0Var;
        this.f18934a = i2;
    }

    @Override // com.google.android.exoplayer2.source.e1
    public final void a() throws IOException {
        int i2 = this.f18934a;
        x0 x0Var = this.b;
        x0Var.s[i2].u();
        com.google.android.exoplayer2.upstream.h0 h0Var = x0Var.f18952k;
        int iC = x0Var.f18945d.c(x0Var.B);
        IOException iOException = h0Var.f19587c;
        if (iOException != null) {
            throw iOException;
        }
        com.google.android.exoplayer2.upstream.e0 e0Var = h0Var.b;
        if (e0Var != null) {
            if (iC == Integer.MIN_VALUE) {
                iC = e0Var.f19564a;
            }
            IOException iOException2 = e0Var.f19567e;
            if (iOException2 != null && e0Var.f19568f > iC) {
                throw iOException2;
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.e1
    public final boolean isReady() {
        x0 x0Var = this.b;
        return !x0Var.E() && x0Var.s[this.f18934a].s(x0Var.K);
    }

    @Override // com.google.android.exoplayer2.source.e1
    public final int l(long j2) {
        x0 x0Var = this.b;
        if (x0Var.E()) {
            return 0;
        }
        int i2 = this.f18934a;
        x0Var.A(i2);
        d1 d1Var = x0Var.s[i2];
        int iQ = d1Var.q(j2, x0Var.K);
        d1Var.B(iQ);
        if (iQ == 0) {
            x0Var.B(i2);
        }
        return iQ;
    }

    @Override // com.google.android.exoplayer2.source.e1
    public final int q(in.swiggy.android.widget.compact.item.compose.factory.j jVar, com.google.android.exoplayer2.decoder.e eVar, int i2) {
        x0 x0Var = this.b;
        if (x0Var.E()) {
            return -3;
        }
        int i3 = this.f18934a;
        x0Var.A(i3);
        int iX = x0Var.s[i3].x(jVar, eVar, i2, x0Var.K);
        if (iX == -3) {
            x0Var.B(i3);
        }
        return iX;
    }
}
