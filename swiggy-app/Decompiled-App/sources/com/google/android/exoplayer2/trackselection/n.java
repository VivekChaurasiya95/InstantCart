package com.google.android.exoplayer2.trackselection;

import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import androidx.camera.camera2.internal.d2;
import com.google.android.exoplayer2.l0;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.source.l1;
import com.google.android.exoplayer2.source.m1;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.j1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j1 f19277e = j1.a(new d2(13));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final j1 f19278f = j1.a(new d2(14));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l0 f19279a;
    public com.google.android.exoplayer2.upstream.q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commonsui.ui.fragment.e f19280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReference f19281d;

    public n(g gVar, in.swiggy.android.commonsui.ui.fragment.e eVar) {
        this.f19280c = eVar;
        this.f19281d = new AtomicReference(gVar);
    }

    public static int a(o0 o0Var, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(o0Var.f18080c)) {
            return 4;
        }
        String strD = d(str);
        String strD2 = d(o0Var.f18080c);
        if (strD2 == null || strD == null) {
            return (z && strD2 == null) ? 1 : 0;
        }
        if (strD2.startsWith(strD) || strD.startsWith(strD2)) {
            return 3;
        }
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        return strD2.split("-", 2)[0].equals(strD.split("-", 2)[0]) ? 2 : 0;
    }

    public static boolean b(int i2, boolean z) {
        int i3 = i2 & 7;
        if (i3 != 4) {
            return z && i3 == 3;
        }
        return true;
    }

    public static void c(SparseArray sparseArray, t tVar, int i2) {
        if (tVar == null) {
            return;
        }
        int iH = com.google.android.exoplayer2.util.m.h(tVar.f19288a.f18630c[0].f18089l);
        Pair pair = (Pair) sparseArray.get(iH);
        if (pair == null || ((t) pair.first).b.isEmpty()) {
            sparseArray.put(iH, Pair.create(tVar, Integer.valueOf(i2)));
        }
    }

    public static String d(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Pair e(int i2, r rVar, int[][][] iArr, k kVar, Comparator comparator) {
        int i3;
        RandomAccess randomAccessO;
        r rVar2 = rVar;
        ArrayList arrayList = new ArrayList();
        int i4 = rVar2.f19283a;
        int i5 = 0;
        while (i5 < i4) {
            if (i2 == rVar2.b[i5]) {
                m1 m1Var = rVar2.f19284c[i5];
                for (int i6 = 0; i6 < m1Var.f18639a; i6++) {
                    l1 l1VarA = m1Var.a(i6);
                    ImmutableList immutableListG = kVar.g(i5, l1VarA, iArr[i5][i6]);
                    int i7 = l1VarA.f18629a;
                    boolean[] zArr = new boolean[i7];
                    int i8 = 0;
                    while (i8 < i7) {
                        l lVar = (l) immutableListG.get(i8);
                        int iA = lVar.a();
                        if (zArr[i8] || iA == 0) {
                            i3 = i4;
                        } else {
                            if (iA == 1) {
                                randomAccessO = ImmutableList.o(lVar);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(lVar);
                                int i9 = i8 + 1;
                                while (i9 < i7) {
                                    l lVar2 = (l) immutableListG.get(i9);
                                    int i10 = i4;
                                    if (lVar2.a() == 2 && lVar.b(lVar2)) {
                                        arrayList2.add(lVar2);
                                        zArr[i9] = true;
                                    }
                                    i9++;
                                    i4 = i10;
                                }
                                randomAccessO = arrayList2;
                            }
                            i3 = i4;
                            arrayList.add(randomAccessO);
                        }
                        i8++;
                        i4 = i3;
                    }
                }
            }
            i5++;
            rVar2 = rVar;
            i4 = i4;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i11 = 0; i11 < list.size(); i11++) {
            iArr2[i11] = ((l) list.get(i11)).f19266c;
        }
        l lVar3 = (l) list.get(0);
        return Pair.create(new o(0, lVar3.b, iArr2), Integer.valueOf(lVar3.f19265a));
    }

    public final void f(g gVar) {
        l0 l0Var;
        gVar.getClass();
        if (((g) this.f19281d.getAndSet(gVar)).equals(gVar) || (l0Var = this.f19279a) == null) {
            return;
        }
        l0Var.f17889h.c(10);
    }
}
