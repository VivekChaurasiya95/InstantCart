package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import android.os.Handler;
import androidx.compose.foundation.gestures.k0;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.source.d1;
import com.google.android.exoplayer2.source.e1;
import com.google.android.exoplayer2.source.l1;
import com.google.android.exoplayer2.source.m1;
import com.google.android.exoplayer2.v1;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import javax.net.SocketFactory;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements com.google.android.exoplayer2.source.e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.exoplayer2.upstream.n f18777a;
    public final Handler b = com.google.android.exoplayer2.util.x.l(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f.b f18778c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m f18779d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f18780e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f18781f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i.c f18782g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f18783h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.google.android.exoplayer2.source.d0 f18784i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ImmutableList f18785j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public IOException f18786k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public RtspMediaSource$RtspPlaybackException f18787l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f18788m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public int u;
    public boolean v;

    public r(com.google.android.exoplayer2.upstream.n nVar, com.moengage.core.internal.utils.a aVar, Uri uri, i.c cVar, String str, SocketFactory socketFactory) {
        this.f18777a = nVar;
        this.f18783h = aVar;
        this.f18782g = cVar;
        f.b bVar = new f.b(this);
        this.f18778c = bVar;
        this.f18779d = new m(bVar, bVar, str, uri, socketFactory);
        this.f18780e = new ArrayList();
        this.f18781f = new ArrayList();
        this.n = -9223372036854775807L;
        this.f18788m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(r rVar) {
        ArrayList arrayList = rVar.f18780e;
        if (rVar.r || rVar.s) {
            return;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (((q) arrayList.get(i3)).f18773c.r() == null) {
                return;
            }
        }
        rVar.s = true;
        ImmutableList immutableListJ = ImmutableList.j(arrayList);
        Object[] objArrCopyOf = new Object[4];
        int i4 = 0;
        while (i2 < immutableListJ.size()) {
            d1 d1Var = ((q) immutableListJ.get(i2)).f18773c;
            String string = Integer.toString(i2);
            o0 o0VarR = d1Var.r();
            o0VarR.getClass();
            l1 l1Var = new l1(string, o0VarR);
            int i5 = i4 + 1;
            if (objArrCopyOf.length < i5) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, in.swiggy.android.network.interceptors.v.l(objArrCopyOf.length, i5));
            }
            objArrCopyOf[i4] = l1Var;
            i2++;
            i4 = i5;
        }
        rVar.f18785j = ImmutableList.i(i4, objArrCopyOf);
        com.google.android.exoplayer2.source.d0 d0Var = rVar.f18784i;
        d0Var.getClass();
        d0Var.l(rVar);
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final long b(long j2, v1 v1Var) {
        return j2;
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final long c() {
        return s();
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final long d(long j2) {
        if (s() == 0 && !this.v) {
            this.o = j2;
            return j2;
        }
        o(j2);
        this.f18788m = j2;
        if (f()) {
            m mVar = this.f18779d;
            int i2 = mVar.n;
            if (i2 != 1) {
                if (i2 != 2) {
                    kotlinx.io.a.z();
                    return 0L;
                }
                this.n = j2;
                mVar.q(j2);
                return j2;
            }
        } else {
            ArrayList arrayList = this.f18780e;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (!((q) arrayList.get(i3)).f18773c.A(j2, false)) {
                    this.n = j2;
                    this.f18779d.q(j2);
                    for (int i4 = 0; i4 < this.f18780e.size(); i4++) {
                        q qVar = (q) this.f18780e.get(i4);
                        if (!qVar.f18774d) {
                            g gVar = qVar.f18772a.b.f18721g;
                            gVar.getClass();
                            synchronized (gVar.f18728e) {
                                gVar.f18734k = true;
                            }
                            qVar.f18773c.z(false);
                            qVar.f18773c.t = j2;
                        }
                    }
                    break;
                }
            }
        }
        return j2;
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final boolean e() {
        return !this.p;
    }

    public final boolean f() {
        return this.n != -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final long g() {
        if (!this.q) {
            return -9223372036854775807L;
        }
        this.q = false;
        return 0L;
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final void h(com.google.android.exoplayer2.source.d0 d0Var, long j2) {
        m mVar = this.f18779d;
        this.f18784i = d0Var;
        try {
            mVar.getClass();
            try {
                mVar.f18762i.a(mVar.k(mVar.f18761h));
                androidx.compose.foundation.lazy.staggeredgrid.j jVar = mVar.f18760g;
                Uri uri = mVar.f18761h;
                String str = mVar.f18764k;
                jVar.getClass();
                jVar.K(jVar.x(4, str, ImmutableMap.k(), uri));
            } catch (IOException e2) {
                com.google.android.exoplayer2.util.x.g(mVar.f18762i);
                throw e2;
            }
        } catch (IOException e3) {
            this.f18786k = e3;
            com.google.android.exoplayer2.util.x.g(mVar);
        }
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final long i(com.google.android.exoplayer2.trackselection.p[] pVarArr, boolean[] zArr, e1[] e1VarArr, boolean[] zArr2, long j2) {
        ArrayList arrayList;
        for (int i2 = 0; i2 < pVarArr.length; i2++) {
            if (e1VarArr[i2] != null && (pVarArr[i2] == null || !zArr[i2])) {
                e1VarArr[i2] = null;
            }
        }
        ArrayList arrayList2 = this.f18781f;
        arrayList2.clear();
        int i3 = 0;
        while (true) {
            int length = pVarArr.length;
            arrayList = this.f18780e;
            if (i3 >= length) {
                break;
            }
            com.google.android.exoplayer2.trackselection.p pVar = pVarArr[i3];
            if (pVar != null) {
                l1 l1VarK = pVar.k();
                ImmutableList immutableList = this.f18785j;
                immutableList.getClass();
                int iIndexOf = immutableList.indexOf(l1VarK);
                q qVar = (q) arrayList.get(iIndexOf);
                qVar.getClass();
                arrayList2.add(qVar.f18772a);
                if (this.f18785j.contains(l1VarK) && e1VarArr[i3] == null) {
                    e1VarArr[i3] = new k0(this, iIndexOf, 6);
                    zArr2[i3] = true;
                }
            }
            i3++;
        }
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            q qVar2 = (q) arrayList.get(i4);
            if (!arrayList2.contains(qVar2.f18772a)) {
                qVar2.a();
            }
        }
        this.t = true;
        j();
        return j2;
    }

    public final void j() {
        ArrayList arrayList;
        boolean z = true;
        int i2 = 0;
        while (true) {
            arrayList = this.f18781f;
            if (i2 >= arrayList.size()) {
                break;
            }
            z &= ((p) arrayList.get(i2)).f18770c != null;
            i2++;
        }
        if (z && this.t) {
            m mVar = this.f18779d;
            mVar.f18758e.addAll(arrayList);
            mVar.e();
        }
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final void k() throws IOException {
        IOException iOException = this.f18786k;
        if (iOException != null) {
            throw iOException;
        }
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final void o(long j2) throws Throwable {
        if (f()) {
            return;
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f18780e;
            if (i2 >= arrayList.size()) {
                return;
            }
            q qVar = (q) arrayList.get(i2);
            if (!qVar.f18774d) {
                qVar.f18773c.g(j2, true);
            }
            i2++;
        }
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final boolean p(long j2) {
        return !this.p;
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final m1 r() {
        com.google.android.exoplayer2.util.c.i(this.s);
        ImmutableList immutableList = this.f18785j;
        immutableList.getClass();
        return new m1((l1[]) immutableList.toArray(new l1[0]));
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final long s() {
        if (!this.p) {
            ArrayList arrayList = this.f18780e;
            if (!arrayList.isEmpty()) {
                long j2 = this.f18788m;
                if (j2 != -9223372036854775807L) {
                    return j2;
                }
                boolean z = true;
                long jMin = Long.MAX_VALUE;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    q qVar = (q) arrayList.get(i2);
                    if (!qVar.f18774d) {
                        jMin = Math.min(jMin, qVar.f18773c.m());
                        z = false;
                    }
                }
                if (z || jMin == Long.MIN_VALUE) {
                    return 0L;
                }
                return jMin;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final void w(long j2) {
    }
}
