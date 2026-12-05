package com.google.android.exoplayer2;

import android.util.Pair;
import android.util.SparseArray;
import com.google.common.collect.ImmutableList;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.exoplayer2.source.e0 f16846a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.exoplayer2.source.e1[] f16847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f16848d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f16849e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b1 f16850f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f16851g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean[] f16852h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e[] f16853i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.exoplayer2.trackselection.n f16854j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.camera.core.imagecapture.n f16855k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public a1 f16856l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.google.android.exoplayer2.source.m1 f16857m;
    public com.google.android.exoplayer2.trackselection.x n;
    public long o;

    public a1(e[] eVarArr, long j2, com.google.android.exoplayer2.trackselection.n nVar, com.google.android.exoplayer2.upstream.n nVar2, androidx.camera.core.imagecapture.n nVar3, b1 b1Var, com.google.android.exoplayer2.trackselection.x xVar) {
        this.f16853i = eVarArr;
        this.o = j2;
        this.f16854j = nVar;
        this.f16855k = nVar3;
        com.google.android.exoplayer2.source.h0 h0Var = b1Var.f17085a;
        this.b = h0Var.f18409a;
        this.f16850f = b1Var;
        this.f16857m = com.google.android.exoplayer2.source.m1.f18638d;
        this.n = xVar;
        this.f16847c = new com.google.android.exoplayer2.source.e1[eVarArr.length];
        this.f16852h = new boolean[eVarArr.length];
        long j3 = b1Var.b;
        long j4 = b1Var.f17087d;
        nVar3.getClass();
        Pair pair = (Pair) h0Var.f18409a;
        Object obj = pair.first;
        com.google.android.exoplayer2.source.h0 h0VarB = h0Var.b(pair.second);
        g1 g1Var = (g1) ((HashMap) nVar3.f1375e).get(obj);
        g1Var.getClass();
        ((HashSet) nVar3.f1380j).add(g1Var);
        f1 f1Var = (f1) ((HashMap) nVar3.f1379i).get(g1Var);
        if (f1Var != null) {
            ((com.google.android.exoplayer2.source.a) f1Var.f17814a).k(f1Var.b);
        }
        g1Var.f17820c.add(h0VarB);
        com.google.android.exoplayer2.source.e0 e0VarC = g1Var.f17819a.c(h0VarB, nVar2, j3);
        ((IdentityHashMap) nVar3.f1374d).put(e0VarC, g1Var);
        nVar3.c();
        this.f16846a = j4 != -9223372036854775807L ? new com.google.android.exoplayer2.source.c(e0VarC, true, 0L, j4) : e0VarC;
    }

    public final long a(com.google.android.exoplayer2.trackselection.x xVar, long j2, boolean z, boolean[] zArr) {
        e[] eVarArr;
        com.google.android.exoplayer2.source.e1[] e1VarArr;
        int i2 = 0;
        while (true) {
            boolean z2 = true;
            if (i2 >= xVar.f19314a) {
                break;
            }
            if (z || !xVar.a(this.n, i2)) {
                z2 = false;
            }
            this.f16852h[i2] = z2;
            i2++;
        }
        int i3 = 0;
        while (true) {
            eVarArr = this.f16853i;
            int length = eVarArr.length;
            e1VarArr = this.f16847c;
            if (i3 >= length) {
                break;
            }
            if (eVarArr[i3].f17178a == -2) {
                e1VarArr[i3] = null;
            }
            i3++;
        }
        b();
        this.n = xVar;
        c();
        long jI = this.f16846a.i(xVar.f19315c, this.f16852h, this.f16847c, zArr, j2);
        for (int i4 = 0; i4 < eVarArr.length; i4++) {
            if (eVarArr[i4].f17178a == -2 && this.n.b(i4)) {
                e1VarArr[i4] = new com.google.android.exoplayer2.source.r();
            }
        }
        this.f16849e = false;
        for (int i5 = 0; i5 < e1VarArr.length; i5++) {
            if (e1VarArr[i5] != null) {
                com.google.android.exoplayer2.util.c.i(xVar.b(i5));
                if (eVarArr[i5].f17178a != -2) {
                    this.f16849e = true;
                }
            } else {
                com.google.android.exoplayer2.util.c.i(xVar.f19315c[i5] == null);
            }
        }
        return jI;
    }

    public final void b() {
        if (this.f16856l != null) {
            return;
        }
        int i2 = 0;
        while (true) {
            com.google.android.exoplayer2.trackselection.x xVar = this.n;
            if (i2 >= xVar.f19314a) {
                return;
            }
            boolean zB = xVar.b(i2);
            com.google.android.exoplayer2.trackselection.p pVar = this.n.f19315c[i2];
            if (zB && pVar != null) {
                pVar.disable();
            }
            i2++;
        }
    }

    public final void c() {
        if (this.f16856l != null) {
            return;
        }
        int i2 = 0;
        while (true) {
            com.google.android.exoplayer2.trackselection.x xVar = this.n;
            if (i2 >= xVar.f19314a) {
                return;
            }
            boolean zB = xVar.b(i2);
            com.google.android.exoplayer2.trackselection.p pVar = this.n.f19315c[i2];
            if (zB && pVar != null) {
                pVar.m();
            }
            i2++;
        }
    }

    public final long d() {
        if (!this.f16848d) {
            return this.f16850f.b;
        }
        long jS = this.f16849e ? this.f16846a.s() : Long.MIN_VALUE;
        return jS == Long.MIN_VALUE ? this.f16850f.f17088e : jS;
    }

    public final long e() {
        return this.f16850f.b + this.o;
    }

    public final void f() {
        b();
        com.google.android.exoplayer2.source.e0 e0Var = this.f16846a;
        try {
            boolean z = e0Var instanceof com.google.android.exoplayer2.source.c;
            androidx.camera.core.imagecapture.n nVar = this.f16855k;
            if (z) {
                nVar.h(((com.google.android.exoplayer2.source.c) e0Var).f18178a);
            } else {
                nVar.h(e0Var);
            }
        } catch (RuntimeException e2) {
            com.google.android.exoplayer2.util.b.d("MediaPeriodHolder", "Period release failed.", e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:276:0x05f6  */
    /* JADX WARN: Multi-variable type inference failed */
    public final com.google.android.exoplayer2.trackselection.x g(float f2, c2 c2Var) {
        boolean z;
        String str;
        int i2;
        int i3;
        int i4;
        boolean z2;
        int i5;
        int i6;
        int i7;
        long[][] jArr;
        com.google.android.exoplayer2.source.m1[] m1VarArr;
        Object obj;
        SparseArray sparseArray;
        int i8;
        int i9;
        int i10;
        int[] iArr;
        com.google.android.exoplayer2.source.l1 l1Var;
        int[] iArr2;
        int[] iArr3;
        com.google.android.exoplayer2.source.m1 m1Var = this.f16857m;
        com.google.android.exoplayer2.trackselection.n nVar = this.f16854j;
        nVar.getClass();
        e[] eVarArr = this.f16853i;
        int i11 = 1;
        int[] iArr4 = new int[eVarArr.length + 1];
        int length = eVarArr.length + 1;
        com.google.android.exoplayer2.source.l1[][] l1VarArr = new com.google.android.exoplayer2.source.l1[length][];
        int[][][] iArr5 = new int[eVarArr.length + 1][][];
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13++) {
            int i14 = m1Var.f18639a;
            l1VarArr[i13] = new com.google.android.exoplayer2.source.l1[i14];
            iArr5[i13] = new int[i14][];
        }
        int length2 = eVarArr.length;
        int[] iArr6 = new int[length2];
        for (int i15 = 0; i15 < length2; i15++) {
            iArr6[i15] = eVarArr[i15].y();
        }
        int i16 = 0;
        while (i16 < m1Var.f18639a) {
            com.google.android.exoplayer2.source.l1 l1VarA = m1Var.a(i16);
            o0[] o0VarArr = l1VarA.f18630c;
            int i17 = l1VarA.f18629a;
            int i18 = com.google.android.exoplayer2.util.m.h(o0VarArr[i12].f18089l) == 5 ? i11 : i12;
            int length3 = eVarArr.length;
            int i19 = i11;
            int i20 = i19;
            int i21 = i12;
            int i22 = i21;
            while (i22 < eVarArr.length) {
                e eVar = eVarArr[i22];
                com.google.android.exoplayer2.source.m1 m1Var2 = m1Var;
                int[] iArr7 = iArr4;
                int i23 = i21;
                int iMax = i23;
                while (i23 < i17) {
                    int i24 = i23;
                    iMax = Math.max(iMax, eVar.x(o0VarArr[i24]) & 7);
                    i23 = i24 + 1;
                }
                int i25 = iArr7[i22] == 0 ? i19 : i21;
                if (iMax > i12 || (iMax == i12 && i18 != 0 && i20 == 0 && i25 != 0)) {
                    i20 = i25;
                    i12 = iMax;
                    length3 = i22;
                }
                i22++;
                m1Var = m1Var2;
                iArr4 = iArr7;
            }
            com.google.android.exoplayer2.source.m1 m1Var3 = m1Var;
            int[] iArr8 = iArr4;
            if (length3 == eVarArr.length) {
                iArr3 = new int[i17];
            } else {
                e eVar2 = eVarArr[length3];
                int[] iArr9 = new int[i17];
                for (int i26 = i21; i26 < i17; i26++) {
                    iArr9[i26] = eVar2.x(o0VarArr[i26]);
                }
                iArr3 = iArr9;
            }
            int i27 = iArr8[length3];
            l1VarArr[length3][i27] = l1VarA;
            iArr5[length3][i27] = iArr3;
            iArr8[length3] = i27 + 1;
            i16++;
            i12 = i21;
            i11 = i19;
            m1Var = m1Var3;
            iArr4 = iArr8;
        }
        int[] iArr10 = iArr4;
        int i28 = i11;
        int i29 = i12;
        com.google.android.exoplayer2.source.m1[] m1VarArr2 = new com.google.android.exoplayer2.source.m1[eVarArr.length];
        String[] strArr = new String[eVarArr.length];
        int[] iArr11 = new int[eVarArr.length];
        for (int i30 = i29; i30 < eVarArr.length; i30++) {
            int i31 = iArr10[i30];
            m1VarArr2[i30] = new com.google.android.exoplayer2.source.m1((com.google.android.exoplayer2.source.l1[]) com.google.android.exoplayer2.util.x.F(i31, l1VarArr[i30]));
            iArr5[i30] = (int[][]) com.google.android.exoplayer2.util.x.F(i31, iArr5[i30]);
            strArr[i30] = eVarArr[i30].h();
            iArr11[i30] = eVarArr[i30].f17178a;
        }
        com.google.android.exoplayer2.source.m1 m1Var4 = new com.google.android.exoplayer2.source.m1((com.google.android.exoplayer2.source.l1[]) com.google.android.exoplayer2.util.x.F(iArr10[eVarArr.length], l1VarArr[eVarArr.length]));
        com.google.android.exoplayer2.trackselection.r rVar = new com.google.android.exoplayer2.trackselection.r(iArr11, m1VarArr2, iArr6, iArr5, m1Var4);
        com.google.android.exoplayer2.trackselection.g gVar = (com.google.android.exoplayer2.trackselection.g) nVar.f19281d.get();
        int i32 = rVar.f19283a;
        com.google.android.exoplayer2.trackselection.o[] oVarArr = new com.google.android.exoplayer2.trackselection.o[i32];
        int i33 = 2;
        Pair pairE = com.google.android.exoplayer2.trackselection.n.e(2, rVar, iArr5, new androidx.camera.camera2.interop.d(26, gVar, iArr6), new androidx.camera.camera2.internal.d2(15));
        if (pairE != null) {
            oVarArr[((Integer) pairE.second).intValue()] = (com.google.android.exoplayer2.trackselection.o) pairE.first;
        }
        int i34 = i29;
        while (true) {
            if (i34 >= i32) {
                z = i29;
                break;
            }
            if (2 == iArr11[i34] && m1VarArr2[i34].f18639a > 0) {
                z = i28;
                break;
            }
            i34++;
        }
        Pair pairE2 = com.google.android.exoplayer2.trackselection.n.e(i28, rVar, iArr5, new com.google.android.exoplayer2.trackselection.d(gVar, z), new androidx.camera.camera2.internal.d2(16));
        if (pairE2 != null) {
            oVarArr[((Integer) pairE2.second).intValue()] = (com.google.android.exoplayer2.trackselection.o) pairE2.first;
        }
        if (pairE2 == null) {
            str = null;
        } else {
            com.google.android.exoplayer2.trackselection.o oVar = (com.google.android.exoplayer2.trackselection.o) pairE2.first;
            str = oVar.f19282a.f18630c[oVar.b[i29]].f18080c;
        }
        int i35 = 3;
        Pair pairE3 = com.google.android.exoplayer2.trackselection.n.e(3, rVar, iArr5, new androidx.camera.camera2.interop.d(27, gVar, str), new androidx.camera.camera2.internal.d2(17));
        if (pairE3 != null) {
            oVarArr[((Integer) pairE3.second).intValue()] = (com.google.android.exoplayer2.trackselection.o) pairE3.first;
        }
        int i36 = i29;
        while (i36 < i32) {
            int i37 = iArr11[i36];
            if (i37 == i33 || i37 == 1 || i37 == i35) {
                i10 = i36;
                iArr = iArr11;
            } else {
                com.google.android.exoplayer2.source.m1 m1Var5 = m1VarArr2[i36];
                int[][] iArr12 = iArr5[i36];
                com.google.android.exoplayer2.source.l1 l1Var2 = null;
                com.google.android.exoplayer2.trackselection.f fVar = null;
                int i38 = i29;
                int i39 = i38;
                while (i38 < m1Var5.f18639a) {
                    com.google.android.exoplayer2.source.l1 l1VarA2 = m1Var5.a(i38);
                    int[] iArr13 = iArr12[i38];
                    int i40 = i36;
                    com.google.android.exoplayer2.trackselection.f fVar2 = fVar;
                    int i41 = i39;
                    com.google.android.exoplayer2.source.l1 l1Var3 = l1Var2;
                    int i42 = i29;
                    while (i42 < l1VarA2.f18629a) {
                        com.google.android.exoplayer2.source.m1 m1Var6 = m1Var5;
                        if (com.google.android.exoplayer2.trackselection.n.b(iArr13[i42], gVar.J)) {
                            l1Var = l1VarA2;
                            com.google.android.exoplayer2.trackselection.f fVar3 = new com.google.android.exoplayer2.trackselection.f(l1VarA2.f18630c[i42], iArr13[i42]);
                            if (fVar2 != null) {
                                iArr2 = iArr11;
                                if (com.google.common.collect.h0.f23044a.c(fVar3.b, fVar2.b).c(fVar3.f19255a, fVar2.f19255a).e() > 0) {
                                }
                            } else {
                                iArr2 = iArr11;
                            }
                            fVar2 = fVar3;
                            i41 = i42;
                            l1Var3 = l1Var;
                        } else {
                            l1Var = l1VarA2;
                            iArr2 = iArr11;
                        }
                        i42++;
                        m1Var5 = m1Var6;
                        l1VarA2 = l1Var;
                        iArr11 = iArr2;
                    }
                    i38++;
                    l1Var2 = l1Var3;
                    i39 = i41;
                    i36 = i40;
                    fVar = fVar2;
                }
                i10 = i36;
                iArr = iArr11;
                oVarArr[i10] = l1Var2 == null ? null : new com.google.android.exoplayer2.trackselection.o(i29, l1Var2, new int[]{i39});
            }
            i36 = i10 + 1;
            iArr11 = iArr;
            i29 = 0;
            i33 = 2;
            i35 = 3;
        }
        int[] iArr14 = iArr11;
        Object obj2 = null;
        SparseArray sparseArray2 = new SparseArray();
        for (int i43 = 0; i43 < i32; i43++) {
            com.google.android.exoplayer2.source.m1 m1Var7 = m1VarArr2[i43];
            for (int i44 = 0; i44 < m1Var7.f18639a; i44++) {
                com.google.android.exoplayer2.trackselection.n.c(sparseArray2, (com.google.android.exoplayer2.trackselection.t) gVar.x.f19289a.get(m1Var7.a(i44)), i43);
            }
        }
        int i45 = 0;
        while (true) {
            i2 = m1Var4.f18639a;
            if (i45 >= i2) {
                break;
            }
            com.google.android.exoplayer2.trackselection.n.c(sparseArray2, (com.google.android.exoplayer2.trackselection.t) gVar.x.f19289a.get(m1Var4.a(i45)), -1);
            i45++;
        }
        int i46 = 0;
        while (i46 < sparseArray2.size()) {
            Pair pair = (Pair) sparseArray2.valueAt(i46);
            int iKeyAt = sparseArray2.keyAt(i46);
            com.google.android.exoplayer2.trackselection.t tVar = (com.google.android.exoplayer2.trackselection.t) pair.first;
            int iIntValue = ((Integer) pair.second).intValue();
            int i47 = 0;
            while (i47 < i32) {
                if (iIntValue == i47) {
                    sparseArray = sparseArray2;
                    i8 = i46;
                    i9 = iIntValue;
                    oVarArr[i47] = new com.google.android.exoplayer2.trackselection.o(0, tVar.f19288a, com.google.common.primitives.a.e(tVar.b));
                } else {
                    sparseArray = sparseArray2;
                    i8 = i46;
                    i9 = iIntValue;
                    if (iArr14[i47] == iKeyAt) {
                        oVarArr[i47] = null;
                    }
                }
                i47++;
                sparseArray2 = sparseArray;
                i46 = i8;
                iIntValue = i9;
            }
            i46++;
        }
        for (int i48 = 0; i48 < i32; i48++) {
            com.google.android.exoplayer2.source.m1 m1Var8 = m1VarArr2[i48];
            Map map = (Map) gVar.M.get(i48);
            if (map != null && map.containsKey(m1Var8)) {
                com.google.android.exoplayer2.source.m1 m1Var9 = m1VarArr2[i48];
                Map map2 = (Map) gVar.M.get(i48);
                if (map2 != null) {
                }
                oVarArr[i48] = null;
            }
        }
        for (int i49 = 0; i49 < i32; i49++) {
            int i50 = iArr14[i49];
            if (gVar.N.get(i49) || gVar.y.contains(Integer.valueOf(i50))) {
                oVarArr[i49] = null;
            }
        }
        in.swiggy.android.commonsui.ui.fragment.e eVar3 = nVar.f19280c;
        com.google.android.exoplayer2.upstream.q qVar = nVar.b;
        qVar.getClass();
        ArrayList arrayList = new ArrayList();
        int i51 = 0;
        while (i51 < oVarArr.length) {
            com.google.android.exoplayer2.trackselection.o oVar2 = oVarArr[i51];
            if (oVar2 == null || oVar2.b.length <= 1) {
                obj = obj2;
                arrayList.add(obj);
            } else {
                int i52 = ImmutableList.b;
                com.google.common.collect.l0 l0Var = new com.google.common.collect.l0();
                l0Var.I(new com.google.android.exoplayer2.trackselection.a(0L, 0L));
                arrayList.add(l0Var);
                obj = obj2;
            }
            i51++;
            obj2 = obj;
        }
        int length4 = oVarArr.length;
        long[][] jArr2 = new long[length4][];
        int i53 = 0;
        while (i53 < oVarArr.length) {
            com.google.android.exoplayer2.trackselection.o oVar3 = oVarArr[i53];
            if (oVar3 == null) {
                jArr2[i53] = new long[0];
                jArr = jArr2;
                m1VarArr = m1VarArr2;
            } else {
                int[] iArr15 = oVar3.b;
                jArr2[i53] = new long[iArr15.length];
                int i54 = 0;
                while (i54 < iArr15.length) {
                    jArr2[i53][i54] = oVar3.f19282a.f18630c[iArr15[i54]].f18085h;
                    i54++;
                    m1VarArr2 = m1VarArr2;
                    jArr2 = jArr2;
                }
                jArr = jArr2;
                m1VarArr = m1VarArr2;
                Arrays.sort(jArr[i53]);
            }
            i53++;
            m1VarArr2 = m1VarArr;
            jArr2 = jArr;
            qVar = qVar;
        }
        com.google.android.exoplayer2.upstream.q qVar2 = qVar;
        long[][] jArr3 = jArr2;
        com.google.android.exoplayer2.source.m1[] m1VarArr3 = m1VarArr2;
        int[] iArr16 = new int[length4];
        long[] jArr4 = new long[length4];
        for (int i55 = 0; i55 < length4; i55++) {
            long[] jArr5 = jArr3[i55];
            jArr4[i55] = jArr5.length == 0 ? 0L : jArr5[0];
        }
        com.google.android.exoplayer2.trackselection.b.u(arrayList, jArr4);
        com.google.common.collect.g1 g1Var = new com.google.common.collect.g1();
        com.google.android.play.core.appupdate.b.M(2, "expectedValuesPerKey");
        com.google.common.collect.b1 b1VarA = new com.google.common.collect.h1(g1Var).a();
        int i56 = 0;
        while (i56 < length4) {
            long[] jArr6 = jArr3[i56];
            if (jArr6.length <= 1) {
                i6 = length4;
                i7 = i56;
            } else {
                int length5 = jArr6.length;
                double[] dArr = new double[length5];
                int i57 = 0;
                while (true) {
                    long[] jArr7 = jArr3[i56];
                    i6 = length4;
                    int length6 = jArr7.length;
                    double dLog = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                    if (i57 >= length6) {
                        break;
                    }
                    int i58 = i56;
                    int i59 = length5;
                    long j2 = jArr7[i57];
                    if (j2 != -1) {
                        dLog = Math.log(j2);
                    }
                    dArr[i57] = dLog;
                    i57++;
                    i56 = i58;
                    length4 = i6;
                    length5 = i59;
                }
                i7 = i56;
                int i60 = length5 - 1;
                double d2 = dArr[i60] - dArr[0];
                int i61 = 0;
                while (i61 < i60) {
                    double d3 = dArr[i61];
                    i61++;
                    b1VarA.a(Double.valueOf(d2 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1.0d : (((d3 + dArr[i61]) * 0.5d) - dArr[0]) / d2), Integer.valueOf(i7));
                }
            }
            i56 = i7 + 1;
            iArr16 = iArr16;
            length4 = i6;
        }
        int[] iArr17 = iArr16;
        ImmutableList immutableListJ = ImmutableList.j(b1VarA.values());
        for (int i62 = 0; i62 < immutableListJ.size(); i62++) {
            int iIntValue2 = ((Integer) immutableListJ.get(i62)).intValue();
            int i63 = iArr17[iIntValue2] + 1;
            iArr17[iIntValue2] = i63;
            jArr4[iIntValue2] = jArr3[iIntValue2][i63];
            com.google.android.exoplayer2.trackselection.b.u(arrayList, jArr4);
        }
        for (int i64 = 0; i64 < oVarArr.length; i64++) {
            if (arrayList.get(i64) != null) {
                jArr4[i64] = jArr4[i64] * 2;
            }
        }
        com.google.android.exoplayer2.trackselection.b.u(arrayList, jArr4);
        Object[] objArrCopyOf = new Object[4];
        int i65 = 0;
        int i66 = 0;
        while (i65 < arrayList.size()) {
            com.google.common.collect.l0 l0Var2 = (com.google.common.collect.l0) arrayList.get(i65);
            ImmutableList immutableListM = l0Var2 == null ? ImmutableList.m() : l0Var2.K();
            immutableListM.getClass();
            int i67 = i66 + 1;
            if (objArrCopyOf.length < i67) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, in.swiggy.android.network.interceptors.v.l(objArrCopyOf.length, i67));
            }
            objArrCopyOf[i66] = immutableListM;
            i65++;
            i66 = i67;
        }
        ImmutableList immutableListI = ImmutableList.i(i66, objArrCopyOf);
        com.google.android.exoplayer2.trackselection.p[] pVarArr = new com.google.android.exoplayer2.trackselection.p[oVarArr.length];
        for (int i68 = 0; i68 < oVarArr.length; i68++) {
            com.google.android.exoplayer2.trackselection.o oVar4 = oVarArr[i68];
            if (oVar4 != null) {
                int[] iArr18 = oVar4.b;
                if (iArr18.length != 0) {
                    int length7 = iArr18.length;
                    com.google.android.exoplayer2.source.l1 l1Var4 = oVar4.f19282a;
                    pVarArr[i68] = length7 == 1 ? new com.google.android.exoplayer2.trackselection.q(l1Var4, new int[]{iArr18[0]}) : new com.google.android.exoplayer2.trackselection.b(l1Var4, iArr18, qVar2, 10000L, 25000L, 25000L, (ImmutableList) immutableListI.get(i68));
                }
            }
        }
        u1[] u1VarArr = new u1[i32];
        for (int i69 = 0; i69 < i32; i69++) {
            u1VarArr[i69] = (gVar.N.get(i69) || gVar.y.contains(Integer.valueOf(iArr14[i69])) || (iArr14[i69] != -2 && pVarArr[i69] == null)) ? null : u1.b;
        }
        if (gVar.K) {
            int i70 = -1;
            int i71 = -1;
            int i72 = 0;
            while (true) {
                if (i72 >= i32) {
                    i4 = -1;
                    z2 = true;
                    break;
                }
                int i73 = iArr14[i72];
                com.google.android.exoplayer2.trackselection.p pVar = pVarArr[i72];
                if ((i73 == 1 || i73 == 2) && pVar != null) {
                    int[][] iArr19 = iArr5[i72];
                    int iB = m1VarArr3[i72].b(pVar.k());
                    int i74 = 0;
                    while (true) {
                        if (i74 >= pVar.length()) {
                            i5 = i72;
                            if (i73 != 1) {
                                i4 = -1;
                                if (i70 == -1) {
                                    i70 = i5;
                                    break;
                                }
                                z2 = false;
                                break;
                            }
                            i4 = -1;
                            if (i71 == -1) {
                                i71 = i5;
                                break;
                            }
                            z2 = false;
                            break;
                        }
                        i5 = i72;
                        if ((iArr19[iB][pVar.f(i74)] & 32) == 32) {
                            i74++;
                            i72 = i5;
                        }
                    }
                    i72 = i5 + 1;
                } else {
                    i5 = i72;
                }
                i72 = i5 + 1;
            }
            if (((i71 == i4 || i70 == i4) ? false : true) & z2) {
                u1 u1Var = new u1(true);
                u1VarArr[i71] = u1Var;
                u1VarArr[i70] = u1Var;
            }
        }
        Pair pairCreate = Pair.create(u1VarArr, pVarArr);
        com.google.android.exoplayer2.trackselection.p[] pVarArr2 = (com.google.android.exoplayer2.trackselection.p[]) pairCreate.second;
        com.google.common.collect.l0 l0Var3 = new com.google.common.collect.l0();
        int i75 = 0;
        while (i75 < i32) {
            com.google.android.exoplayer2.source.m1 m1Var10 = rVar.f19284c[i75];
            com.google.android.exoplayer2.trackselection.p pVar2 = pVarArr2[i75];
            int i76 = 0;
            while (i76 < m1Var10.f18639a) {
                com.google.android.exoplayer2.source.l1 l1VarA3 = m1Var10.a(i76);
                int i77 = l1VarA3.f18629a;
                int[] iArr20 = new int[i77];
                boolean[] zArr = new boolean[i77];
                int i78 = 0;
                while (i78 < l1VarA3.f18629a) {
                    iArr20[i78] = rVar.f19285d[i75][i76][i78] & 7;
                    if (pVar2 == null || !pVar2.k().equals(l1VarA3)) {
                        i3 = i32;
                    } else {
                        i3 = i32;
                        boolean z3 = pVar2.j(i78) != -1;
                        zArr[i78] = z3;
                        i78++;
                        i32 = i3;
                    }
                    zArr[i78] = z3;
                    i78++;
                    i32 = i3;
                }
                l0Var3.I(new d2(l1VarA3, iArr20, rVar.b[i75], zArr));
                i76++;
                i32 = i32;
            }
            i75++;
            i32 = i32;
        }
        for (int i79 = 0; i79 < i2; i79++) {
            com.google.android.exoplayer2.source.l1 l1VarA4 = m1Var4.a(i79);
            int[] iArr21 = new int[l1VarA4.f18629a];
            Arrays.fill(iArr21, 0);
            l0Var3.I(new d2(l1VarA4, iArr21, com.google.android.exoplayer2.util.m.h(l1VarA4.f18630c[0].f18089l), new boolean[l1VarA4.f18629a]));
        }
        com.google.android.exoplayer2.trackselection.x xVar = new com.google.android.exoplayer2.trackselection.x((u1[]) pairCreate.first, (com.google.android.exoplayer2.trackselection.p[]) pairCreate.second, new e2(l0Var3.K()), rVar);
        for (com.google.android.exoplayer2.trackselection.p pVar3 : xVar.f19315c) {
            if (pVar3 != null) {
                pVar3.g(f2);
            }
        }
        return xVar;
    }

    public final void h() {
        com.google.android.exoplayer2.source.e0 e0Var = this.f16846a;
        if (e0Var instanceof com.google.android.exoplayer2.source.c) {
            long j2 = this.f16850f.f17087d;
            if (j2 == -9223372036854775807L) {
                j2 = Long.MIN_VALUE;
            }
            com.google.android.exoplayer2.source.c cVar = (com.google.android.exoplayer2.source.c) e0Var;
            cVar.f18181e = 0L;
            cVar.f18182f = j2;
        }
    }
}
