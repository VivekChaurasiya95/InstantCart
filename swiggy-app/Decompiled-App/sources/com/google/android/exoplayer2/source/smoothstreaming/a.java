package com.google.android.exoplayer2.source.smoothstreaming;

import androidx.appcompat.app.t0;
import androidx.camera.camera2.internal.l;
import androidx.compose.foundation.gestures.k0;
import com.caverock.androidsvg.n;
import com.google.android.exoplayer2.extractor.mp4.i;
import com.google.android.exoplayer2.extractor.mp4.q;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.chunk.d;
import com.google.android.exoplayer2.source.chunk.e;
import com.google.android.exoplayer2.source.chunk.h;
import com.google.android.exoplayer2.source.chunk.k;
import com.google.android.exoplayer2.trackselection.p;
import com.google.android.exoplayer2.upstream.c0;
import com.google.android.exoplayer2.upstream.i0;
import com.google.android.exoplayer2.upstream.j;
import com.google.android.exoplayer2.upstream.m;
import com.google.android.exoplayer2.upstream.w;
import com.google.android.exoplayer2.util.x;
import com.google.android.exoplayer2.v1;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i0 f18842a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d[] f18843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f18844d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p f18845e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.exoplayer2.source.smoothstreaming.manifest.c f18846f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f18847g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public BehindLiveWindowException f18848h;

    public a(i0 i0Var, com.google.android.exoplayer2.source.smoothstreaming.manifest.c cVar, int i2, p pVar, j jVar) {
        q[] qVarArr;
        this.f18842a = i0Var;
        this.f18846f = cVar;
        this.b = i2;
        this.f18845e = pVar;
        this.f18844d = jVar;
        com.google.android.exoplayer2.source.smoothstreaming.manifest.b bVar = cVar.f18885f[i2];
        this.f18843c = new d[pVar.length()];
        for (int i3 = 0; i3 < this.f18843c.length; i3++) {
            int iF = pVar.f(i3);
            o0 o0Var = bVar.f18877j[iF];
            if (o0Var.o != null) {
                com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar = cVar.f18884e;
                aVar.getClass();
                qVarArr = aVar.f18868c;
            } else {
                qVarArr = null;
            }
            q[] qVarArr2 = qVarArr;
            int i4 = bVar.f18869a;
            this.f18843c[i3] = new d(new i(3, null, new com.google.android.exoplayer2.extractor.mp4.p(iF, i4, bVar.f18870c, -9223372036854775807L, cVar.f18886g, o0Var, 0, qVarArr2, i4 == 2 ? 4 : 0, null, null), Collections.EMPTY_LIST, null), bVar.f18869a, o0Var);
        }
    }

    @Override // com.google.android.exoplayer2.source.chunk.h
    public final void a() throws BehindLiveWindowException {
        BehindLiveWindowException behindLiveWindowException = this.f18848h;
        if (behindLiveWindowException != null) {
            throw behindLiveWindowException;
        }
        this.f18842a.a();
    }

    @Override // com.google.android.exoplayer2.source.chunk.h
    public final long b(long j2, v1 v1Var) {
        com.google.android.exoplayer2.source.smoothstreaming.manifest.b bVar = this.f18846f.f18885f[this.b];
        int iE = x.e(bVar.o, j2, true);
        long[] jArr = bVar.o;
        long j3 = jArr[iE];
        return v1Var.a(j2, j3, (j3 >= j2 || iE >= bVar.f18878k - 1) ? j3 : jArr[iE + 1]);
    }

    @Override // com.google.android.exoplayer2.source.chunk.h
    public final boolean c(long j2, e eVar, List list) {
        if (this.f18848h != null) {
            return false;
        }
        return this.f18845e.d(j2, eVar, list);
    }

    @Override // com.google.android.exoplayer2.source.chunk.h
    public final void d(e eVar) {
    }

    @Override // com.google.android.exoplayer2.source.chunk.h
    public final boolean e(e eVar, boolean z, k0 k0Var, w wVar) {
        c0 c0VarR = in.swiggy.android.nux.loginlimit.h.r(this.f18845e);
        wVar.getClass();
        n nVarB = w.b(c0VarR, k0Var);
        if (!z || nVarB == null || nVarB.f15795a != 2) {
            return false;
        }
        p pVar = this.f18845e;
        return pVar.b(pVar.o(eVar.f18211d), nVarB.b);
    }

    @Override // com.google.android.exoplayer2.source.chunk.h
    public final int f(long j2, List list) {
        return (this.f18848h != null || this.f18845e.length() < 2) ? list.size() : this.f18845e.n(j2, list);
    }

    @Override // com.google.android.exoplayer2.source.chunk.h
    public final void g(long j2, long j3, List list, t0 t0Var) {
        List list2;
        int iA;
        long jB;
        p pVar;
        if (this.f18848h != null) {
            return;
        }
        com.google.android.exoplayer2.source.smoothstreaming.manifest.c cVar = this.f18846f;
        com.google.android.exoplayer2.source.smoothstreaming.manifest.b[] bVarArr = cVar.f18885f;
        int i2 = this.b;
        com.google.android.exoplayer2.source.smoothstreaming.manifest.b bVar = bVarArr[i2];
        int i3 = bVar.f18878k;
        long[] jArr = bVar.o;
        if (i3 == 0) {
            t0Var.f317a = !cVar.f18883d;
            return;
        }
        if (list.isEmpty()) {
            iA = x.e(jArr, j3, true);
            list2 = list;
        } else {
            list2 = list;
            iA = (int) (((k) l.h(1, list2)).a() - ((long) this.f18847g));
            if (iA < 0) {
                this.f18848h = new BehindLiveWindowException();
                return;
            }
        }
        int i4 = bVar.f18878k;
        com.google.android.exoplayer2.source.smoothstreaming.manifest.c cVar2 = this.f18846f;
        if (iA >= i4) {
            t0Var.f317a = !cVar2.f18883d;
            return;
        }
        long j4 = j3 - j2;
        if (cVar2.f18883d) {
            com.google.android.exoplayer2.source.smoothstreaming.manifest.b bVar2 = cVar2.f18885f[i2];
            int i5 = bVar2.f18878k - 1;
            jB = (bVar2.b(i5) + bVar2.o[i5]) - j2;
        } else {
            jB = -9223372036854775807L;
        }
        int length = this.f18845e.length();
        com.google.android.exoplayer2.source.chunk.l[] lVarArr = new com.google.android.exoplayer2.source.chunk.l[length];
        int i6 = 0;
        while (true) {
            pVar = this.f18845e;
            if (i6 >= length) {
                break;
            }
            pVar.f(i6);
            lVarArr[i6] = new com.google.android.exoplayer2.source.dash.j(bVar, iA);
            i6++;
        }
        pVar.p(j2, j4, jB, list2, lVarArr);
        long j5 = jArr[iA];
        long jB2 = bVar.b(iA) + j5;
        long j6 = list.isEmpty() ? j3 : -9223372036854775807L;
        int i7 = this.f18847g + iA;
        int iA2 = this.f18845e.a();
        d dVar = this.f18843c[iA2];
        int iF = this.f18845e.f(iA2);
        List list3 = bVar.n;
        o0[] o0VarArr = bVar.f18877j;
        com.google.android.exoplayer2.util.c.i(o0VarArr != null);
        com.google.android.exoplayer2.util.c.i(list3 != null);
        com.google.android.exoplayer2.util.c.i(iA < list3.size());
        String string = Integer.toString(o0VarArr[iF].f18085h);
        String string2 = ((Long) list3.get(iA)).toString();
        t0Var.b = new com.google.android.exoplayer2.source.chunk.i(this.f18844d, new m(com.google.android.exoplayer2.util.b.p(bVar.f18879l, bVar.f18880m.replace("{bitrate}", string).replace("{Bitrate}", string).replace("{start time}", string2).replace("{start_time}", string2))), this.f18845e.r(), this.f18845e.s(), this.f18845e.h(), j5, jB2, j6, -9223372036854775807L, i7, 1, j5, dVar);
    }

    @Override // com.google.android.exoplayer2.source.chunk.h
    public final void release() {
        for (d dVar : this.f18843c) {
            dVar.f18201a.release();
        }
    }
}
