package com.google.android.exoplayer2.source.dash;

import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import androidx.appcompat.widget.a1;
import com.google.android.exoplayer2.analytics.x;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.source.d0;
import com.google.android.exoplayer2.source.d1;
import com.google.android.exoplayer2.source.e0;
import com.google.android.exoplayer2.source.e1;
import com.google.android.exoplayer2.source.f1;
import com.google.android.exoplayer2.source.g1;
import com.google.android.exoplayer2.source.l1;
import com.google.android.exoplayer2.source.m1;
import com.google.android.exoplayer2.source.r;
import com.google.android.exoplayer2.trackselection.p;
import com.google.android.exoplayer2.upstream.i0;
import com.google.android.exoplayer2.upstream.q;
import com.google.android.exoplayer2.upstream.w;
import com.google.android.exoplayer2.v1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements e0, f1 {
    public static final Pattern x = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern y = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18265a;
    public final h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f18266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.exoplayer2.drm.g f18267d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w f18268e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.appcompat.view.f f18269f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f18270g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i0 f18271h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.exoplayer2.upstream.n f18272i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final m1 f18273j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a[] f18274k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.moengage.core.internal.utils.a f18275l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final o f18276m;
    public final com.android.volley.toolbox.d o;
    public final androidx.compose.foundation.lazy.staggeredgrid.j p;
    public d0 q;
    public i.c t;
    public com.google.android.exoplayer2.source.dash.manifest.c u;
    public int v;
    public List w;
    public com.google.android.exoplayer2.source.chunk.g[] r = new com.google.android.exoplayer2.source.chunk.g[0];
    public l[] s = new l[0];
    public final IdentityHashMap n = new IdentityHashMap();

    public b(int i2, com.google.android.exoplayer2.source.dash.manifest.c cVar, androidx.appcompat.view.f fVar, int i3, h hVar, q qVar, com.google.android.exoplayer2.drm.g gVar, androidx.compose.foundation.lazy.staggeredgrid.j jVar, w wVar, com.android.volley.toolbox.d dVar, long j2, i0 i0Var, com.google.android.exoplayer2.upstream.n nVar, com.moengage.core.internal.utils.a aVar, com.airbnb.lottie.network.d dVar2, x xVar) {
        int i4;
        int i5;
        int[][] iArr;
        boolean[] zArr;
        o0[] o0VarArrM;
        com.google.android.exoplayer2.source.dash.manifest.f fVarA;
        this.f18265a = i2;
        this.u = cVar;
        this.f18269f = fVar;
        this.v = i3;
        this.b = hVar;
        this.f18266c = qVar;
        this.f18267d = gVar;
        this.p = jVar;
        this.f18268e = wVar;
        this.o = dVar;
        this.f18270g = j2;
        this.f18271h = i0Var;
        this.f18272i = nVar;
        this.f18275l = aVar;
        this.f18276m = new o(cVar, dVar2, nVar);
        int i6 = 0;
        com.google.android.exoplayer2.source.chunk.g[] gVarArr = this.r;
        aVar.getClass();
        this.t = new i.c(gVarArr, 27);
        com.google.android.exoplayer2.source.dash.manifest.h hVarB = cVar.b(i3);
        List list = hVarB.f18361d;
        this.w = list;
        List list2 = hVarB.f18360c;
        int size = list2.size();
        SparseIntArray sparseIntArray = new SparseIntArray(size);
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i7 = 0; i7 < size; i7++) {
            sparseIntArray.put(((com.google.android.exoplayer2.source.dash.manifest.a) list2.get(i7)).f18323a, i7);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i7));
            arrayList.add(arrayList2);
            sparseArray.put(i7, arrayList2);
        }
        for (int i8 = 0; i8 < size; i8++) {
            com.google.android.exoplayer2.source.dash.manifest.a aVar2 = (com.google.android.exoplayer2.source.dash.manifest.a) list2.get(i8);
            List list3 = aVar2.f18326e;
            List list4 = aVar2.f18327f;
            com.google.android.exoplayer2.source.dash.manifest.f fVarA2 = a("http://dashif.org/guidelines/trickmode", list3);
            fVarA2 = fVarA2 == null ? a("http://dashif.org/guidelines/trickmode", list4) : fVarA2;
            int iMin = (fVarA2 == null || (iMin = sparseIntArray.get(Integer.parseInt(fVarA2.b), -1)) == -1) ? i8 : iMin;
            if (iMin == i8 && (fVarA = a("urn:mpeg:dash:adaptation-set-switching:2016", list4)) != null) {
                String str = fVarA.b;
                int i9 = com.google.android.exoplayer2.util.x.f19759a;
                for (String str2 : str.split(",", -1)) {
                    int i10 = sparseIntArray.get(Integer.parseInt(str2), -1);
                    if (i10 != -1) {
                        iMin = Math.min(iMin, i10);
                    }
                }
            }
            if (iMin != i8) {
                List list5 = (List) sparseArray.get(i8);
                List list6 = (List) sparseArray.get(iMin);
                list6.addAll(list5);
                sparseArray.put(i8, list6);
                arrayList.remove(list5);
            }
        }
        int size2 = arrayList.size();
        int[][] iArr2 = new int[size2][];
        for (int i11 = 0; i11 < size2; i11++) {
            int[] iArrE = com.google.common.primitives.a.e((Collection) arrayList.get(i11));
            iArr2[i11] = iArrE;
            Arrays.sort(iArrE);
        }
        boolean[] zArr2 = new boolean[size2];
        o0[][] o0VarArr = new o0[size2][];
        int i12 = 0;
        int i13 = 0;
        while (i12 < size2) {
            int[] iArr3 = iArr2[i12];
            int length = iArr3.length;
            int i14 = i6;
            while (i14 < length) {
                List list7 = ((com.google.android.exoplayer2.source.dash.manifest.a) list2.get(iArr3[i14])).f18324c;
                for (int i15 = i6; i15 < list7.size(); i15++) {
                    if (!((com.google.android.exoplayer2.source.dash.manifest.m) list7.get(i15)).f18374d.isEmpty()) {
                        zArr2[i12] = true;
                        i13++;
                        break;
                    }
                }
                i14++;
                i6 = 0;
            }
            int[] iArr4 = iArr2[i12];
            int length2 = iArr4.length;
            int i16 = 0;
            while (true) {
                if (i16 >= length2) {
                    iArr = iArr2;
                    zArr = zArr2;
                    o0VarArrM = new o0[0];
                    break;
                }
                int i17 = iArr4[i16];
                com.google.android.exoplayer2.source.dash.manifest.a aVar3 = (com.google.android.exoplayer2.source.dash.manifest.a) list2.get(i17);
                List list8 = ((com.google.android.exoplayer2.source.dash.manifest.a) list2.get(i17)).f18325d;
                int[] iArr5 = iArr4;
                int i18 = 0;
                while (i18 < list8.size()) {
                    com.google.android.exoplayer2.source.dash.manifest.f fVar2 = (com.google.android.exoplayer2.source.dash.manifest.f) list8.get(i18);
                    iArr = iArr2;
                    zArr = zArr2;
                    if ("urn:scte:dash:cc:cea-608:2015".equals(fVar2.f18354a)) {
                        n0 n0Var = new n0();
                        n0Var.f18067k = "application/cea-608";
                        int i19 = aVar3.f18323a;
                        StringBuilder sb = new StringBuilder(18);
                        sb.append(i19);
                        sb.append(":cea608");
                        n0Var.f18058a = sb.toString();
                        o0VarArrM = m(fVar2, x, new o0(n0Var));
                        break;
                    }
                    if ("urn:scte:dash:cc:cea-708:2015".equals(fVar2.f18354a)) {
                        n0 n0Var2 = new n0();
                        n0Var2.f18067k = "application/cea-708";
                        int i20 = aVar3.f18323a;
                        StringBuilder sb2 = new StringBuilder(18);
                        sb2.append(i20);
                        sb2.append(":cea708");
                        n0Var2.f18058a = sb2.toString();
                        o0VarArrM = m(fVar2, y, new o0(n0Var2));
                        break;
                    }
                    i18++;
                    iArr2 = iArr;
                    zArr2 = zArr;
                }
                i16++;
                iArr4 = iArr5;
            }
            o0VarArr[i12] = o0VarArrM;
            if (o0VarArrM.length != 0) {
                i13++;
            }
            i12++;
            iArr2 = iArr;
            zArr2 = zArr;
            i6 = 0;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        int size3 = list.size() + i13 + size2;
        l1[] l1VarArr = new l1[size3];
        a[] aVarArr = new a[size3];
        int i21 = 0;
        int i22 = 0;
        while (i21 < size2) {
            int[] iArr7 = iArr6[i21];
            ArrayList arrayList3 = new ArrayList();
            for (int i23 : iArr7) {
                arrayList3.addAll(((com.google.android.exoplayer2.source.dash.manifest.a) list2.get(i23)).f18324c);
            }
            int size4 = arrayList3.size();
            o0[] o0VarArr2 = new o0[size4];
            int i24 = 0;
            while (i24 < size4) {
                int i25 = size2;
                o0 o0Var = ((com.google.android.exoplayer2.source.dash.manifest.m) arrayList3.get(i24)).f18372a;
                o0[][] o0VarArr3 = o0VarArr;
                int iA = gVar.a(o0Var);
                n0 n0VarA = o0Var.a();
                n0VarA.D = iA;
                o0VarArr2[i24] = new o0(n0VarA);
                i24++;
                size2 = i25;
                o0VarArr = o0VarArr3;
            }
            int i26 = size2;
            o0[][] o0VarArr4 = o0VarArr;
            com.google.android.exoplayer2.source.dash.manifest.a aVar4 = (com.google.android.exoplayer2.source.dash.manifest.a) list2.get(iArr7[0]);
            int i27 = aVar4.f18323a;
            String string = i27 != -1 ? Integer.toString(i27) : a1.i(17, i21, "unset:");
            int i28 = i22 + 1;
            if (zArr3[i21]) {
                i4 = i22 + 2;
            } else {
                i4 = i28;
                i28 = -1;
            }
            if (o0VarArr4[i21].length != 0) {
                i5 = i4 + 1;
            } else {
                i5 = i4;
                i4 = -1;
            }
            List list9 = list2;
            l1VarArr[i22] = new l1(string, o0VarArr2);
            int i29 = i22;
            aVarArr[i29] = new a(aVar4.b, 0, iArr7, i29, i28, i4, -1);
            int i30 = -1;
            if (i28 != -1) {
                String strConcat = String.valueOf(string).concat(":emsg");
                n0 n0Var3 = new n0();
                n0Var3.f18058a = strConcat;
                n0Var3.f18067k = "application/x-emsg";
                l1VarArr[i28] = new l1(strConcat, new o0(n0Var3));
                aVarArr[i28] = new a(5, 1, iArr7, i29, -1, -1, -1);
                i30 = -1;
            }
            if (i4 != i30) {
                l1VarArr[i4] = new l1(String.valueOf(string).concat(":cc"), o0VarArr4[i21]);
                aVarArr[i4] = new a(3, 1, iArr7, i29, -1, -1, -1);
            }
            i21++;
            size2 = i26;
            list2 = list9;
            i22 = i5;
            o0VarArr = o0VarArr4;
        }
        int i31 = 0;
        while (i31 < list.size()) {
            com.google.android.exoplayer2.source.dash.manifest.g gVar2 = (com.google.android.exoplayer2.source.dash.manifest.g) list.get(i31);
            n0 n0Var4 = new n0();
            n0Var4.f18058a = gVar2.a();
            n0Var4.f18067k = "application/x-emsg";
            o0 o0Var2 = new o0(n0Var4);
            String strA = gVar2.a();
            StringBuilder sb3 = new StringBuilder(strA.length() + 12);
            sb3.append(strA);
            sb3.append(":");
            sb3.append(i31);
            l1VarArr[i22] = new l1(sb3.toString(), o0Var2);
            aVarArr[i22] = new a(5, 2, new int[0], -1, -1, -1, i31);
            i31++;
            i22++;
        }
        Pair pairCreate = Pair.create(new m1(l1VarArr), aVarArr);
        this.f18273j = (m1) pairCreate.first;
        this.f18274k = (a[]) pairCreate.second;
    }

    public static com.google.android.exoplayer2.source.dash.manifest.f a(String str, List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            com.google.android.exoplayer2.source.dash.manifest.f fVar = (com.google.android.exoplayer2.source.dash.manifest.f) list.get(i2);
            if (str.equals(fVar.f18354a)) {
                return fVar;
            }
        }
        return null;
    }

    public static o0[] m(com.google.android.exoplayer2.source.dash.manifest.f fVar, Pattern pattern, o0 o0Var) {
        String str = fVar.b;
        if (str == null) {
            return new o0[]{o0Var};
        }
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        String[] strArrSplit = str.split(";", -1);
        o0[] o0VarArr = new o0[strArrSplit.length];
        for (int i3 = 0; i3 < strArrSplit.length; i3++) {
            Matcher matcher = pattern.matcher(strArrSplit[i3]);
            if (!matcher.matches()) {
                return new o0[]{o0Var};
            }
            int i4 = Integer.parseInt(matcher.group(1));
            n0 n0VarA = o0Var.a();
            String str2 = o0Var.f18079a;
            StringBuilder sb = new StringBuilder(com.appsflyer.internal.k.b(12, str2));
            sb.append(str2);
            sb.append(":");
            sb.append(i4);
            n0VarA.f18058a = sb.toString();
            n0VarA.C = i4;
            n0VarA.f18059c = matcher.group(2);
            o0VarArr[i3] = new o0(n0VarA);
        }
        return o0VarArr;
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final long b(long j2, v1 v1Var) {
        for (com.google.android.exoplayer2.source.chunk.g gVar : this.r) {
            if (gVar.f18221a == 2) {
                return gVar.f18224e.b(j2, v1Var);
            }
        }
        return j2;
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final long c() {
        return this.t.c();
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final long d(long j2) {
        for (com.google.android.exoplayer2.source.chunk.g gVar : this.r) {
            gVar.B(j2);
        }
        for (l lVar : this.s) {
            int iB = com.google.android.exoplayer2.util.x.b(lVar.f18316c, j2, true);
            lVar.f18320g = iB;
            lVar.f18321h = (lVar.f18317d && iB == lVar.f18316c.length) ? j2 : -9223372036854775807L;
        }
        return j2;
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final boolean e() {
        return this.t.e();
    }

    public final int f(int i2, int[] iArr) {
        int i3 = iArr[i2];
        if (i3 != -1) {
            a[] aVarArr = this.f18274k;
            int i4 = aVarArr[i3].f18262e;
            for (int i5 = 0; i5 < iArr.length; i5++) {
                int i6 = iArr[i5];
                if (i6 == i4 && aVarArr[i6].f18260c == 0) {
                    return i5;
                }
            }
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final long g() {
        return -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final void h(d0 d0Var, long j2) {
        this.q = d0Var;
        d0Var.l(this);
    }

    /* JADX WARN: Code duplicated, block: B:127:0x0243  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [int] */
    /* JADX WARN: Type inference failed for: r6v6, types: [int] */
    @Override // com.google.android.exoplayer2.source.e0
    public final long i(p[] pVarArr, boolean[] zArr, e1[] e1VarArr, boolean[] zArr2, long j2) throws Throwable {
        int i2;
        boolean z;
        int[] iArr;
        int i3;
        int[] iArr2;
        boolean z2;
        ?? r6;
        l1 l1VarA;
        l1 l1VarA2;
        int i4;
        int i5;
        n nVar;
        boolean z3;
        int[] iArr3 = new int[pVarArr.length];
        int i6 = 0;
        while (true) {
            i2 = -1;
            if (i6 >= pVarArr.length) {
                break;
            }
            p pVar = pVarArr[i6];
            if (pVar != null) {
                iArr3[i6] = this.f18273j.b(pVar.k());
            } else {
                iArr3[i6] = -1;
            }
            i6++;
        }
        for (int i7 = 0; i7 < pVarArr.length; i7++) {
            if (pVarArr[i7] == null || !zArr[i7]) {
                e1 e1Var = e1VarArr[i7];
                if (e1Var instanceof com.google.android.exoplayer2.source.chunk.g) {
                    ((com.google.android.exoplayer2.source.chunk.g) e1Var).A(this);
                } else if (e1Var instanceof com.google.android.exoplayer2.source.chunk.f) {
                    com.google.android.exoplayer2.source.chunk.f fVar = (com.google.android.exoplayer2.source.chunk.f) e1Var;
                    boolean[] zArr3 = fVar.f18220e.f18223d;
                    int i8 = fVar.f18218c;
                    com.google.android.exoplayer2.util.c.i(zArr3[i8]);
                    zArr3[i8] = false;
                }
                e1VarArr[i7] = null;
            }
        }
        int i9 = 0;
        while (true) {
            z = true;
            if (i9 >= pVarArr.length) {
                break;
            }
            e1 e1Var2 = e1VarArr[i9];
            if ((e1Var2 instanceof r) || (e1Var2 instanceof com.google.android.exoplayer2.source.chunk.f)) {
                int iF = f(i9, iArr3);
                if (iF == -1) {
                    z3 = e1VarArr[i9] instanceof r;
                } else {
                    e1 e1Var3 = e1VarArr[i9];
                    z3 = (e1Var3 instanceof com.google.android.exoplayer2.source.chunk.f) && ((com.google.android.exoplayer2.source.chunk.f) e1Var3).f18217a == e1VarArr[iF];
                }
                if (!z3) {
                    e1 e1Var4 = e1VarArr[i9];
                    if (e1Var4 instanceof com.google.android.exoplayer2.source.chunk.f) {
                        com.google.android.exoplayer2.source.chunk.f fVar2 = (com.google.android.exoplayer2.source.chunk.f) e1Var4;
                        boolean[] zArr4 = fVar2.f18220e.f18223d;
                        int i10 = fVar2.f18218c;
                        com.google.android.exoplayer2.util.c.i(zArr4[i10]);
                        zArr4[i10] = false;
                    }
                    e1VarArr[i9] = null;
                }
            }
            i9++;
        }
        int i11 = 0;
        while (i11 < pVarArr.length) {
            p pVar2 = pVarArr[i11];
            if (pVar2 == null) {
                i3 = i11;
                iArr2 = iArr3;
                z2 = z;
            } else {
                e1 e1Var5 = e1VarArr[i11];
                if (e1Var5 == null) {
                    zArr2[i11] = z;
                    a aVar = this.f18274k[iArr3[i11]];
                    int i12 = aVar.f18260c;
                    if (i12 == 0) {
                        int i13 = aVar.f18263f;
                        boolean z4 = i13 != i2 ? z : false;
                        if (z4) {
                            l1VarA = this.f18273j.a(i13);
                            r6 = z;
                        } else {
                            r6 = 0;
                            l1VarA = null;
                        }
                        int i14 = aVar.f18264g;
                        boolean z5 = i14 != i2 ? z : false;
                        if (z5) {
                            l1VarA2 = this.f18273j.a(i14);
                            i4 = r6 + l1VarA2.f18629a;
                        } else {
                            l1VarA2 = null;
                            i4 = r6;
                        }
                        boolean z6 = z;
                        o0[] o0VarArr = new o0[i4];
                        int[] iArr4 = new int[i4];
                        if (z4) {
                            o0VarArr[0] = l1VarA.f18630c[0];
                            iArr4[0] = 5;
                            i5 = z6 ? 1 : 0;
                        } else {
                            i5 = 0;
                        }
                        ArrayList arrayList = new ArrayList();
                        if (z5) {
                            for (int i15 = 0; i15 < l1VarA2.f18629a; i15++) {
                                o0 o0Var = l1VarA2.f18630c[i15];
                                o0VarArr[i5] = o0Var;
                                iArr4[i5] = 3;
                                arrayList.add(o0Var);
                                i5 += z6 ? 1 : 0;
                            }
                        }
                        if (this.u.f18333d && z4) {
                            o oVar = this.f18276m;
                            nVar = new n(oVar, oVar.f18397a);
                        } else {
                            nVar = null;
                        }
                        h hVar = this.b;
                        i0 i0Var = this.f18271h;
                        com.google.android.exoplayer2.source.dash.manifest.c cVar = this.u;
                        androidx.appcompat.view.f fVar3 = this.f18269f;
                        int i16 = this.v;
                        int[] iArr5 = aVar.f18259a;
                        int i17 = aVar.b;
                        long j3 = this.f18270g;
                        i3 = i11;
                        q qVar = this.f18266c;
                        com.google.android.exoplayer2.upstream.j jVarCreateDataSource = hVar.f18294a.createDataSource();
                        if (qVar != null) {
                            jVarCreateDataSource.C(qVar);
                        }
                        n nVar2 = nVar;
                        iArr2 = iArr3;
                        z2 = true;
                        com.google.android.exoplayer2.source.chunk.g gVar = new com.google.android.exoplayer2.source.chunk.g(aVar.b, iArr4, o0VarArr, new k(i0Var, cVar, fVar3, i16, iArr5, pVar2, i17, jVarCreateDataSource, j3, z4, arrayList, nVar), this, this.f18272i, j2, this.f18267d, this.p, this.f18268e, this.o);
                        synchronized (this) {
                            this.n.put(gVar, nVar2);
                        }
                        e1VarArr[i3] = gVar;
                    } else {
                        i3 = i11;
                        iArr2 = iArr3;
                        z2 = z;
                        if (i12 == 2) {
                            e1VarArr[i3] = new l((com.google.android.exoplayer2.source.dash.manifest.g) this.w.get(aVar.f18261d), pVar2.k().f18630c[0], this.u.f18333d);
                        }
                    }
                } else {
                    i3 = i11;
                    iArr2 = iArr3;
                    z2 = z;
                    if (e1Var5 instanceof com.google.android.exoplayer2.source.chunk.g) {
                        ((k) ((com.google.android.exoplayer2.source.chunk.g) e1Var5).f18224e).f18310i = pVar2;
                    }
                }
            }
            i11 = i3 + 1;
            z = z2;
            iArr3 = iArr2;
            i2 = -1;
        }
        int[] iArr6 = iArr3;
        boolean z7 = z;
        int i18 = 0;
        while (i18 < pVarArr.length) {
            if (e1VarArr[i18] != null || pVarArr[i18] == null) {
                iArr = iArr6;
            } else {
                a aVar2 = this.f18274k[iArr6[i18]];
                if (aVar2.f18260c == z7) {
                    iArr = iArr6;
                    int iF2 = f(i18, iArr);
                    if (iF2 == -1) {
                        e1VarArr[i18] = new r();
                    } else {
                        com.google.android.exoplayer2.source.chunk.g gVar2 = (com.google.android.exoplayer2.source.chunk.g) e1VarArr[iF2];
                        int i19 = aVar2.b;
                        boolean[] zArr5 = gVar2.f18223d;
                        d1[] d1VarArr = gVar2.n;
                        int i20 = 0;
                        while (true) {
                            if (i20 >= d1VarArr.length) {
                                kotlinx.io.a.z();
                                return 0L;
                            }
                            if (gVar2.b[i20] == i19) {
                                com.google.android.exoplayer2.util.c.i(zArr5[i20] ^ z7);
                                zArr5[i20] = z7;
                                d1VarArr[i20].A(j2, z7);
                                e1VarArr[i18] = new com.google.android.exoplayer2.source.chunk.f(gVar2, gVar2, d1VarArr[i20], i20);
                                break;
                            }
                            i20++;
                        }
                    }
                } else {
                    iArr = iArr6;
                }
            }
            i18++;
            iArr6 = iArr;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (e1 e1Var6 : e1VarArr) {
            if (e1Var6 instanceof com.google.android.exoplayer2.source.chunk.g) {
                arrayList2.add((com.google.android.exoplayer2.source.chunk.g) e1Var6);
            } else if (e1Var6 instanceof l) {
                arrayList3.add((l) e1Var6);
            }
        }
        com.google.android.exoplayer2.source.chunk.g[] gVarArr = new com.google.android.exoplayer2.source.chunk.g[arrayList2.size()];
        this.r = gVarArr;
        arrayList2.toArray(gVarArr);
        l[] lVarArr = new l[arrayList3.size()];
        this.s = lVarArr;
        arrayList3.toArray(lVarArr);
        com.moengage.core.internal.utils.a aVar3 = this.f18275l;
        com.google.android.exoplayer2.source.chunk.g[] gVarArr2 = this.r;
        aVar3.getClass();
        this.t = new i.c(gVarArr2, 27);
        return j2;
    }

    @Override // com.google.android.exoplayer2.source.f1
    public final void j(g1 g1Var) {
        this.q.j(this);
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final void k() {
        this.f18271h.a();
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final void o(long j2) {
        for (com.google.android.exoplayer2.source.chunk.g gVar : this.r) {
            gVar.o(j2);
        }
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final boolean p(long j2) {
        return this.t.p(j2);
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final m1 r() {
        return this.f18273j;
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final long s() {
        return this.t.s();
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final void w(long j2) {
        this.t.w(j2);
    }
}
