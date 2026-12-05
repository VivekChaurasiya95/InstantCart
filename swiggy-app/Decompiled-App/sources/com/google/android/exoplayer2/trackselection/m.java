package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.source.l1;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.h0;
import com.google.common.collect.j1;

/* JADX INFO: loaded from: classes3.dex */
public final class m extends l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f19268e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f19269f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f19270g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f19271h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f19272i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f19273j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f19274k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f19275l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f19276m;
    public final boolean n;
    public final int o;
    public final boolean p;
    public final boolean q;
    public final int r;

    /* JADX WARN: Code duplicated, block: B:111:0x012f  */
    /* JADX WARN: Code duplicated, block: B:31:0x004d  */
    /* JADX WARN: Code duplicated, block: B:51:0x007b  */
    public m(int i2, l1 l1Var, int i3, g gVar, int i4, int i5, boolean z) {
        boolean z2;
        boolean z3;
        int i6;
        int i7;
        o0 o0Var;
        int i8;
        int i9;
        int i10;
        o0 o0Var2;
        int i11;
        int i12;
        int i13;
        super(i2, l1Var, i3);
        this.f19269f = gVar;
        boolean z4 = gVar.C;
        ImmutableList immutableList = gVar.f19312l;
        int i14 = z4 ? 24 : 16;
        int i15 = 0;
        this.n = gVar.B && (i5 & i14) != 0;
        if (!z || (((i11 = (o0Var2 = this.f19267d).q) != -1 && i11 > gVar.f19302a) || ((i12 = o0Var2.r) != -1 && i12 > gVar.b))) {
            z2 = false;
        } else {
            float f2 = o0Var2.s;
            if ((f2 == -1.0f || f2 <= gVar.f19303c) && ((i13 = o0Var2.f18085h) == -1 || i13 <= gVar.f19304d)) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        this.f19268e = z2;
        if (!z || (((i8 = (o0Var = this.f19267d).q) != -1 && i8 < gVar.f19305e) || ((i9 = o0Var.r) != -1 && i9 < gVar.f19306f))) {
            z3 = false;
        } else {
            float f3 = o0Var.s;
            if ((f3 == -1.0f || f3 >= gVar.f19307g) && ((i10 = o0Var.f18085h) == -1 || i10 >= gVar.f19308h)) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        this.f19270g = z3;
        this.f19271h = n.b(i4, false);
        o0 o0Var3 = this.f19267d;
        this.f19272i = o0Var3.f18085h;
        int i16 = o0Var3.q;
        this.f19273j = (i16 == -1 || (i7 = o0Var3.r) == -1) ? -1 : i16 * i7;
        int i17 = o0Var3.f18082e;
        int i18 = gVar.f19313m;
        int i19 = Integer.MAX_VALUE;
        this.f19275l = (i17 == 0 || i17 != i18) ? Integer.bitCount(i17 & i18) : Integer.MAX_VALUE;
        int i20 = this.f19267d.f18082e;
        this.f19276m = i20 == 0 || (i20 & 1) != 0;
        for (int i21 = 0; i21 < immutableList.size(); i21++) {
            String str = this.f19267d.f18089l;
            if (str != null && str.equals(immutableList.get(i21))) {
                i19 = i21;
                break;
            }
        }
        this.f19274k = i19;
        this.p = (i4 & 128) == 128;
        this.q = (i4 & 64) == 64;
        o0 o0Var4 = this.f19267d;
        String str2 = o0Var4.f18089l;
        if (str2 != null) {
            i6 = 3;
            switch (str2) {
                case "video/av01":
                    i6 = 4;
                    break;
                case "video/hevc":
                    break;
                case "video/avc":
                    i6 = 1;
                    break;
                case "video/x-vnd.on2.vp9":
                    i6 = 2;
                    break;
                default:
                    i6 = 0;
                    break;
            }
        } else {
            i6 = 0;
        }
        this.r = i6;
        boolean z5 = this.f19268e;
        g gVar2 = this.f19269f;
        if ((o0Var4.f18082e & 16384) == 0 && n.b(i4, gVar2.J) && (z5 || gVar2.A)) {
            i15 = (!n.b(i4, false) || !this.f19270g || !z5 || o0Var4.f18085h == -1 || gVar2.w || gVar2.v || (i14 & i4) == 0) ? 1 : 2;
        }
        this.o = i15;
    }

    public static int c(m mVar, m mVar2) {
        h0 h0VarB = h0.f23044a.c(mVar.f19271h, mVar2.f19271h).a(mVar.f19275l, mVar2.f19275l).c(mVar.f19276m, mVar2.f19276m).c(mVar.f19268e, mVar2.f19268e).c(mVar.f19270g, mVar2.f19270g).b(Integer.valueOf(mVar.f19274k), Integer.valueOf(mVar2.f19274k), j1.b().c());
        boolean z = mVar.p;
        h0 h0VarC = h0VarB.c(z, mVar2.p);
        boolean z2 = mVar.q;
        h0 h0VarC2 = h0VarC.c(z2, mVar2.q);
        if (z && z2) {
            h0VarC2 = h0VarC2.a(mVar.r, mVar2.r);
        }
        return h0VarC2.e();
    }

    @Override // com.google.android.exoplayer2.trackselection.l
    public final int a() {
        return this.o;
    }

    @Override // com.google.android.exoplayer2.trackselection.l
    public final boolean b(l lVar) {
        m mVar = (m) lVar;
        if (!this.n && !com.google.android.exoplayer2.util.x.a(this.f19267d.f18089l, mVar.f19267d.f18089l)) {
            return false;
        }
        if (this.f19269f.D) {
            return true;
        }
        return this.p == mVar.p && this.q == mVar.q;
    }
}
