package androidx.compose.ui.text;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w0 f8561a;

    public n(w0 w0Var) {
        this.f8561a = w0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        w0 w0Var = this.f8561a;
        h hVar = w0Var.f8684a;
        w0 w0Var2 = ((n) obj).f8561a;
        return Intrinsics.e(hVar, w0Var2.f8684a) && w0Var.b.d(w0Var2.b) && Intrinsics.e(w0Var.f8685c, w0Var2.f8685c) && w0Var.f8686d == w0Var2.f8686d && w0Var.f8687e == w0Var2.f8687e && w0Var.f8688f == w0Var2.f8688f && Intrinsics.e(w0Var.f8689g, w0Var2.f8689g) && w0Var.f8690h == w0Var2.f8690h && w0Var.f8691i == w0Var2.f8691i && androidx.compose.ui.unit.b.c(w0Var.f8692j, w0Var2.f8692j);
    }

    public final int hashCode() {
        w0 w0Var = this.f8561a;
        int iHashCode = w0Var.f8684a.hashCode() * 31;
        b1 b1Var = w0Var.b;
        s0 s0Var = b1Var.f8379a;
        long j2 = s0Var.b;
        androidx.compose.ui.unit.p[] pVarArr = androidx.compose.ui.unit.o.b;
        int iHashCode2 = Long.hashCode(j2) * 31;
        androidx.compose.ui.text.font.t tVar = s0Var.f8634c;
        int i2 = (iHashCode2 + (tVar != null ? tVar.f8460a : 0)) * 31;
        androidx.compose.ui.text.font.p pVar = s0Var.f8635d;
        int iHashCode3 = (i2 + (pVar != null ? Integer.hashCode(pVar.f8446a) : 0)) * 31;
        androidx.compose.ui.text.font.q qVar = s0Var.f8636e;
        int iHashCode4 = (iHashCode3 + (qVar != null ? Integer.hashCode(qVar.f8447a) : 0)) * 31;
        androidx.compose.ui.text.font.i iVar = s0Var.f8637f;
        int iHashCode5 = (iHashCode4 + (iVar != null ? iVar.hashCode() : 0)) * 31;
        String str = s0Var.f8638g;
        int iC = androidx.camera.camera2.internal.l.c((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31, 31, s0Var.f8639h);
        androidx.compose.ui.text.style.a aVar = s0Var.f8640i;
        int iHashCode6 = (iC + (aVar != null ? Float.hashCode(aVar.f8645a) : 0)) * 31;
        androidx.compose.ui.text.style.o oVar = s0Var.f8641j;
        int iHashCode7 = (iHashCode6 + (oVar != null ? oVar.hashCode() : 0)) * 31;
        androidx.compose.ui.text.intl.b bVar = s0Var.f8642k;
        int iHashCode8 = (iHashCode7 + (bVar != null ? bVar.f8545a.hashCode() : 0)) * 31;
        long j3 = s0Var.f8643l;
        int i3 = androidx.compose.ui.graphics.a0.f7016l;
        kotlin.u uVar = kotlin.v.b;
        int iC2 = androidx.camera.camera2.internal.l.c(iHashCode8, 31, j3);
        g0 g0Var = s0Var.o;
        int iHashCode9 = (b1Var.b.hashCode() + ((iC2 + (g0Var != null ? g0Var.hashCode() : 0)) * 31)) * 31;
        h0 h0Var = b1Var.f8380c;
        return Long.hashCode(w0Var.f8692j) + ((w0Var.f8691i.hashCode() + ((w0Var.f8690h.hashCode() + ((w0Var.f8689g.hashCode() + androidx.camera.camera2.internal.l.b(w0Var.f8688f, defpackage.w.c((androidx.camera.camera2.internal.l.d((iHashCode9 + (h0Var != null ? h0Var.hashCode() : 0) + iHashCode) * 31, 31, w0Var.f8685c) + w0Var.f8686d) * 31, 31, w0Var.f8687e), 31)) * 31)) * 31)) * 31);
    }
}
