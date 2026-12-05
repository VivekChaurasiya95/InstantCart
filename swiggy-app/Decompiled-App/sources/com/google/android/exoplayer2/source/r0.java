package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.v1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class r0 implements e0, d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0[] f18657a;
    public final IdentityHashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.moengage.core.internal.utils.a f18658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f18659d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f18660e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d0 f18661f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public m1 f18662g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public e0[] f18663h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public i.c f18664i;

    public r0(com.moengage.core.internal.utils.a aVar, long[] jArr, e0... e0VarArr) {
        this.f18658c = aVar;
        this.f18657a = e0VarArr;
        aVar.getClass();
        this.f18664i = new i.c(new g1[0], 27);
        this.b = new IdentityHashMap();
        this.f18663h = new e0[0];
        for (int i2 = 0; i2 < e0VarArr.length; i2++) {
            long j2 = jArr[i2];
            if (j2 != 0) {
                this.f18657a[i2] = new p0(e0VarArr[i2], j2);
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final long b(long j2, v1 v1Var) {
        e0[] e0VarArr = this.f18663h;
        return (e0VarArr.length > 0 ? e0VarArr[0] : this.f18657a[0]).b(j2, v1Var);
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final long c() {
        return this.f18664i.c();
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final long d(long j2) {
        long jD = this.f18663h[0].d(j2);
        int i2 = 1;
        while (true) {
            e0[] e0VarArr = this.f18663h;
            if (i2 >= e0VarArr.length) {
                return jD;
            }
            if (e0VarArr[i2].d(jD) != jD) {
                defpackage.e.f("Unexpected child seekToUs result.");
                return 0L;
            }
            i2++;
        }
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final boolean e() {
        return this.f18664i.e();
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final long g() {
        long j2;
        e0 e0Var;
        e0[] e0VarArr = this.f18663h;
        int length = e0VarArr.length;
        long j3 = -9223372036854775807L;
        long j4 = -9223372036854775807L;
        int i2 = 0;
        while (i2 < length) {
            e0 e0Var2 = e0VarArr[i2];
            long jG = e0Var2.g();
            if (jG == j3) {
                j2 = j3;
                if (j4 != j2 && e0Var2.d(j4) != j4) {
                    defpackage.e.f("Unexpected child seekToUs result.");
                    return 0L;
                }
            } else if (j4 == j3) {
                e0[] e0VarArr2 = this.f18663h;
                int length2 = e0VarArr2.length;
                int i3 = 0;
                while (true) {
                    j2 = j3;
                    if (i3 >= length2 || (e0Var = e0VarArr2[i3]) == e0Var2) {
                        break;
                    }
                    if (e0Var.d(jG) != jG) {
                        defpackage.e.f("Unexpected child seekToUs result.");
                        return 0L;
                    }
                    i3++;
                    j3 = j2;
                }
                j4 = jG;
            } else {
                j2 = j3;
                if (jG != j4) {
                    defpackage.e.f("Conflicting discontinuities.");
                    return 0L;
                }
            }
            i2++;
            j3 = j2;
        }
        return j4;
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final void h(d0 d0Var, long j2) {
        this.f18661f = d0Var;
        ArrayList arrayList = this.f18659d;
        e0[] e0VarArr = this.f18657a;
        Collections.addAll(arrayList, e0VarArr);
        for (e0 e0Var : e0VarArr) {
            e0Var.h(this, j2);
        }
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final long i(com.google.android.exoplayer2.trackselection.p[] pVarArr, boolean[] zArr, e1[] e1VarArr, boolean[] zArr2, long j2) {
        HashMap map;
        IdentityHashMap identityHashMap;
        e0[] e0VarArr;
        int[] iArr = new int[pVarArr.length];
        int[] iArr2 = new int[pVarArr.length];
        int i2 = 0;
        while (true) {
            int length = pVarArr.length;
            map = this.f18660e;
            identityHashMap = this.b;
            e0VarArr = this.f18657a;
            if (i2 >= length) {
                break;
            }
            e1 e1Var = e1VarArr[i2];
            Integer num = e1Var == null ? null : (Integer) identityHashMap.get(e1Var);
            iArr[i2] = num == null ? -1 : num.intValue();
            iArr2[i2] = -1;
            com.google.android.exoplayer2.trackselection.p pVar = pVarArr[i2];
            if (pVar != null) {
                l1 l1Var = (l1) map.get(pVar.k());
                l1Var.getClass();
                for (int i3 = 0; i3 < e0VarArr.length; i3++) {
                    if (e0VarArr[i3].r().b(l1Var) != -1) {
                        iArr2[i2] = i3;
                        break;
                    }
                }
            }
            i2++;
        }
        identityHashMap.clear();
        int length2 = pVarArr.length;
        e1[] e1VarArr2 = new e1[length2];
        e1[] e1VarArr3 = new e1[pVarArr.length];
        com.google.android.exoplayer2.trackselection.p[] pVarArr2 = new com.google.android.exoplayer2.trackselection.p[pVarArr.length];
        ArrayList arrayList = new ArrayList(e0VarArr.length);
        long j3 = j2;
        int i4 = 0;
        while (i4 < e0VarArr.length) {
            int i5 = 0;
            while (i5 < pVarArr.length) {
                e1VarArr3[i5] = iArr[i5] == i4 ? e1VarArr[i5] : null;
                if (iArr2[i5] == i4) {
                    com.google.android.exoplayer2.trackselection.p pVar2 = pVarArr[i5];
                    pVar2.getClass();
                    l1 l1Var2 = (l1) map.get(pVar2.k());
                    l1Var2.getClass();
                    pVarArr2[i5] = new o0(pVar2, l1Var2);
                } else {
                    pVarArr2[i5] = null;
                }
                i5++;
                iArr = iArr;
                iArr2 = iArr2;
            }
            int[] iArr3 = iArr;
            int[] iArr4 = iArr2;
            ArrayList arrayList2 = arrayList;
            e1[] e1VarArr4 = e1VarArr3;
            int i6 = i4;
            long jI = e0VarArr[i4].i(pVarArr2, zArr, e1VarArr4, zArr2, j3);
            if (i6 == 0) {
                j3 = jI;
            } else if (jI != j3) {
                defpackage.e.f("Children enabled at different positions.");
                return 0L;
            }
            boolean z = false;
            for (int i7 = 0; i7 < pVarArr.length; i7++) {
                if (iArr4[i7] == i6) {
                    e1 e1Var2 = e1VarArr4[i7];
                    e1Var2.getClass();
                    e1VarArr2[i7] = e1VarArr4[i7];
                    identityHashMap.put(e1Var2, Integer.valueOf(i6));
                    z = true;
                } else if (iArr3[i7] == i6) {
                    com.google.android.exoplayer2.util.c.i(e1VarArr4[i7] == null);
                }
            }
            if (z) {
                arrayList2.add(e0VarArr[i6]);
            }
            i4 = i6 + 1;
            arrayList = arrayList2;
            e1VarArr3 = e1VarArr4;
            iArr = iArr3;
            iArr2 = iArr4;
        }
        System.arraycopy(e1VarArr2, 0, e1VarArr, 0, length2);
        e0[] e0VarArr2 = (e0[]) arrayList.toArray(new e0[0]);
        this.f18663h = e0VarArr2;
        this.f18658c.getClass();
        this.f18664i = new i.c(e0VarArr2, 27);
        return j3;
    }

    @Override // com.google.android.exoplayer2.source.f1
    public final void j(g1 g1Var) {
        d0 d0Var = this.f18661f;
        d0Var.getClass();
        d0Var.j(this);
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final void k() {
        for (e0 e0Var : this.f18657a) {
            e0Var.k();
        }
    }

    @Override // com.google.android.exoplayer2.source.d0
    public final void l(e0 e0Var) {
        ArrayList arrayList = this.f18659d;
        arrayList.remove(e0Var);
        if (arrayList.isEmpty()) {
            e0[] e0VarArr = this.f18657a;
            int i2 = 0;
            for (e0 e0Var2 : e0VarArr) {
                i2 += e0Var2.r().f18639a;
            }
            l1[] l1VarArr = new l1[i2];
            int i3 = 0;
            for (int i4 = 0; i4 < e0VarArr.length; i4++) {
                m1 m1VarR = e0VarArr[i4].r();
                int i5 = m1VarR.f18639a;
                int i6 = 0;
                while (i6 < i5) {
                    l1 l1VarA = m1VarR.a(i6);
                    String str = l1VarA.b;
                    StringBuilder sb = new StringBuilder(com.appsflyer.internal.k.b(12, str));
                    sb.append(i4);
                    sb.append(":");
                    sb.append(str);
                    l1 l1Var = new l1(sb.toString(), l1VarA.f18630c);
                    this.f18660e.put(l1Var, l1VarA);
                    l1VarArr[i3] = l1Var;
                    i6++;
                    i3++;
                }
            }
            this.f18662g = new m1(l1VarArr);
            d0 d0Var = this.f18661f;
            d0Var.getClass();
            d0Var.l(this);
        }
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final void o(long j2) {
        for (e0 e0Var : this.f18663h) {
            e0Var.o(j2);
        }
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final boolean p(long j2) {
        ArrayList arrayList = this.f18659d;
        if (arrayList.isEmpty()) {
            return this.f18664i.p(j2);
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((e0) arrayList.get(i2)).p(j2);
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final m1 r() {
        m1 m1Var = this.f18662g;
        m1Var.getClass();
        return m1Var;
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final long s() {
        return this.f18664i.s();
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final void w(long j2) {
        this.f18664i.w(j2);
    }
}
