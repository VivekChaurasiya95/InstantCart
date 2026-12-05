package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import com.google.android.exoplayer2.c2;
import com.google.android.exoplayer2.m0;
import com.google.android.exoplayer2.source.h0;
import com.google.android.exoplayer2.source.k1;
import com.google.android.exoplayer2.v0;
import com.google.android.exoplayer2.x0;
import java.util.ArrayList;
import javax.net.SocketFactory;

/* JADX INFO: loaded from: classes3.dex */
public final class s extends com.google.android.exoplayer2.source.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final x0 f18803h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.moengage.core.internal.utils.a f18804i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f18805j = "ExoPlayerLib/2.17.0";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Uri f18806k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final SocketFactory f18807l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f18808m;
    public boolean n;
    public boolean o;
    public boolean p;

    static {
        m0.a("goog.exo.rtsp");
    }

    public s(x0 x0Var, com.moengage.core.internal.utils.a aVar, SocketFactory socketFactory) {
        this.f18803h = x0Var;
        this.f18804i = aVar;
        v0 v0Var = x0Var.b;
        v0Var.getClass();
        this.f18806k = v0Var.f19772a;
        this.f18807l = socketFactory;
        this.f18808m = -9223372036854775807L;
        this.p = true;
    }

    @Override // com.google.android.exoplayer2.source.j0
    public final x0 a() {
        return this.f18803h;
    }

    @Override // com.google.android.exoplayer2.source.j0
    public final void b(com.google.android.exoplayer2.source.e0 e0Var) {
        r rVar = (r) e0Var;
        ArrayList arrayList = rVar.f18780e;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            q qVar = (q) arrayList.get(i2);
            if (!qVar.f18775e) {
                qVar.b.e(null);
                qVar.f18773c.y();
                qVar.f18775e = true;
            }
        }
        com.google.android.exoplayer2.util.x.g(rVar.f18779d);
        rVar.r = true;
    }

    @Override // com.google.android.exoplayer2.source.j0
    public final com.google.android.exoplayer2.source.e0 c(h0 h0Var, com.google.android.exoplayer2.upstream.n nVar, long j2) {
        return new r(nVar, this.f18804i, this.f18806k, new i.c(this, 29), this.f18805j, this.f18807l);
    }

    @Override // com.google.android.exoplayer2.source.j0
    public final void d() {
    }

    @Override // com.google.android.exoplayer2.source.a
    public final void o(com.google.android.exoplayer2.upstream.q qVar) {
        v();
    }

    @Override // com.google.android.exoplayer2.source.a
    public final void r() {
    }

    public final void v() {
        c2 k1Var = new k1(this.f18808m, this.n, this.o, this.f18803h);
        if (this.p) {
            k1Var = new com.google.android.exoplayer2.source.v(k1Var, 2);
        }
        p(k1Var);
    }
}
