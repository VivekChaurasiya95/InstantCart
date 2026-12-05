package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.util.Pair;
import com.google.android.exoplayer2.analytics.x;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.l1;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f18452a;
    public final com.google.android.exoplayer2.upstream.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.exoplayer2.upstream.j f18453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f18454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Uri[] f18455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o0[] f18456f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.exoplayer2.source.hls.playlist.c f18457g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final l1 f18458h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f18459i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final x f18461k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f18462l;
    public BehindLiveWindowException n;
    public Uri o;
    public boolean p;
    public com.google.android.exoplayer2.trackselection.p q;
    public boolean s;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final d f18460j = new d(0);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte[] f18463m = com.google.android.exoplayer2.util.x.f19763f;
    public long r = -9223372036854775807L;

    public i(j jVar, com.google.android.exoplayer2.source.hls.playlist.c cVar, Uri[] uriArr, o0[] o0VarArr, d dVar, com.google.android.exoplayer2.upstream.q qVar, d dVar2, List list, x xVar) {
        this.f18452a = jVar;
        this.f18457g = cVar;
        this.f18455e = uriArr;
        this.f18456f = o0VarArr;
        this.f18454d = dVar2;
        this.f18459i = list;
        this.f18461k = xVar;
        com.google.android.exoplayer2.upstream.j jVarCreateDataSource = ((com.google.android.exoplayer2.upstream.i) dVar.f18442a).createDataSource();
        this.b = jVarCreateDataSource;
        if (qVar != null) {
            jVarCreateDataSource.C(qVar);
        }
        this.f18453c = ((com.google.android.exoplayer2.upstream.i) dVar.f18442a).createDataSource();
        this.f18458h = new l1("", o0VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < uriArr.length; i2++) {
            if ((o0VarArr[i2].f18082e & 16384) == 0) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        l1 l1Var = this.f18458h;
        int[] iArrE = com.google.common.primitives.a.e(arrayList);
        g gVar = new g(l1Var, iArrE);
        gVar.f18448g = gVar.o(l1Var.f18630c[iArrE[0]]);
        this.q = gVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final com.google.android.exoplayer2.source.chunk.l[] a(k kVar, long j2) {
        List listM;
        i iVar = this;
        k kVar2 = kVar;
        int iA = kVar2 == null ? -1 : iVar.f18458h.a(kVar2.f18211d);
        int length = iVar.q.length();
        com.google.android.exoplayer2.source.chunk.l[] lVarArr = new com.google.android.exoplayer2.source.chunk.l[length];
        boolean z = false;
        int i2 = 0;
        while (i2 < length) {
            int iF = iVar.q.f(i2);
            Uri uri = iVar.f18455e[iF];
            com.google.android.exoplayer2.source.hls.playlist.c cVar = iVar.f18457g;
            if (cVar.c(uri)) {
                com.google.android.exoplayer2.source.hls.playlist.j jVarA = cVar.a(z, uri);
                jVarA.getClass();
                long j3 = jVarA.f18542h - cVar.n;
                Pair pairC = iVar.c(kVar2, iF != iA ? true : z, jVarA, j3, j2);
                long jLongValue = ((Long) pairC.first).longValue();
                int iIntValue = ((Integer) pairC.second).intValue();
                long j4 = jVarA.f18545k;
                ImmutableList immutableList = jVarA.s;
                ImmutableList immutableList2 = jVarA.r;
                int i3 = (int) (jLongValue - j4);
                if (i3 < 0 || immutableList2.size() < i3) {
                    listM = ImmutableList.m();
                } else {
                    ArrayList arrayList = new ArrayList();
                    if (i3 < immutableList2.size()) {
                        if (iIntValue != -1) {
                            com.google.android.exoplayer2.source.hls.playlist.g gVar = (com.google.android.exoplayer2.source.hls.playlist.g) immutableList2.get(i3);
                            if (iIntValue == 0) {
                                arrayList.add(gVar);
                            } else if (iIntValue < gVar.f18523m.size()) {
                                ImmutableList immutableList3 = gVar.f18523m;
                                arrayList.addAll(immutableList3.subList(iIntValue, immutableList3.size()));
                            }
                            i3++;
                        }
                        arrayList.addAll(immutableList2.subList(i3, immutableList2.size()));
                        iIntValue = 0;
                    }
                    if (jVarA.n != -9223372036854775807L) {
                        if (iIntValue == -1) {
                            iIntValue = 0;
                        }
                        if (iIntValue < immutableList.size()) {
                            arrayList.addAll(immutableList.subList(iIntValue, immutableList.size()));
                        }
                    }
                    listM = Collections.unmodifiableList(arrayList);
                }
                lVarArr[i2] = new f(j3, listM);
            } else {
                lVarArr[i2] = com.google.android.exoplayer2.source.chunk.l.a1;
            }
            i2++;
            iVar = this;
            kVar2 = kVar;
            z = false;
        }
        return lVarArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int b(k kVar) {
        int i2 = kVar.o;
        if (i2 == -1) {
            return 1;
        }
        com.google.android.exoplayer2.source.hls.playlist.j jVarA = this.f18457g.a(false, this.f18455e[this.f18458h.a(kVar.f18211d)]);
        jVarA.getClass();
        ImmutableList immutableList = jVarA.r;
        int i3 = (int) (kVar.f18237j - jVarA.f18545k);
        if (i3 < 0) {
            return 1;
        }
        ImmutableList immutableList2 = i3 < immutableList.size() ? ((com.google.android.exoplayer2.source.hls.playlist.g) immutableList.get(i3)).f18523m : jVarA.s;
        if (i2 >= immutableList2.size()) {
            return 2;
        }
        com.google.android.exoplayer2.source.hls.playlist.e eVar = (com.google.android.exoplayer2.source.hls.playlist.e) immutableList2.get(i2);
        if (eVar.f18519m) {
            return 0;
        }
        return com.google.android.exoplayer2.util.x.a(Uri.parse(com.google.android.exoplayer2.util.b.o(jVarA.f18565a, eVar.f18524a)), kVar.b.f19612a) ? 1 : 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pair c(k kVar, boolean z, com.google.android.exoplayer2.source.hls.playlist.j jVar, long j2, long j3) {
        boolean z2 = true;
        int i2 = -1;
        if (kVar != null) {
            long jA = kVar.f18237j;
            int i3 = kVar.o;
            if (!z) {
                if (!kVar.H) {
                    return new Pair(Long.valueOf(jA), Integer.valueOf(i3));
                }
                if (i3 == -1) {
                    jA = kVar.a();
                }
                return new Pair(Long.valueOf(jA), Integer.valueOf(i3 != -1 ? i3 + 1 : -1));
            }
        }
        long j4 = jVar.u;
        ImmutableList immutableList = jVar.s;
        long j5 = jVar.f18545k;
        ImmutableList immutableList2 = jVar.r;
        long j6 = j4 + j2;
        if (kVar != null && !this.p) {
            j3 = kVar.f18214g;
        }
        if (!jVar.o && j3 >= j6) {
            return new Pair(Long.valueOf(j5 + ((long) immutableList2.size())), -1);
        }
        long j7 = j3 - j2;
        Long lValueOf = Long.valueOf(j7);
        if (this.f18457g.f18517m && kVar != null) {
            z2 = false;
        }
        int iD = com.google.android.exoplayer2.util.x.d(immutableList2, lValueOf, z2);
        long j8 = ((long) iD) + j5;
        if (iD >= 0) {
            com.google.android.exoplayer2.source.hls.playlist.g gVar = (com.google.android.exoplayer2.source.hls.playlist.g) immutableList2.get(iD);
            ImmutableList immutableList3 = j7 < gVar.f18527e + gVar.f18525c ? gVar.f18523m : immutableList;
            for (int i4 = 0; i4 < immutableList3.size(); i4++) {
                com.google.android.exoplayer2.source.hls.playlist.e eVar = (com.google.android.exoplayer2.source.hls.playlist.e) immutableList3.get(i4);
                if (j7 < eVar.f18527e + eVar.f18525c) {
                    if (!eVar.f18518l) {
                        break;
                    }
                    j8 += immutableList3 == immutableList ? 1L : 0L;
                    i2 = i4;
                    break;
                }
            }
        }
        return new Pair(Long.valueOf(j8), Integer.valueOf(i2));
    }

    public final e d(Uri uri, int i2) {
        if (uri == null) {
            return null;
        }
        d dVar = this.f18460j;
        byte[] bArr = (byte[]) ((LinkedHashMap) dVar.f18442a).remove(uri);
        if (bArr != null) {
            return null;
        }
        com.google.android.exoplayer2.upstream.m mVar = new com.google.android.exoplayer2.upstream.m(uri, 0L, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        o0 o0Var = this.f18456f[i2];
        int iS = this.q.s();
        Object objH = this.q.h();
        byte[] bArr2 = this.f18463m;
        e eVar = new e(this.f18453c, mVar, 3, o0Var, iS, objH, -9223372036854775807L, -9223372036854775807L);
        if (bArr2 == null) {
            bArr2 = com.google.android.exoplayer2.util.x.f19763f;
        }
        eVar.f18443j = bArr2;
        return eVar;
    }
}
