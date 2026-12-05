package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.source.l1;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.h0;
import com.google.common.collect.j1;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends l implements Comparable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f19256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f19257f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f19258g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f19259h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f19260i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f19261j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f19262k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f19263l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f19264m;

    /* JADX WARN: Multi-variable type inference failed */
    public j(int i2, l1 l1Var, int i3, g gVar, int i4, String str) {
        int iA;
        super(i2, l1Var, i3);
        int i5 = 0;
        this.f19257f = n.b(i4, false);
        int i6 = this.f19267d.f18081d;
        int i7 = gVar.z;
        ImmutableList immutableList = gVar.s;
        int i8 = i6 & (~i7);
        this.f19258g = (i8 & 1) != 0;
        this.f19259h = (i8 & 2) != 0;
        ImmutableList immutableListO = immutableList.isEmpty() ? ImmutableList.o("") : immutableList;
        int i9 = 0;
        while (true) {
            if (i9 >= immutableListO.size()) {
                iA = 0;
                i9 = Integer.MAX_VALUE;
                break;
            } else {
                iA = n.a(this.f19267d, (String) immutableListO.get(i9), gVar.u);
                if (iA > 0) {
                    break;
                } else {
                    i9++;
                }
            }
        }
        this.f19260i = i9;
        this.f19261j = iA;
        int i10 = this.f19267d.f18082e;
        int i11 = gVar.t;
        int iBitCount = (i10 == 0 || i10 != i11) ? Integer.bitCount(i10 & i11) : Integer.MAX_VALUE;
        this.f19262k = iBitCount;
        this.f19264m = (this.f19267d.f18082e & 1088) != 0;
        int iA2 = n.a(this.f19267d, str, n.d(str) == null);
        this.f19263l = iA2;
        boolean z = iA > 0 || (immutableList.isEmpty() && iBitCount > 0) || this.f19258g || (this.f19259h && iA2 > 0);
        if (n.b(i4, gVar.J) && z) {
            i5 = 1;
        }
        this.f19256e = i5;
    }

    @Override // com.google.android.exoplayer2.trackselection.l
    public final int a() {
        return this.f19256e;
    }

    @Override // com.google.android.exoplayer2.trackselection.l
    public final /* bridge */ /* synthetic */ boolean b(l lVar) {
        return false;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(j jVar) {
        h0 h0VarB = h0.f23044a.c(this.f19257f, jVar.f19257f).b(Integer.valueOf(this.f19260i), Integer.valueOf(jVar.f19260i), j1.b().c());
        int i2 = jVar.f19261j;
        int i3 = this.f19261j;
        h0 h0VarA = h0VarB.a(i3, i2);
        int i4 = jVar.f19262k;
        int i5 = this.f19262k;
        h0 h0VarA2 = h0VarA.a(i5, i4).c(this.f19258g, jVar.f19258g).b(Boolean.valueOf(this.f19259h), Boolean.valueOf(jVar.f19259h), i3 == 0 ? j1.b() : j1.b().c()).a(this.f19263l, jVar.f19263l);
        if (i5 == 0) {
            h0VarA2 = h0VarA2.d(this.f19264m, jVar.f19264m);
        }
        return h0VarA2.e();
    }
}
