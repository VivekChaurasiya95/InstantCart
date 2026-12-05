package androidx.compose.runtime.composer.gapbuffer.changelist;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends k0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j f6345c = new j(0, 2, 1);

    @Override // androidx.compose.runtime.composer.gapbuffer.changelist.k0
    public final void a(m0 m0Var, androidx.compose.runtime.b bVar, androidx.compose.runtime.composer.gapbuffer.k kVar, androidx.compose.runtime.internal.l lVar, l0 l0Var) {
        int i2;
        androidx.compose.runtime.internal.h hVar = (androidx.compose.runtime.internal.h) m0Var.e(0);
        int iC = kVar.c((androidx.compose.runtime.composer.gapbuffer.b) m0Var.e(1));
        if (kVar.t >= iC) {
            androidx.compose.runtime.o.a("Check failed");
        }
        in.swiggy.android.dish.dishviewmodels.s.X(kVar, bVar, iC);
        int i3 = kVar.t;
        int iG = kVar.v;
        while (iG >= 0 && !kVar.y(iG)) {
            iG = kVar.G(iG, kVar.b);
        }
        int iU = iG + 1;
        int iN = 0;
        while (iU < i3) {
            if (kVar.v(i3, iU)) {
                if (kVar.y(iU)) {
                    iN = 0;
                }
                iU++;
            } else {
                iN += kVar.y(iU) ? 1 : kVar.F(iU);
                iU += kVar.u(iU);
            }
        }
        while (true) {
            i2 = kVar.t;
            if (i2 >= iC) {
                break;
            }
            if (kVar.v(iC, i2)) {
                int i4 = kVar.t;
                if (i4 < kVar.u && (kVar.b[(kVar.r(i4) * 5) + 1] & 1073741824) != 0) {
                    bVar.i(kVar.E(kVar.t));
                    iN = 0;
                }
                kVar.R();
            } else {
                iN += kVar.N();
            }
        }
        if (i2 != iC) {
            androidx.compose.runtime.o.a("Check failed");
        }
        hVar.f6575a = iN;
    }
}
