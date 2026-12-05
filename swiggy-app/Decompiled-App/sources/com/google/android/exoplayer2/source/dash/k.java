package com.google.android.exoplayer2.source.dash;

import android.os.SystemClock;
import androidx.appcompat.app.t0;
import androidx.compose.foundation.gestures.k0;
import androidx.compose.foundation.gestures.n1;
import com.google.android.exoplayer2.extractor.s;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.trackselection.p;
import com.google.android.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException;
import com.google.android.exoplayer2.upstream.c0;
import com.google.android.exoplayer2.upstream.i0;
import com.google.android.exoplayer2.upstream.w;
import com.google.android.exoplayer2.util.x;
import com.google.android.exoplayer2.v1;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements com.google.android.exoplayer2.source.chunk.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i0 f18303a;
    public final androidx.appcompat.view.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f18304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f18305d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.exoplayer2.upstream.j f18306e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f18307f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final n f18308g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i[] f18309h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p f18310i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.google.android.exoplayer2.source.dash.manifest.c f18311j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f18312k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public BehindLiveWindowException f18313l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f18314m;

    /* JADX WARN: Multi-variable type inference failed */
    public k(i0 i0Var, com.google.android.exoplayer2.source.dash.manifest.c cVar, androidx.appcompat.view.f fVar, int i2, int[] iArr, p pVar, int i3, com.google.android.exoplayer2.upstream.j jVar, long j2, boolean z, ArrayList arrayList, n nVar) {
        o0 o0Var;
        i[] iVarArr;
        com.google.android.exoplayer2.extractor.j iVar;
        com.google.android.exoplayer2.source.chunk.d dVar;
        this.f18303a = i0Var;
        this.f18311j = cVar;
        this.b = fVar;
        this.f18304c = iArr;
        this.f18310i = pVar;
        this.f18305d = i3;
        this.f18306e = jVar;
        this.f18312k = i2;
        this.f18307f = j2;
        n nVar2 = nVar;
        this.f18308g = nVar2;
        long jD = cVar.d(i2);
        ArrayList arrayListH = h();
        this.f18309h = new i[pVar.length()];
        int i4 = 0;
        int i5 = 0;
        while (i5 < this.f18309h.length) {
            com.google.android.exoplayer2.source.dash.manifest.m mVar = (com.google.android.exoplayer2.source.dash.manifest.m) arrayListH.get(pVar.f(i5));
            com.google.android.exoplayer2.source.dash.manifest.b bVarZ = fVar.Z(mVar.b);
            i[] iVarArr2 = this.f18309h;
            com.google.android.exoplayer2.source.dash.manifest.b bVar = bVarZ == null ? (com.google.android.exoplayer2.source.dash.manifest.b) mVar.b.get(i4) : bVarZ;
            o0 o0Var2 = mVar.f18372a;
            String str = o0Var2.f18088k;
            if (com.google.android.exoplayer2.util.m.k(str)) {
                if ("application/x-rawcc".equals(str)) {
                    iVar = new com.google.android.exoplayer2.extractor.rawcc.a(o0Var2);
                    o0Var = o0Var2;
                    iVarArr = iVarArr2;
                } else {
                    dVar = null;
                    iVarArr = iVarArr2;
                }
                long j3 = jD;
                iVarArr[i5] = new i(j3, mVar, bVar, dVar, 0L, mVar.c());
                i5++;
                nVar2 = nVar;
                jD = j3;
                i4 = 0;
            } else if (str != null && (str.startsWith("video/webm") || str.startsWith("audio/webm") || str.startsWith("application/webm") || str.startsWith("video/x-matroska") || str.startsWith("audio/x-matroska") || str.startsWith("application/x-matroska"))) {
                o0Var = o0Var2;
                iVarArr = iVarArr2;
                iVar = new com.google.android.exoplayer2.extractor.mkv.d(1);
            } else {
                int i6 = z ? 4 : i4;
                o0Var = o0Var2;
                iVarArr = iVarArr2;
                iVar = new com.google.android.exoplayer2.extractor.mp4.i(i6, null, null, arrayList, nVar2);
            }
            dVar = new com.google.android.exoplayer2.source.chunk.d(iVar, i3, o0Var);
            long j4 = jD;
            iVarArr[i5] = new i(j4, mVar, bVar, dVar, 0L, mVar.c());
            i5++;
            nVar2 = nVar;
            jD = j4;
            i4 = 0;
        }
    }

    @Override // com.google.android.exoplayer2.source.chunk.h
    public final void a() throws BehindLiveWindowException {
        BehindLiveWindowException behindLiveWindowException = this.f18313l;
        if (behindLiveWindowException != null) {
            throw behindLiveWindowException;
        }
        this.f18303a.a();
    }

    @Override // com.google.android.exoplayer2.source.chunk.h
    public final long b(long j2, v1 v1Var) {
        for (i iVar : this.f18309h) {
            g gVar = (g) iVar.f18300g;
            g gVar2 = (g) iVar.f18300g;
            long j3 = iVar.f18296c;
            long j4 = iVar.b;
            if (gVar != null) {
                long j5 = gVar.j(j2, j4) + j3;
                long jD = iVar.d(j5);
                long jO = gVar2.o(j4);
                return v1Var.a(j2, jD, (jD >= j2 || (jO != -1 && j5 >= ((gVar2.A() + j3) + jO) - 1)) ? jD : iVar.d(j5 + 1));
            }
        }
        return j2;
    }

    @Override // com.google.android.exoplayer2.source.chunk.h
    public final boolean c(long j2, com.google.android.exoplayer2.source.chunk.e eVar, List list) {
        if (this.f18313l != null) {
            return false;
        }
        return this.f18310i.d(j2, eVar, list);
    }

    @Override // com.google.android.exoplayer2.source.chunk.h
    public final void d(com.google.android.exoplayer2.source.chunk.e eVar) {
        if (eVar instanceof com.google.android.exoplayer2.source.chunk.j) {
            int iO = this.f18310i.o(((com.google.android.exoplayer2.source.chunk.j) eVar).f18211d);
            i[] iVarArr = this.f18309h;
            i iVar = iVarArr[iO];
            if (((g) iVar.f18300g) == null) {
                com.google.android.exoplayer2.source.chunk.d dVar = (com.google.android.exoplayer2.source.chunk.d) iVar.f18297d;
                s sVar = dVar.f18207h;
                com.google.android.exoplayer2.extractor.f fVar = sVar instanceof com.google.android.exoplayer2.extractor.f ? (com.google.android.exoplayer2.extractor.f) sVar : null;
                if (fVar != null) {
                    com.google.android.exoplayer2.source.dash.manifest.m mVar = (com.google.android.exoplayer2.source.dash.manifest.m) iVar.f18298e;
                    iVarArr[iO] = new i(iVar.b, mVar, (com.google.android.exoplayer2.source.dash.manifest.b) iVar.f18299f, dVar, iVar.f18296c, new n1(fVar, mVar.f18373c));
                }
            }
        }
        n nVar = this.f18308g;
        if (nVar != null) {
            long j2 = nVar.f18395d;
            if (j2 == -9223372036854775807L || eVar.f18215h > j2) {
                nVar.f18395d = eVar.f18215h;
            }
            nVar.f18396e.f18402g = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.exoplayer2.source.chunk.h
    public final boolean e(com.google.android.exoplayer2.source.chunk.e eVar, boolean z, k0 k0Var, w wVar) {
        long jMax;
        if (z) {
            n nVar = this.f18308g;
            if (nVar != null) {
                long j2 = nVar.f18395d;
                boolean z2 = j2 != -9223372036854775807L && j2 < eVar.f18214g;
                o oVar = nVar.f18396e;
                if (oVar.f18401f.f18333d) {
                    if (!oVar.f18403h) {
                        if (z2) {
                            if (oVar.f18402g) {
                                oVar.f18403h = true;
                                oVar.f18402g = false;
                                f fVar = (f) oVar.b.b;
                                fVar.D.removeCallbacks(fVar.w);
                                fVar.z();
                                return true;
                            }
                        }
                    }
                    return true;
                }
            }
            boolean z3 = this.f18311j.f18333d;
            i[] iVarArr = this.f18309h;
            if (!z3 && (eVar instanceof com.google.android.exoplayer2.source.chunk.k)) {
                IOException iOException = (IOException) k0Var.f3388c;
                if ((iOException instanceof HttpDataSource$InvalidResponseCodeException) && ((HttpDataSource$InvalidResponseCodeException) iOException).b == 404) {
                    i iVar = iVarArr[this.f18310i.o(eVar.f18211d)];
                    long jO = ((g) iVar.f18300g).o(iVar.b);
                    if (jO != -1 && jO != 0) {
                        if (((com.google.android.exoplayer2.source.chunk.k) eVar).a() > ((((g) iVar.f18300g).A() + iVar.f18296c) + jO) - 1) {
                            this.f18314m = true;
                            return true;
                        }
                    }
                }
            }
            i iVar2 = iVarArr[this.f18310i.o(eVar.f18211d)];
            com.google.android.exoplayer2.source.dash.manifest.m mVar = (com.google.android.exoplayer2.source.dash.manifest.m) iVar2.f18298e;
            com.google.android.exoplayer2.source.dash.manifest.b bVar = (com.google.android.exoplayer2.source.dash.manifest.b) iVar2.f18299f;
            ImmutableList immutableList = mVar.b;
            androidx.appcompat.view.f fVar2 = this.b;
            com.google.android.exoplayer2.source.dash.manifest.b bVarZ = fVar2.Z(immutableList);
            if (bVarZ == null || bVar.equals(bVarZ)) {
                p pVar = this.f18310i;
                ImmutableList immutableList2 = ((com.google.android.exoplayer2.source.dash.manifest.m) iVar2.f18298e).b;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                int length = pVar.length();
                int i2 = 0;
                for (int i3 = 0; i3 < length; i3++) {
                    if (pVar.c(i3, jElapsedRealtime)) {
                        i2++;
                    }
                }
                HashSet hashSet = new HashSet();
                for (int i4 = 0; i4 < immutableList2.size(); i4++) {
                    hashSet.add(Integer.valueOf(((com.google.android.exoplayer2.source.dash.manifest.b) immutableList2.get(i4)).f18329c));
                }
                int size = hashSet.size();
                HashSet hashSet2 = new HashSet();
                ArrayList arrayListT = fVar2.t(immutableList2);
                for (int i5 = 0; i5 < arrayListT.size(); i5++) {
                    hashSet2.add(Integer.valueOf(((com.google.android.exoplayer2.source.dash.manifest.b) arrayListT.get(i5)).f18329c));
                }
                c0 c0Var = new c0(size, size - hashSet2.size(), length, i2, 0);
                if (c0Var.a(2) || c0Var.a(1)) {
                    wVar.getClass();
                    com.caverock.androidsvg.n nVarB = w.b(c0Var, k0Var);
                    if (nVarB != null) {
                        long j3 = nVarB.b;
                        int i6 = nVarB.f15795a;
                        if (c0Var.a(i6)) {
                            if (i6 == 2) {
                                p pVar2 = this.f18310i;
                                return pVar2.b(pVar2.o(eVar.f18211d), j3);
                            }
                            if (i6 == 1) {
                                long jElapsedRealtime2 = SystemClock.elapsedRealtime() + j3;
                                String str = bVar.b;
                                HashMap map = (HashMap) fVar2.b;
                                if (map.containsKey(str)) {
                                    Long l2 = (Long) map.get(str);
                                    int i7 = x.f19759a;
                                    jMax = Math.max(jElapsedRealtime2, l2.longValue());
                                } else {
                                    jMax = jElapsedRealtime2;
                                }
                                map.put(str, Long.valueOf(jMax));
                                int i8 = bVar.f18329c;
                                if (i8 != Integer.MIN_VALUE) {
                                    Integer numValueOf = Integer.valueOf(i8);
                                    HashMap map2 = (HashMap) fVar2.f369c;
                                    if (map2.containsKey(numValueOf)) {
                                        Long l3 = (Long) map2.get(numValueOf);
                                        int i9 = x.f19759a;
                                        jElapsedRealtime2 = Math.max(jElapsedRealtime2, l3.longValue());
                                    }
                                    map2.put(numValueOf, Long.valueOf(jElapsedRealtime2));
                                }
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.chunk.h
    public final int f(long j2, List list) {
        return (this.f18313l != null || this.f18310i.length() < 2) ? list.size() : this.f18310i.n(j2, list);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x009c A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.exoplayer2.source.chunk.h
    public final void g(long j2, long j3, List list, t0 t0Var) {
        long j4;
        List list2;
        com.google.android.exoplayer2.source.chunk.k kVar;
        i[] iVarArr;
        long j5;
        long jMax;
        long j6;
        int i2;
        Object iVar;
        boolean z;
        if (this.f18313l != null) {
            return;
        }
        long j7 = j3 - j2;
        long jD = x.D(this.f18311j.b(this.f18312k).b) + x.D(this.f18311j.f18331a) + j3;
        int i3 = 0;
        n nVar = this.f18308g;
        if (nVar != null) {
            o oVar = nVar.f18396e;
            com.google.android.exoplayer2.source.dash.manifest.c cVar = oVar.f18401f;
            com.airbnb.lottie.network.d dVar = oVar.b;
            if (cVar.f18333d) {
                if (oVar.f18403h) {
                    z = true;
                } else {
                    j4 = -9223372036854775807L;
                    Map.Entry entryCeilingEntry = oVar.f18400e.ceilingEntry(Long.valueOf(cVar.f18337h));
                    if (entryCeilingEntry == null || ((Long) entryCeilingEntry.getValue()).longValue() >= jD) {
                        z = false;
                    } else {
                        long jLongValue = ((Long) entryCeilingEntry.getKey()).longValue();
                        f fVar = (f) dVar.b;
                        long j8 = fVar.N;
                        if (j8 == -9223372036854775807L || j8 < jLongValue) {
                            fVar.N = jLongValue;
                        }
                        z = true;
                    }
                    if (z && oVar.f18402g) {
                        oVar.f18403h = true;
                        oVar.f18402g = false;
                        f fVar2 = (f) dVar.b;
                        fVar2.D.removeCallbacks(fVar2.w);
                        fVar2.z();
                    }
                }
                if (z) {
                    return;
                }
            } else {
                z = false;
            }
            j4 = -9223372036854775807L;
            if (z) {
                return;
            }
        } else {
            j4 = -9223372036854775807L;
        }
        long jD2 = x.D(x.s(this.f18307f));
        com.google.android.exoplayer2.source.dash.manifest.c cVar2 = this.f18311j;
        long j9 = cVar2.f18331a;
        long jD3 = j9 == j4 ? j4 : jD2 - x.D(j9 + cVar2.b(this.f18312k).b);
        if (list.isEmpty()) {
            list2 = list;
            kVar = null;
        } else {
            list2 = list;
            kVar = (com.google.android.exoplayer2.source.chunk.k) androidx.camera.camera2.internal.l.h(1, list2);
        }
        int length = this.f18310i.length();
        com.google.android.exoplayer2.source.chunk.l[] lVarArr = new com.google.android.exoplayer2.source.chunk.l[length];
        int i4 = 0;
        while (true) {
            iVarArr = this.f18309h;
            if (i4 >= length) {
                break;
            }
            i iVar2 = iVarArr[i4];
            g gVar = (g) iVar2.f18300g;
            int i5 = length;
            long j10 = iVar2.f18296c;
            int i6 = i3;
            long j11 = iVar2.b;
            in.swiggy.android.commonsui.ui.fragment.e eVar = com.google.android.exoplayer2.source.chunk.l.a1;
            if (gVar == null) {
                lVarArr[i4] = eVar;
            } else {
                long jF = gVar.f(j11, jD2) + j10;
                long jB = iVar2.b(jD2);
                long jA = kVar != null ? kVar.a() : x.j(((g) iVar2.f18300g).j(j3, j11) + j10, jF, jB);
                if (jA < jF) {
                    lVarArr[i4] = eVar;
                } else {
                    lVarArr[i4] = new j(i(i4), jA, jB);
                }
            }
            i4++;
            length = i5;
            i3 = i6;
        }
        int i7 = i3;
        if (this.f18311j.f18333d) {
            long jC = iVarArr[i7].c(iVarArr[i7].b(jD2));
            com.google.android.exoplayer2.source.dash.manifest.c cVar3 = this.f18311j;
            long j12 = cVar3.f18331a;
            long jMin = Math.min(j12 == j4 ? j4 : jD2 - x.D(j12 + cVar3.b(this.f18312k).b), jC) - j2;
            j5 = 0;
            jMax = Math.max(0L, jMin);
        } else {
            jMax = j4;
            j5 = 0;
        }
        long j13 = j5;
        this.f18310i.p(j2, j7, jMax, list2, lVarArr);
        i iVarI = i(this.f18310i.a());
        long j14 = iVarI.f18296c;
        long j15 = iVarI.b;
        g gVar2 = (g) iVarI.f18300g;
        com.google.android.exoplayer2.source.dash.manifest.b bVar = (com.google.android.exoplayer2.source.dash.manifest.b) iVarI.f18299f;
        com.google.android.exoplayer2.source.chunk.d dVar2 = (com.google.android.exoplayer2.source.chunk.d) iVarI.f18297d;
        com.google.android.exoplayer2.source.dash.manifest.m mVar = (com.google.android.exoplayer2.source.dash.manifest.m) iVarI.f18298e;
        if (dVar2 != null) {
            com.google.android.exoplayer2.source.dash.manifest.j jVar = dVar2.f18208i == null ? mVar.f18377g : null;
            com.google.android.exoplayer2.source.dash.manifest.j jVarD = gVar2 == null ? mVar.d() : null;
            if (jVar != null || jVarD != null) {
                o0 o0VarR = this.f18310i.r();
                int iS = this.f18310i.s();
                Object objH = this.f18310i.h();
                if (jVar != null) {
                    com.google.android.exoplayer2.source.dash.manifest.j jVarA = jVar.a(jVarD, bVar.f18328a);
                    if (jVarA != null) {
                        jVar = jVarA;
                    }
                } else {
                    jVar = jVarD;
                }
                t0Var.b = new com.google.android.exoplayer2.source.chunk.j(this.f18306e, in.swiggy.android.menu.header.s.g(mVar, bVar.f18328a, jVar, i7), o0VarR, iS, objH, (com.google.android.exoplayer2.source.chunk.d) iVarI.f18297d);
                return;
            }
        }
        boolean z2 = j15 != j4 ? 1 : i7;
        if (gVar2.o(j15) == j13) {
            t0Var.f317a = z2;
            return;
        }
        long jF2 = gVar2.f(j15, jD2) + j14;
        long jB2 = iVarI.b(jD2);
        long jA2 = kVar != null ? kVar.a() : x.j(gVar2.j(j3, j15) + j14, jF2, jB2);
        if (jA2 < jF2) {
            this.f18313l = new BehindLiveWindowException();
            return;
        }
        if (jA2 > jB2 || (this.f18314m && jA2 >= jB2)) {
            t0Var.f317a = z2;
            return;
        }
        if (z2 != 0 && iVarI.d(jA2) >= j15) {
            t0Var.f317a = true;
            return;
        }
        long j16 = 1;
        int iMin = (int) Math.min(1L, (jB2 - jA2) + 1);
        if (j15 != j4) {
            i2 = 1;
            while (true) {
                j6 = j16;
                if (iMin <= 1 || iVarI.d((((long) iMin) + jA2) - j6) < j15) {
                    break;
                }
                iMin--;
                j16 = j6;
            }
        } else {
            j6 = 1;
            i2 = 1;
        }
        long j17 = list.isEmpty() ? j3 : j4;
        o0 o0VarR2 = this.f18310i.r();
        int iS2 = this.f18310i.s();
        Object objH2 = this.f18310i.h();
        long jD4 = iVarI.d(jA2);
        com.google.android.exoplayer2.source.dash.manifest.j jVarH = gVar2.h(jA2 - j14);
        com.google.android.exoplayer2.upstream.j jVar2 = this.f18306e;
        if (dVar2 == null) {
            iVar = new com.google.android.exoplayer2.source.chunk.m(jVar2, in.swiggy.android.menu.header.s.g(mVar, bVar.f18328a, jVarH, ((!gVar2.z() && (jD3 > j4 ? 1 : (jD3 == j4 ? 0 : -1)) != 0 && (iVarI.c(jA2) > jD3 ? 1 : (iVarI.c(jA2) == jD3 ? 0 : -1)) > 0) ? 0 : i2) != 0 ? 0 : 8), o0VarR2, iS2, objH2, jD4, iVarI.c(jA2), jA2, this.f18305d, o0VarR2);
        } else {
            long j18 = jA2;
            int i8 = i2;
            com.google.android.exoplayer2.source.dash.manifest.j jVar3 = jVarH;
            int i9 = i8;
            while (i8 < iMin) {
                com.google.android.exoplayer2.source.dash.manifest.j jVarA2 = jVar3.a(gVar2.h((j18 + ((long) i8)) - j14), bVar.f18328a);
                if (jVarA2 == null) {
                    break;
                }
                i9++;
                i8++;
                jVar3 = jVarA2;
            }
            long j19 = (j18 + ((long) i9)) - j6;
            long jC2 = iVarI.c(j19);
            long j20 = (j15 == j4 || j15 > jC2) ? j4 : j15;
            if (!gVar2.z() && jD3 != j4 && iVarI.c(j19) > jD3) {
                i2 = 0;
            }
            iVar = new com.google.android.exoplayer2.source.chunk.i(jVar2, in.swiggy.android.menu.header.s.g(mVar, bVar.f18328a, jVar3, i2 != 0 ? 0 : 8), o0VarR2, iS2, objH2, jD4, jC2, j17, j20, j18, i9, -mVar.f18373c, (com.google.android.exoplayer2.source.chunk.d) iVarI.f18297d);
        }
        t0Var.b = iVar;
    }

    public final ArrayList h() {
        List list = this.f18311j.b(this.f18312k).f18360c;
        ArrayList arrayList = new ArrayList();
        for (int i2 : this.f18304c) {
            arrayList.addAll(((com.google.android.exoplayer2.source.dash.manifest.a) list.get(i2)).f18324c);
        }
        return arrayList;
    }

    public final i i(int i2) {
        i[] iVarArr = this.f18309h;
        i iVar = iVarArr[i2];
        com.google.android.exoplayer2.source.dash.manifest.b bVarZ = this.b.Z(((com.google.android.exoplayer2.source.dash.manifest.m) iVar.f18298e).b);
        if (bVarZ == null || bVarZ.equals((com.google.android.exoplayer2.source.dash.manifest.b) iVar.f18299f)) {
            return iVar;
        }
        i iVar2 = new i(iVar.b, (com.google.android.exoplayer2.source.dash.manifest.m) iVar.f18298e, bVarZ, (com.google.android.exoplayer2.source.chunk.d) iVar.f18297d, iVar.f18296c, (g) iVar.f18300g);
        iVarArr[i2] = iVar2;
        return iVar2;
    }

    @Override // com.google.android.exoplayer2.source.chunk.h
    public final void release() {
        for (i iVar : this.f18309h) {
            com.google.android.exoplayer2.source.chunk.d dVar = (com.google.android.exoplayer2.source.chunk.d) iVar.f18297d;
            if (dVar != null) {
                dVar.f18201a.release();
            }
        }
    }
}
