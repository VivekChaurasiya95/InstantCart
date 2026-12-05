package androidx.compose.runtime.composer.gapbuffer.changelist;

import androidx.compose.runtime.y1;

/* JADX INFO: loaded from: classes3.dex */
public final class f0 extends k0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f0 f6338c = new f0(1, 0, 2);

    @Override // androidx.compose.runtime.composer.gapbuffer.changelist.k0
    public final void a(m0 m0Var, androidx.compose.runtime.b bVar, androidx.compose.runtime.composer.gapbuffer.k kVar, androidx.compose.runtime.internal.l lVar, l0 l0Var) {
        int iD = m0Var.d(0);
        int i2 = kVar.v;
        int iP = kVar.P(kVar.r(i2), kVar.b);
        int iG = kVar.g(kVar.r(i2 + 1), kVar.b);
        for (int iMax = Math.max(iP, iG - iD); iMax < iG; iMax++) {
            Object obj = kVar.f6410c[kVar.h(iMax)];
            if (obj instanceof androidx.compose.runtime.n0) {
                lVar.e((androidx.compose.runtime.n0) obj);
            } else if (obj instanceof y1) {
                ((y1) obj).c();
            }
        }
        if (iD <= 0) {
            androidx.compose.runtime.o.a("Check failed");
        }
        int i3 = kVar.v;
        int iP2 = kVar.P(kVar.r(i3), kVar.b);
        int iG2 = kVar.g(kVar.r(i3 + 1), kVar.b) - iD;
        if (iG2 < iP2) {
            androidx.compose.runtime.o.a("Check failed");
        }
        kVar.L(iG2, iD, i3);
        int i4 = kVar.f6416i;
        if (i4 >= iP2) {
            kVar.f6416i = i4 - iD;
        }
    }
}
