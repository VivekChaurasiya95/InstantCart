package com.google.android.exoplayer2.trackselection;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.source.l1;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.h0;
import com.google.common.collect.j1;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends l implements Comparable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f19246e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f19247f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f19248g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final g f19249h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f19250i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f19251j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f19252k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f19253l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f19254m;
    public final int n;
    public final int o;
    public final boolean p;
    public final int q;
    public final int r;
    public final int s;
    public final int t;
    public final boolean u;
    public final boolean v;

    /* JADX WARN: Multi-variable type inference failed */
    public e(int i2, l1 l1Var, int i3, g gVar, int i4, boolean z) {
        ImmutableList immutableList;
        int i5;
        int iA;
        String[] strArrSplit;
        int iA2;
        super(i2, l1Var, i3);
        this.f19249h = gVar;
        this.f19248g = n.d(this.f19267d.f18080c);
        int i6 = 0;
        this.f19250i = n.b(i4, false);
        int i7 = 0;
        while (true) {
            ImmutableList immutableList2 = gVar.n;
            immutableList = gVar.r;
            i5 = Integer.MAX_VALUE;
            if (i7 >= immutableList2.size()) {
                iA = 0;
                i7 = Integer.MAX_VALUE;
                break;
            } else {
                iA = n.a(this.f19267d, (String) gVar.n.get(i7), false);
                if (iA > 0) {
                    break;
                } else {
                    i7++;
                }
            }
        }
        this.f19252k = i7;
        this.f19251j = iA;
        int i8 = this.f19267d.f18082e;
        int i9 = gVar.o;
        this.f19253l = (i8 == 0 || i8 != i9) ? Integer.bitCount(i8 & i9) : Integer.MAX_VALUE;
        o0 o0Var = this.f19267d;
        int i10 = o0Var.f18082e;
        this.f19254m = i10 == 0 || (i10 & 1) != 0;
        this.p = (o0Var.f18081d & 1) != 0;
        int i11 = o0Var.y;
        this.q = i11;
        this.r = o0Var.z;
        int i12 = o0Var.f18085h;
        this.s = i12;
        this.f19247f = (i12 == -1 || i12 <= gVar.q) && (i11 == -1 || i11 <= gVar.p);
        Configuration configuration = Resources.getSystem().getConfiguration();
        int i13 = com.google.android.exoplayer2.util.x.f19759a;
        if (i13 >= 24) {
            strArrSplit = configuration.getLocales().toLanguageTags().split(",", -1);
        } else {
            Locale locale = configuration.locale;
            strArrSplit = new String[]{i13 >= 21 ? locale.toLanguageTag() : locale.toString()};
        }
        for (int i14 = 0; i14 < strArrSplit.length; i14++) {
            strArrSplit[i14] = com.google.android.exoplayer2.util.x.E(strArrSplit[i14]);
        }
        int i15 = 0;
        while (true) {
            if (i15 >= strArrSplit.length) {
                iA2 = 0;
                i15 = Integer.MAX_VALUE;
                break;
            } else {
                iA2 = n.a(this.f19267d, strArrSplit[i15], false);
                if (iA2 > 0) {
                    break;
                } else {
                    i15++;
                }
            }
        }
        this.n = i15;
        this.o = iA2;
        for (int i16 = 0; i16 < immutableList.size(); i16++) {
            String str = this.f19267d.f18089l;
            if (str != null && str.equals(immutableList.get(i16))) {
                i5 = i16;
                break;
            }
        }
        this.t = i5;
        this.u = (i4 & 128) == 128;
        this.v = (i4 & 64) == 64;
        boolean z2 = this.f19247f;
        g gVar2 = this.f19249h;
        if (n.b(i4, gVar2.J) && (z2 || gVar2.E)) {
            i6 = (!n.b(i4, false) || !z2 || this.f19267d.f18085h == -1 || gVar2.w || gVar2.v || (!gVar2.L && z)) ? 1 : 2;
        }
        this.f19246e = i6;
    }

    @Override // com.google.android.exoplayer2.trackselection.l
    public final int a() {
        return this.f19246e;
    }

    @Override // com.google.android.exoplayer2.trackselection.l
    public final boolean b(l lVar) {
        int i2;
        String str;
        int i3;
        e eVar = (e) lVar;
        o0 o0Var = eVar.f19267d;
        g gVar = this.f19249h;
        boolean z = gVar.H;
        o0 o0Var2 = this.f19267d;
        if (!z && ((i3 = o0Var2.y) == -1 || i3 != o0Var.y)) {
            return false;
        }
        if (!gVar.F && ((str = o0Var2.f18089l) == null || !TextUtils.equals(str, o0Var.f18089l))) {
            return false;
        }
        if (!gVar.G && ((i2 = o0Var2.z) == -1 || i2 != o0Var.z)) {
            return false;
        }
        if (gVar.I) {
            return true;
        }
        return this.u == eVar.u && this.v == eVar.v;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(e eVar) {
        boolean z = this.f19250i;
        boolean z2 = this.f19247f;
        j1 j1VarC = (z2 && z) ? n.f19277e : n.f19277e.c();
        boolean z3 = eVar.f19250i;
        int i2 = eVar.s;
        h0 h0VarB = h0.f23044a.c(z, z3).b(Integer.valueOf(this.f19252k), Integer.valueOf(eVar.f19252k), j1.b().c()).a(this.f19251j, eVar.f19251j).a(this.f19253l, eVar.f19253l).c(this.p, eVar.p).c(this.f19254m, eVar.f19254m).b(Integer.valueOf(this.n), Integer.valueOf(eVar.n), j1.b().c()).a(this.o, eVar.o).c(z2, eVar.f19247f).b(Integer.valueOf(this.t), Integer.valueOf(eVar.t), j1.b().c());
        int i3 = this.s;
        h0 h0VarB2 = h0VarB.b(Integer.valueOf(i3), Integer.valueOf(i2), this.f19249h.v ? n.f19277e.c() : n.f19278f).c(this.u, eVar.u).c(this.v, eVar.v).b(Integer.valueOf(this.q), Integer.valueOf(eVar.q), j1VarC).b(Integer.valueOf(this.r), Integer.valueOf(eVar.r), j1VarC);
        Integer numValueOf = Integer.valueOf(i3);
        Integer numValueOf2 = Integer.valueOf(i2);
        if (!com.google.android.exoplayer2.util.x.a(this.f19248g, eVar.f19248g)) {
            j1VarC = n.f19278f;
        }
        return h0VarB2.b(numValueOf, numValueOf2, j1VarC).e();
    }
}
