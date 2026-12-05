package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.util.SparseArray;
import androidx.appcompat.widget.a1;
import androidx.compose.foundation.gestures.k0;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.analytics.x;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.source.d0;
import com.google.android.exoplayer2.source.e0;
import com.google.android.exoplayer2.source.e1;
import com.google.android.exoplayer2.source.f1;
import com.google.android.exoplayer2.source.g1;
import com.google.android.exoplayer2.source.l1;
import com.google.android.exoplayer2.source.m1;
import com.google.android.exoplayer2.upstream.c0;
import com.google.android.exoplayer2.upstream.h0;
import com.google.android.exoplayer2.upstream.w;
import com.google.android.exoplayer2.v1;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.s1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements e0, com.google.android.exoplayer2.source.hls.playlist.q, f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f18468a;
    public final com.google.android.exoplayer2.source.hls.playlist.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f18469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.exoplayer2.upstream.q f18470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.exoplayer2.drm.g f18471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.staggeredgrid.j f18472f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final w f18473g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.android.volley.toolbox.d f18474h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.exoplayer2.upstream.n f18475i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final IdentityHashMap f18476j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d f18477k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.moengage.core.internal.utils.a f18478l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f18479m;
    public final int n;
    public final x o;
    public d0 p;
    public int q;
    public m1 r;
    public r[] s;
    public r[] t;
    public int u;
    public i.c v;

    public l(j jVar, com.google.android.exoplayer2.source.hls.playlist.c cVar, d dVar, com.google.android.exoplayer2.upstream.q qVar, com.google.android.exoplayer2.drm.g gVar, androidx.compose.foundation.lazy.staggeredgrid.j jVar2, w wVar, com.android.volley.toolbox.d dVar2, com.google.android.exoplayer2.upstream.n nVar, com.moengage.core.internal.utils.a aVar, boolean z, int i2, x xVar) {
        this.f18468a = jVar;
        this.b = cVar;
        this.f18469c = dVar;
        this.f18470d = qVar;
        this.f18471e = gVar;
        this.f18472f = jVar2;
        this.f18473g = wVar;
        this.f18474h = dVar2;
        this.f18475i = nVar;
        this.f18478l = aVar;
        this.f18479m = z;
        this.n = i2;
        this.o = xVar;
        aVar.getClass();
        this.v = new i.c(new g1[0], 27);
        this.f18476j = new IdentityHashMap();
        this.f18477k = new d(2);
        this.s = new r[0];
        this.t = new r[0];
    }

    public static o0 n(o0 o0Var, o0 o0Var2, boolean z) {
        String strP;
        Metadata metadata;
        int i2;
        String str;
        int i3;
        int i4;
        String str2;
        if (o0Var2 != null) {
            strP = o0Var2.f18086i;
            metadata = o0Var2.f18087j;
            i3 = o0Var2.y;
            i2 = o0Var2.f18081d;
            i4 = o0Var2.f18082e;
            str = o0Var2.f18080c;
            str2 = o0Var2.b;
        } else {
            strP = com.google.android.exoplayer2.util.x.p(1, o0Var.f18086i);
            metadata = o0Var.f18087j;
            if (z) {
                i3 = o0Var.y;
                i2 = o0Var.f18081d;
                i4 = o0Var.f18082e;
                str = o0Var.f18080c;
                str2 = o0Var.b;
            } else {
                i2 = 0;
                str = null;
                i3 = -1;
                i4 = 0;
                str2 = null;
            }
        }
        String strD = com.google.android.exoplayer2.util.m.d(strP);
        int i5 = z ? o0Var.f18083f : -1;
        int i6 = z ? o0Var.f18084g : -1;
        n0 n0Var = new n0();
        n0Var.f18058a = o0Var.f18079a;
        n0Var.b = str2;
        n0Var.f18066j = o0Var.f18088k;
        n0Var.f18067k = strD;
        n0Var.f18064h = strP;
        n0Var.f18065i = metadata;
        n0Var.f18062f = i5;
        n0Var.f18063g = i6;
        n0Var.x = i3;
        n0Var.f18060d = i2;
        n0Var.f18061e = i4;
        n0Var.f18059c = str;
        return new o0(n0Var);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004a  */
    /* JADX WARN: Code duplicated, block: B:22:0x0053 A[LOOP:1: B:17:0x0046->B:22:0x0053, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x0059  */
    /* JADX WARN: Code duplicated, block: B:31:0x0074  */
    /* JADX WARN: Code duplicated, block: B:33:0x007c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0088  */
    /* JADX WARN: Code duplicated, block: B:36:0x008f  */
    /* JADX WARN: Code duplicated, block: B:44:0x009d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0056 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0057 A[EDGE_INSN: B:53:0x0057->B:24:0x0057 BREAK  A[LOOP:1: B:17:0x0046->B:22:0x0053], SYNTHETIC] */
    @Override // com.google.android.exoplayer2.source.hls.playlist.q
    public final boolean a(Uri uri, k0 k0Var, boolean z) {
        long j2;
        int i2;
        int iJ;
        com.google.android.exoplayer2.source.hls.playlist.b bVar;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5 = true;
        for (r rVar : this.s) {
            i iVar = rVar.f18581d;
            Uri[] uriArr = iVar.f18455e;
            if (com.google.android.exoplayer2.util.x.k(uriArr, uri)) {
                if (!z) {
                    w wVar = rVar.f18586i;
                    c0 c0VarR = in.swiggy.android.nux.loginlimit.h.r(iVar.q);
                    wVar.getClass();
                    com.caverock.androidsvg.n nVarB = w.b(c0VarR, k0Var);
                    if (nVarB != null && nVarB.f15795a == 2) {
                        j2 = nVarB.b;
                    }
                    i2 = 0;
                    while (true) {
                        if (i2 < uriArr.length) {
                            i2 = -1;
                            break;
                        }
                        if (uriArr[i2].equals(uri)) {
                            break;
                        }
                        i2++;
                    }
                    if (i2 != -1 && (iJ = iVar.q.j(i2)) != -1) {
                        iVar.s |= uri.equals(iVar.o);
                        if (j2 == -9223372036854775807L) {
                            if (iVar.q.b(iJ, j2)) {
                                bVar = (com.google.android.exoplayer2.source.hls.playlist.b) iVar.f18457g.f18508d.get(uri);
                                if (bVar != null) {
                                    z2 = !com.google.android.exoplayer2.source.hls.playlist.b.a(bVar, j2);
                                } else {
                                    z2 = false;
                                }
                                z3 = z2;
                            }
                        }
                    }
                    if (z3 || j2 == -9223372036854775807L) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                }
                j2 = -9223372036854775807L;
                i2 = 0;
                while (true) {
                    if (i2 < uriArr.length) {
                        i2 = -1;
                        break;
                    }
                    if (uriArr[i2].equals(uri)) {
                        break;
                        break;
                    }
                    i2++;
                }
                if (i2 != -1) {
                    iVar.s |= uri.equals(iVar.o);
                    if (j2 == -9223372036854775807L) {
                        if (iVar.q.b(iJ, j2)) {
                            bVar = (com.google.android.exoplayer2.source.hls.playlist.b) iVar.f18457g.f18508d.get(uri);
                            if (bVar != null) {
                                z2 = !com.google.android.exoplayer2.source.hls.playlist.b.a(bVar, j2);
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                            }
                        }
                    }
                }
                if (z3) {
                    z4 = false;
                } else {
                    z4 = false;
                }
            } else {
                z4 = true;
            }
            z5 &= z4;
        }
        this.p.j(this);
        return z5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.exoplayer2.source.e0
    public final long b(long j2, v1 v1Var) {
        for (r rVar : this.t) {
            if (rVar.A == 2) {
                i iVar = rVar.f18581d;
                com.google.android.exoplayer2.source.hls.playlist.c cVar = iVar.f18457g;
                int iA = iVar.q.a();
                Uri[] uriArr = iVar.f18455e;
                com.google.android.exoplayer2.source.hls.playlist.j jVarA = (iA >= uriArr.length || iA == -1) ? null : cVar.a(true, uriArr[iVar.q.q()]);
                if (jVarA == null) {
                    break;
                }
                ImmutableList immutableList = jVarA.r;
                if (immutableList.isEmpty() || !jVarA.f18566c) {
                    break;
                    break;
                }
                long j3 = jVarA.f18542h - cVar.n;
                long j4 = j2 - j3;
                int iD = com.google.android.exoplayer2.util.x.d(immutableList, Long.valueOf(j4), true);
                long j5 = ((com.google.android.exoplayer2.source.hls.playlist.g) immutableList.get(iD)).f18527e;
                return v1Var.a(j4, j5, iD != immutableList.size() - 1 ? ((com.google.android.exoplayer2.source.hls.playlist.g) immutableList.get(iD + 1)).f18527e : j5) + j3;
            }
        }
        return j2;
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final long c() {
        return this.v.c();
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final long d(long j2) {
        r[] rVarArr = this.t;
        if (rVarArr.length > 0) {
            boolean zH = rVarArr[0].H(j2, false);
            int i2 = 1;
            while (true) {
                r[] rVarArr2 = this.t;
                if (i2 >= rVarArr2.length) {
                    break;
                }
                rVarArr2[i2].H(j2, zH);
                i2++;
            }
            if (zH) {
                ((SparseArray) this.f18477k.f18442a).clear();
            }
        }
        return j2;
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final boolean e() {
        return this.v.e();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.q
    public final void f() {
        for (r rVar : this.s) {
            h0 h0Var = rVar.f18587j;
            ArrayList arrayList = rVar.n;
            if (!arrayList.isEmpty()) {
                k kVar = (k) s1.d(arrayList);
                int iB = rVar.f18581d.b(kVar);
                if (iB == 1) {
                    kVar.K = true;
                } else if (iB == 2 && !rVar.T && h0Var.d()) {
                    h0Var.b();
                }
            }
        }
        this.p.j(this);
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final long g() {
        return -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final void h(d0 d0Var, long j2) {
        boolean z;
        List list;
        List list2;
        int i2;
        boolean z2;
        int i3;
        boolean z3;
        Uri[] uriArr;
        this.p = d0Var;
        com.google.android.exoplayer2.source.hls.playlist.c cVar = this.b;
        cVar.getClass();
        cVar.f18509e.add(this);
        com.google.android.exoplayer2.source.hls.playlist.m mVar = cVar.f18514j;
        mVar.getClass();
        List list3 = mVar.f18558g;
        List list4 = mVar.f18556e;
        Map map = Collections.EMPTY_MAP;
        boolean zIsEmpty = list4.isEmpty();
        List list5 = mVar.f18559h;
        int i4 = 0;
        this.q = 0;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        boolean z4 = this.f18479m;
        if (zIsEmpty) {
            z = z4;
            list = list3;
            list2 = list5;
        } else {
            o0 o0Var = mVar.f18561j;
            int size = list4.size();
            int[] iArr = new int[size];
            int i5 = 0;
            int i6 = 0;
            while (true) {
                list2 = list5;
                if (i5 >= list4.size()) {
                    break;
                }
                o0 o0Var2 = ((com.google.android.exoplayer2.source.hls.playlist.l) list4.get(i5)).b;
                int i7 = o0Var2.r;
                String str = o0Var2.f18086i;
                if (i7 > 0 || com.google.android.exoplayer2.util.x.p(2, str) != null) {
                    iArr[i5] = 2;
                    i6++;
                } else if (com.google.android.exoplayer2.util.x.p(1, str) != null) {
                    iArr[i5] = 1;
                    i4++;
                } else {
                    iArr[i5] = -1;
                }
                i5++;
                list5 = list2;
            }
            if (i6 > 0) {
                z3 = false;
                i3 = i6;
                z2 = true;
            } else if (i4 < size) {
                z2 = false;
                i3 = size - i4;
                z3 = true;
            } else {
                z2 = false;
                i3 = size;
                z3 = false;
            }
            Uri[] uriArr2 = new Uri[i3];
            boolean z5 = z2;
            o0[] o0VarArr = new o0[i3];
            int[] iArr2 = new int[i3];
            int i8 = 0;
            int i9 = 0;
            while (i8 < list4.size()) {
                if (z5) {
                    uriArr = uriArr2;
                    if (iArr[i8] == 2) {
                    }
                    i8++;
                    uriArr2 = uriArr;
                } else {
                    uriArr = uriArr2;
                }
                if (!z3 || iArr[i8] != 1) {
                    com.google.android.exoplayer2.source.hls.playlist.l lVar = (com.google.android.exoplayer2.source.hls.playlist.l) list4.get(i8);
                    uriArr[i9] = lVar.f18550a;
                    o0VarArr[i9] = lVar.b;
                    iArr2[i9] = i8;
                    i9++;
                }
                i8++;
                uriArr2 = uriArr;
            }
            Uri[] uriArr3 = uriArr2;
            String str2 = o0VarArr[0].f18086i;
            int iO = com.google.android.exoplayer2.util.x.o(2, str2);
            int iO2 = com.google.android.exoplayer2.util.x.o(1, str2);
            boolean z6 = iO2 <= 1 && iO <= 1 && iO2 + iO > 0;
            z = z4;
            list = list3;
            r rVarM = m("main", (z5 || iO2 <= 0) ? 0 : 1, uriArr3, o0VarArr, mVar.f18561j, mVar.f18562k, map, j2);
            arrayList.add(rVarM);
            arrayList2.add(iArr2);
            if (z && z6) {
                ArrayList arrayList3 = new ArrayList();
                if (iO > 0) {
                    o0[] o0VarArr2 = new o0[i3];
                    int i10 = 0;
                    while (i10 < i3) {
                        o0 o0Var3 = o0VarArr[i10];
                        String strP = com.google.android.exoplayer2.util.x.p(2, o0Var3.f18086i);
                        String strD = com.google.android.exoplayer2.util.m.d(strP);
                        n0 n0Var = new n0();
                        n0Var.f18058a = o0Var3.f18079a;
                        n0Var.b = o0Var3.b;
                        n0Var.f18066j = o0Var3.f18088k;
                        n0Var.f18067k = strD;
                        n0Var.f18064h = strP;
                        n0Var.f18065i = o0Var3.f18087j;
                        n0Var.f18062f = o0Var3.f18083f;
                        n0Var.f18063g = o0Var3.f18084g;
                        n0Var.p = o0Var3.q;
                        n0Var.q = o0Var3.r;
                        n0Var.r = o0Var3.s;
                        n0Var.f18060d = o0Var3.f18081d;
                        n0Var.f18061e = o0Var3.f18082e;
                        o0VarArr2[i10] = new o0(n0Var);
                        i10++;
                        o0VarArr = o0VarArr;
                    }
                    o0[] o0VarArr3 = o0VarArr;
                    arrayList3.add(new l1("main", o0VarArr2));
                    if (iO2 > 0 && (o0Var != null || list.isEmpty())) {
                        arrayList3.add(new l1("main".concat(":audio"), n(o0VarArr3[0], o0Var, false)));
                    }
                    List list6 = mVar.f18562k;
                    if (list6 != null) {
                        for (int i11 = 0; i11 < list6.size(); i11++) {
                            arrayList3.add(new l1(a1.i(19, i11, "main:cc:"), (o0) list6.get(i11)));
                        }
                    }
                } else {
                    o0[] o0VarArr4 = new o0[i3];
                    for (int i12 = 0; i12 < i3; i12++) {
                        o0VarArr4[i12] = n(o0VarArr[i12], o0Var, true);
                    }
                    arrayList3.add(new l1("main", o0VarArr4));
                }
                String strConcat = "main".concat(":id3");
                n0 n0Var2 = new n0();
                n0Var2.f18058a = "ID3";
                n0Var2.f18067k = "application/id3";
                l1 l1Var = new l1(strConcat, new o0(n0Var2));
                arrayList3.add(l1Var);
                rVarM.F((l1[]) arrayList3.toArray(new l1[0]), arrayList3.indexOf(l1Var));
            }
        }
        ArrayList arrayList4 = new ArrayList(list.size());
        ArrayList arrayList5 = new ArrayList(list.size());
        ArrayList arrayList6 = new ArrayList(list.size());
        HashSet hashSet = new HashSet();
        int i13 = 0;
        while (i13 < list.size()) {
            List list7 = list;
            String str3 = ((com.google.android.exoplayer2.source.hls.playlist.k) list7.get(i13)).f18549c;
            if (hashSet.add(str3)) {
                arrayList4.clear();
                arrayList5.clear();
                arrayList6.clear();
                boolean z7 = true;
                for (int i14 = 0; i14 < list7.size(); i14++) {
                    String str4 = ((com.google.android.exoplayer2.source.hls.playlist.k) list7.get(i14)).f18549c;
                    int i15 = com.google.android.exoplayer2.util.x.f19759a;
                    if (str3.equals(str4)) {
                        com.google.android.exoplayer2.source.hls.playlist.k kVar = (com.google.android.exoplayer2.source.hls.playlist.k) list7.get(i14);
                        arrayList6.add(Integer.valueOf(i14));
                        Uri uri = kVar.f18548a;
                        o0 o0Var4 = kVar.b;
                        arrayList4.add(uri);
                        arrayList5.add(o0Var4);
                        z7 &= com.google.android.exoplayer2.util.x.o(1, o0Var4.f18086i) == 1;
                    }
                }
                String strConcat2 = str3.length() != 0 ? "audio:".concat(str3) : new String("audio:");
                int i16 = com.google.android.exoplayer2.util.x.f19759a;
                list = list7;
                String str5 = strConcat2;
                i2 = i13;
                r rVarM2 = m(str5, 1, (Uri[]) arrayList4.toArray(new Uri[0]), (o0[]) arrayList5.toArray(new o0[0]), null, Collections.EMPTY_LIST, map, j2);
                arrayList2.add(com.google.common.primitives.a.e(arrayList6));
                arrayList.add(rVarM2);
                if (z && z7) {
                    rVarM2.F(new l1[]{new l1(str5, (o0[]) arrayList5.toArray(new o0[0]))}, new int[0]);
                }
            } else {
                i2 = i13;
                list = list7;
            }
            i13 = i2 + 1;
        }
        this.u = arrayList.size();
        for (int i17 = 0; i17 < list2.size(); i17++) {
            com.google.android.exoplayer2.source.hls.playlist.k kVar2 = (com.google.android.exoplayer2.source.hls.playlist.k) list2.get(i17);
            String str6 = kVar2.f18549c;
            o0 o0Var5 = kVar2.b;
            StringBuilder sb = new StringBuilder(str6.length() + 21);
            sb.append("subtitle:");
            sb.append(i17);
            sb.append(":");
            sb.append(str6);
            String string = sb.toString();
            r rVarM3 = m(string, 3, new Uri[]{kVar2.f18548a}, new o0[]{o0Var5}, null, Collections.EMPTY_LIST, map, j2);
            arrayList2.add(new int[]{i17});
            arrayList.add(rVarM3);
            rVarM3.F(new l1[]{new l1(string, o0Var5)}, new int[0]);
        }
        this.s = (r[]) arrayList.toArray(new r[0]);
        r[] rVarArr = this.s;
        this.q = rVarArr.length;
        rVarArr[0].f18581d.f18462l = true;
        for (r rVar : rVarArr) {
            if (!rVar.D) {
                rVar.p(rVar.P);
            }
        }
        this.t = this.s;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0259  */
    /* JADX WARN: Code duplicated, block: B:115:0x0262  */
    /* JADX WARN: Code duplicated, block: B:117:0x0266  */
    /* JADX WARN: Code duplicated, block: B:119:0x026c  */
    /* JADX WARN: Code duplicated, block: B:150:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:191:0x0268 A[SYNTHETIC] */
    @Override // com.google.android.exoplayer2.source.e0
    public final long i(com.google.android.exoplayer2.trackselection.p[] pVarArr, boolean[] zArr, e1[] e1VarArr, boolean[] zArr2, long j2) {
        IdentityHashMap identityHashMap;
        e1[] e1VarArr2;
        i iVar;
        i iVar2;
        boolean z;
        int[] iArr;
        r[] rVarArr;
        int i2;
        int i3;
        e1[] e1VarArr3;
        int i4;
        i iVar3;
        int[] iArr2;
        r rVar;
        boolean z2;
        boolean z3;
        int i5;
        int i6;
        e1[] e1VarArr4;
        int i7;
        com.google.android.exoplayer2.trackselection.p[] pVarArr2;
        int i8;
        int[] iArr3 = new int[pVarArr.length];
        int[] iArr4 = new int[pVarArr.length];
        int i9 = 0;
        while (true) {
            int length = pVarArr.length;
            identityHashMap = this.f18476j;
            if (i9 >= length) {
                break;
            }
            e1 e1Var = e1VarArr[i9];
            iArr3[i9] = e1Var == null ? -1 : ((Integer) identityHashMap.get(e1Var)).intValue();
            iArr4[i9] = -1;
            com.google.android.exoplayer2.trackselection.p pVar = pVarArr[i9];
            if (pVar != null) {
                l1 l1VarK = pVar.k();
                int i10 = 0;
                while (true) {
                    r[] rVarArr2 = this.s;
                    if (i10 >= rVarArr2.length) {
                        break;
                    }
                    r rVar2 = rVarArr2[i10];
                    rVar2.a();
                    if (rVar2.I.b(l1VarK) != -1) {
                        iArr4[i9] = i10;
                        break;
                    }
                    i10++;
                }
            }
            i9++;
        }
        identityHashMap.clear();
        int length2 = pVarArr.length;
        e1[] e1VarArr5 = new e1[length2];
        int length3 = pVarArr.length;
        e1[] e1VarArr6 = new e1[length3];
        int length4 = pVarArr.length;
        com.google.android.exoplayer2.trackselection.p[] pVarArr3 = new com.google.android.exoplayer2.trackselection.p[length4];
        r[] rVarArr3 = new r[this.s.length];
        int i11 = length3;
        int i12 = 0;
        int i13 = 0;
        boolean z4 = false;
        while (i12 < this.s.length) {
            int i14 = length2;
            int i15 = 0;
            while (true) {
                e1VarArr2 = e1VarArr5;
                if (i15 >= pVarArr.length) {
                    break;
                }
                e1VarArr6[i15] = iArr3[i15] == i12 ? e1VarArr[i15] : null;
                pVarArr3[i15] = iArr4[i15] == i12 ? pVarArr[i15] : null;
                i15++;
                e1VarArr5 = e1VarArr2;
            }
            r rVar3 = this.s[i12];
            h0 h0Var = rVar3.f18587j;
            int i16 = i12;
            i iVar4 = rVar3.f18581d;
            ArrayList arrayList = rVar3.n;
            rVar3.a();
            int i17 = rVar3.E;
            e1[] e1VarArr7 = e1VarArr6;
            int i18 = 0;
            while (i18 < length4) {
                n nVar = (n) e1VarArr7[i18];
                if (nVar == null || (pVarArr3[i18] != null && zArr[i18])) {
                    i8 = i18;
                } else {
                    i8 = i18;
                    rVar3.E--;
                    if (nVar.f18487c != -1) {
                        r rVar4 = nVar.b;
                        int i19 = nVar.f18486a;
                        rVar4.a();
                        rVar4.K.getClass();
                        int i20 = rVar4.K[i19];
                        com.google.android.exoplayer2.util.c.i(rVar4.N[i20]);
                        rVar4.N[i20] = false;
                        nVar.f18487c = -1;
                    }
                    e1VarArr7[i8] = null;
                }
                i18 = i8 + 1;
                h0Var = h0Var;
            }
            h0 h0Var2 = h0Var;
            boolean z5 = true;
            if (z4) {
                iVar = iVar4;
                iVar2 = iVar;
                z = true;
            } else {
                if (rVar3.S) {
                    if (i17 != 0) {
                        iVar = iVar4;
                    }
                    iVar = iVar4;
                    iVar2 = iVar;
                    z = true;
                } else {
                    iVar = iVar4;
                    if (j2 != rVar3.P) {
                        iVar2 = iVar;
                        z = true;
                    }
                }
                iVar2 = iVar;
                z = false;
            }
            com.google.android.exoplayer2.trackselection.p pVar2 = iVar2.q;
            boolean z6 = z;
            com.google.android.exoplayer2.trackselection.p pVar3 = pVar2;
            int i21 = 0;
            while (i21 < length4) {
                int i22 = i21;
                com.google.android.exoplayer2.trackselection.p pVar4 = pVarArr3[i22];
                if (pVar4 == null) {
                    i7 = length4;
                    pVarArr2 = pVarArr3;
                } else {
                    i7 = length4;
                    pVarArr2 = pVarArr3;
                    int iB = rVar3.I.b(pVar4.k());
                    if (iB == rVar3.L) {
                        iVar2.q = pVar4;
                        pVar3 = pVar4;
                    }
                    if (e1VarArr7[i22] == null) {
                        rVar3.E++;
                        n nVar2 = new n(rVar3, iB);
                        e1VarArr7[i22] = nVar2;
                        zArr2[i22] = z5;
                        if (rVar3.K != null) {
                            nVar2.b();
                            if (!z6) {
                                q qVar = rVar3.v[rVar3.K[iB]];
                                z6 = (qVar.A(j2, z5) || qVar.o() == 0) ? false : true;
                            }
                        }
                    }
                }
                i21 = i22 + 1;
                length4 = i7;
                pVarArr3 = pVarArr2;
                z5 = true;
            }
            int i23 = length4;
            com.google.android.exoplayer2.trackselection.p[] pVarArr4 = pVarArr3;
            if (rVar3.E == 0) {
                iVar2.n = null;
                rVar3.G = null;
                rVar3.R = true;
                arrayList.clear();
                if (h0Var2.d()) {
                    if (rVar3.C) {
                        for (q qVar2 : rVar3.v) {
                            qVar2.h();
                        }
                    }
                    h0Var2.b();
                } else {
                    rVar3.G();
                }
                int[] iArr5 = iArr4;
                rVar = rVar3;
                i5 = i11;
                iArr2 = iArr5;
                iArr = iArr3;
                rVarArr = rVarArr3;
                i3 = i14;
                e1VarArr3 = e1VarArr2;
                i4 = i16;
                iVar3 = iVar2;
            } else {
                boolean z7 = true;
                if (arrayList.isEmpty() || com.google.android.exoplayer2.util.x.a(pVar3, pVar2)) {
                    iArr = iArr3;
                    rVarArr = rVarArr3;
                    i2 = i11;
                    i3 = i14;
                    e1VarArr3 = e1VarArr2;
                    i4 = i16;
                    iVar3 = iVar2;
                    iArr2 = iArr4;
                    rVar = rVar3;
                } else {
                    if (rVar3.S) {
                        iArr = iArr3;
                        rVarArr = rVarArr3;
                        i2 = i11;
                        i3 = i14;
                        e1VarArr3 = e1VarArr2;
                        i4 = i16;
                        iVar3 = iVar2;
                        iArr2 = iArr4;
                        rVar = rVar3;
                    } else {
                        long j3 = j2 < 0 ? -j2 : 0L;
                        k kVarA = rVar3.A();
                        com.google.android.exoplayer2.trackselection.p pVar5 = pVar3;
                        iArr = iArr3;
                        rVarArr = rVarArr3;
                        i2 = i11;
                        i3 = i14;
                        e1VarArr3 = e1VarArr2;
                        i4 = i16;
                        iVar3 = iVar2;
                        iArr2 = iArr4;
                        rVar = rVar3;
                        pVar5.p(j2, j3, -9223372036854775807L, rVar3.o, iVar2.a(kVarA, j2));
                        if (pVar5.q() != iVar3.f18458h.a(kVarA.f18211d)) {
                            z7 = true;
                        } else {
                            z7 = true;
                        }
                    }
                    rVar.R = z7;
                    z2 = z7;
                    z3 = z2;
                    if (z3) {
                        rVar.H(j2, z2);
                        i6 = 0;
                        i5 = i2;
                        while (i6 < i5) {
                            if (e1VarArr7[i6] != null) {
                                zArr2[i6] = z7;
                            }
                            i6++;
                            z7 = true;
                        }
                    } else {
                        i5 = i2;
                    }
                    z6 = z3;
                }
                z2 = z4;
                z3 = z6;
                if (z3) {
                    rVar.H(j2, z2);
                    i6 = 0;
                    i5 = i2;
                    while (i6 < i5) {
                        if (e1VarArr7[i6] != null) {
                            zArr2[i6] = z7;
                        }
                        i6++;
                        z7 = true;
                    }
                } else {
                    i5 = i2;
                }
                z6 = z3;
            }
            ArrayList arrayList2 = rVar.s;
            arrayList2.clear();
            for (int i24 = 0; i24 < i5; i24++) {
                e1 e1Var2 = e1VarArr7[i24];
                if (e1Var2 != null) {
                    arrayList2.add((n) e1Var2);
                }
            }
            rVar.S = true;
            int i25 = 0;
            boolean z8 = false;
            while (i25 < pVarArr.length) {
                e1 e1Var3 = e1VarArr7[i25];
                int i26 = i4;
                if (iArr2[i25] == i26) {
                    e1Var3.getClass();
                    e1VarArr4 = e1VarArr3;
                    e1VarArr4[i25] = e1Var3;
                    identityHashMap.put(e1Var3, Integer.valueOf(i26));
                    z8 = true;
                } else {
                    e1VarArr4 = e1VarArr3;
                    if (iArr[i25] == i26) {
                        com.google.android.exoplayer2.util.c.i(e1Var3 == null);
                    }
                }
                i25++;
                e1VarArr3 = e1VarArr4;
                i4 = i26;
            }
            e1[] e1VarArr8 = e1VarArr3;
            int i27 = i4;
            int i28 = i13;
            if (z8) {
                rVarArr[i28] = rVar;
                i13 = i28 + 1;
                if (i28 == 0) {
                    iVar3.f18462l = true;
                    if (z6) {
                        ((SparseArray) this.f18477k.f18442a).clear();
                        z4 = true;
                    } else {
                        r[] rVarArr4 = this.t;
                        if (rVarArr4.length == 0 || rVar != rVarArr4[0]) {
                            ((SparseArray) this.f18477k.f18442a).clear();
                            z4 = true;
                        }
                    }
                } else {
                    iVar3.f18462l = i27 < this.u;
                }
            }
            i12 = i27 + 1;
            e1VarArr5 = e1VarArr8;
            iArr4 = iArr2;
            rVarArr3 = rVarArr;
            e1VarArr6 = e1VarArr7;
            iArr3 = iArr;
            length4 = i23;
            pVarArr3 = pVarArr4;
            i11 = i5;
            length2 = i3;
        }
        System.arraycopy(e1VarArr5, 0, e1VarArr, 0, length2);
        r[] rVarArr5 = (r[]) com.google.android.exoplayer2.util.x.F(i13, rVarArr3);
        this.t = rVarArr5;
        this.f18478l.getClass();
        this.v = new i.c(rVarArr5, 27);
        return j2;
    }

    @Override // com.google.android.exoplayer2.source.f1
    public final void j(g1 g1Var) {
        this.p.j(this);
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final void k() throws ParserException {
        for (r rVar : this.s) {
            rVar.E();
            if (rVar.T && !rVar.D) {
                throw ParserException.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    public final r m(String str, int i2, Uri[] uriArr, o0[] o0VarArr, o0 o0Var, List list, Map map, long j2) {
        return new r(str, i2, this, new i(this.f18468a, this.b, uriArr, o0VarArr, this.f18469c, this.f18470d, this.f18477k, list, this.o), map, this.f18475i, j2, o0Var, this.f18471e, this.f18472f, this.f18473g, this.f18474h, this.n);
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final void o(long j2) throws Throwable {
        for (r rVar : this.t) {
            if (rVar.C && !rVar.C()) {
                int length = rVar.v.length;
                for (int i2 = 0; i2 < length; i2++) {
                    rVar.v[i2].g(j2, rVar.N[i2]);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final boolean p(long j2) {
        if (this.r != null) {
            return this.v.p(j2);
        }
        for (r rVar : this.s) {
            if (!rVar.D) {
                rVar.p(rVar.P);
            }
        }
        return false;
    }

    public final void q() {
        int i2 = this.q - 1;
        this.q = i2;
        if (i2 > 0) {
            return;
        }
        int i3 = 0;
        for (r rVar : this.s) {
            rVar.a();
            i3 += rVar.I.f18639a;
        }
        l1[] l1VarArr = new l1[i3];
        int i4 = 0;
        for (r rVar2 : this.s) {
            rVar2.a();
            int i5 = rVar2.I.f18639a;
            int i6 = 0;
            while (i6 < i5) {
                rVar2.a();
                l1VarArr[i4] = rVar2.I.a(i6);
                i6++;
                i4++;
            }
        }
        this.r = new m1(l1VarArr);
        this.p.l(this);
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final m1 r() {
        m1 m1Var = this.r;
        m1Var.getClass();
        return m1Var;
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final long s() {
        return this.v.s();
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final void w(long j2) {
        this.v.w(j2);
    }
}
