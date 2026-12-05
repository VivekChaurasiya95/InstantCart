package androidx.compose.foundation.text;

import androidx.compose.runtime.w2;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.digests.Blake2xsDigest;

/* JADX INFO: loaded from: classes.dex */
public final class l2 extends androidx.compose.ui.p implements androidx.compose.ui.node.h, androidx.compose.ui.node.w {
    public final androidx.compose.ui.text.b1 o;
    public androidx.compose.ui.text.font.h0 p;
    public j2 q;

    public l2(androidx.compose.ui.text.b1 b1Var) {
        this.o = b1Var;
    }

    @Override // androidx.compose.ui.node.i
    public final void H() {
        j2 j2Var = this.q;
        if (j2Var != null) {
            j2.a(j2Var, androidx.compose.ui.node.k.j(this).A, null, null, 30);
        }
        androidx.compose.ui.node.c0.d(this);
    }

    @Override // androidx.compose.ui.p
    public final boolean P0() {
        return false;
    }

    @Override // androidx.compose.ui.p
    public final void S0() {
        androidx.compose.ui.text.b1 b1VarS = com.facebook.appevents.c.S(this.o, androidx.compose.ui.node.k.j(this).A);
        androidx.compose.ui.text.font.h hVar = (androidx.compose.ui.text.font.h) androidx.compose.ui.node.c0.a(this, androidx.compose.ui.platform.i1.f8069k);
        a1(b1VarS, hVar);
        LayoutDirection layoutDirection = androidx.compose.ui.node.k.j(this).A;
        androidx.compose.ui.unit.d dVar = androidx.compose.ui.node.k.j(this).z;
        androidx.compose.ui.text.font.h0 h0Var = this.p;
        if (h0Var == null) {
            throw defpackage.w.x("Font resolution state is not set.");
        }
        this.q = new j2(layoutDirection, dVar, hVar, b1VarS, h0Var.getValue());
    }

    @Override // androidx.compose.ui.p
    public final void T0() {
        this.p = null;
        this.q = null;
    }

    public final void a1(androidx.compose.ui.text.b1 b1Var, androidx.compose.ui.text.font.h hVar) {
        androidx.compose.ui.text.s0 s0Var = b1Var.f8379a;
        androidx.compose.ui.text.font.i iVar = s0Var.f8637f;
        androidx.compose.ui.text.font.t tVar = s0Var.f8634c;
        if (tVar == null) {
            tVar = androidx.compose.ui.text.font.t.f8453g;
        }
        androidx.compose.ui.text.font.p pVar = s0Var.f8635d;
        int i2 = pVar != null ? pVar.f8446a : 0;
        androidx.compose.ui.text.font.q qVar = s0Var.f8636e;
        this.p = ((androidx.compose.ui.text.font.k) hVar).b(iVar, tVar, i2, qVar != null ? qVar.f8447a : Blake2xsDigest.UNKNOWN_DIGEST_LENGTH);
        androidx.compose.ui.node.c0.d(this);
    }

    @Override // androidx.compose.ui.node.i, androidx.compose.ui.node.t1
    public final void g() {
        j2 j2Var = this.q;
        if (j2Var != null) {
            j2.a(j2Var, null, androidx.compose.ui.node.k.j(this).z, null, 29);
        }
        androidx.compose.ui.node.c0.d(this);
    }

    @Override // androidx.compose.ui.node.w
    public final androidx.compose.ui.layout.a1 i(androidx.compose.ui.layout.b1 b1Var, androidx.compose.ui.layout.y0 y0Var, long j2) {
        j2 j2Var = this.q;
        if (j2Var == null) {
            throw defpackage.w.x("Min size state is not set.");
        }
        androidx.compose.runtime.h1 h1Var = j2Var.f4877f;
        androidx.compose.ui.text.font.h0 h0Var = this.p;
        if (h0Var == null) {
            throw defpackage.w.x("Font resolution state is not set.");
        }
        Object value = h0Var.getValue();
        if (!Intrinsics.e(value, j2Var.f4876e)) {
            j2Var.f4876e = value;
            ((w2) h1Var).setValue(Boolean.TRUE);
        }
        if (((Boolean) ((w2) h1Var).getValue()).booleanValue()) {
            j2Var.f4878g = u1.a(j2Var.f4875d, j2Var.b, j2Var.f4874c, u1.f5252a, 1);
            ((w2) h1Var).setValue(Boolean.FALSE);
        }
        long j3 = j2Var.f4878g;
        androidx.compose.ui.layout.t1 t1VarR = y0Var.R(androidx.compose.ui.unit.c.e(j2, androidx.compose.ui.unit.c.b((int) (j3 >> 32), 0, (int) (j3 & 4294967295L), 0, 10)));
        return b1Var.c0(t1VarR.f7711a, t1VarR.b, kotlin.collections.p0.c(), new androidx.compose.foundation.layout.l0(t1VarR, 4));
    }
}
