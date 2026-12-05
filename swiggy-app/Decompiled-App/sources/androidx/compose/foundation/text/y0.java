package androidx.compose.foundation.text;

import org.bouncycastle.crypto.digests.Blake2xsDigest;

/* JADX INFO: loaded from: classes.dex */
public final class y0 extends androidx.compose.ui.p implements androidx.compose.ui.node.h, androidx.compose.ui.node.w, androidx.compose.ui.node.j1 {
    public androidx.compose.ui.text.b1 o;
    public int p;
    public int q;
    public boolean r;
    public int s;
    public int t;
    public androidx.compose.ui.text.b1 u;
    public androidx.compose.ui.text.font.h0 v;

    @Override // androidx.compose.ui.node.i
    public final void H() {
        this.u = com.facebook.appevents.c.S(this.o, androidx.compose.ui.node.k.j(this).A);
        this.r = true;
        androidx.compose.ui.node.c0.d(this);
    }

    @Override // androidx.compose.ui.p
    public final boolean P0() {
        return false;
    }

    @Override // androidx.compose.ui.node.j1
    public final void Q() {
        if (this.v != null) {
            androidx.compose.ui.node.c0.g(this, new androidx.activity.e(this, 9));
        }
        this.r = true;
        androidx.compose.ui.node.c0.d(this);
    }

    @Override // androidx.compose.ui.p
    public final void S0() {
        androidx.compose.ui.text.font.h hVar = (androidx.compose.ui.text.font.h) androidx.compose.ui.node.c0.a(this, androidx.compose.ui.platform.i1.f8069k);
        this.u = com.facebook.appevents.c.S(this.o, androidx.compose.ui.node.k.j(this).A);
        androidx.compose.ui.text.font.i iVar = a1().f8379a.f8637f;
        androidx.compose.ui.text.font.t tVar = a1().f8379a.f8634c;
        if (tVar == null) {
            tVar = androidx.compose.ui.text.font.t.f8453g;
        }
        androidx.compose.ui.text.font.p pVar = a1().f8379a.f8635d;
        int i2 = pVar != null ? pVar.f8446a : 0;
        androidx.compose.ui.text.font.q qVar = a1().f8379a.f8636e;
        this.v = ((androidx.compose.ui.text.font.k) hVar).b(iVar, tVar, i2, qVar != null ? qVar.f8447a : Blake2xsDigest.UNKNOWN_DIGEST_LENGTH);
        androidx.compose.ui.node.c0.g(this, new androidx.compose.foundation.relocation.b(this, 3));
        this.r = true;
    }

    @Override // androidx.compose.ui.p
    public final void T0() {
        this.u = null;
        this.v = null;
        this.r = false;
    }

    public final androidx.compose.ui.text.b1 a1() {
        androidx.compose.ui.text.b1 b1Var = this.u;
        if (b1Var != null) {
            return b1Var;
        }
        throw defpackage.w.x("Resolved style is not set.");
    }

    @Override // androidx.compose.ui.node.i, androidx.compose.ui.node.t1
    public final void g() {
        this.r = true;
        androidx.compose.ui.node.c0.d(this);
    }

    @Override // androidx.compose.ui.node.w
    public final androidx.compose.ui.layout.a1 i(androidx.compose.ui.layout.b1 b1Var, androidx.compose.ui.layout.y0 y0Var, long j2) {
        if (this.r) {
            androidx.compose.ui.text.b1 b1VarA1 = a1();
            androidx.compose.ui.text.font.h hVar = (androidx.compose.ui.text.font.h) androidx.compose.ui.node.c0.a(this, androidx.compose.ui.platform.i1.f8069k);
            String str = u1.f5252a;
            int iA = (int) (u1.a(b1VarA1, b1Var, hVar, str, 1) & 4294967295L);
            int iA2 = ((int) (u1.a(b1VarA1, b1Var, hVar, str + '\n' + str, 2) & 4294967295L)) - iA;
            int i2 = this.p;
            this.s = i2 == 1 ? -1 : ((i2 - 1) * iA2) + iA;
            int i3 = this.q;
            this.t = i3 == Integer.MAX_VALUE ? -1 : ((i3 - 1) * iA2) + iA;
            this.r = false;
        }
        int i4 = this.s;
        int iD = i4 != -1 ? kotlin.ranges.r.d(i4, androidx.compose.ui.unit.b.j(j2), androidx.compose.ui.unit.b.h(j2)) : androidx.compose.ui.unit.b.j(j2);
        int i5 = this.t;
        androidx.compose.ui.layout.t1 t1VarR = y0Var.R(androidx.compose.ui.unit.b.b(j2, 0, 0, iD, i5 != -1 ? kotlin.ranges.r.d(i5, androidx.compose.ui.unit.b.j(j2), androidx.compose.ui.unit.b.h(j2)) : androidx.compose.ui.unit.b.h(j2), 3));
        return b1Var.c0(t1VarR.f7711a, t1VarR.b, kotlin.collections.p0.c(), new androidx.compose.foundation.layout.l0(t1VarR, 3));
    }
}
