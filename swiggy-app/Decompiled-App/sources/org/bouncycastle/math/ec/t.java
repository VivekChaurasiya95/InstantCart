package org.bouncycastle.math.ec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class t extends in.swiggy.android.foodcartcommons.services.c {
    public final h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final org.bouncycastle.math.ec.endo.b f89776c;

    public t(h hVar, org.bouncycastle.math.ec.endo.b bVar) {
        super(29);
        if (hVar.f89736d == null) {
            com.google.gson.internal.c.t("Need curve with known group order");
            throw null;
        }
        this.b = hVar;
        this.f89776c = bVar;
    }

    @Override // in.swiggy.android.foodcartcommons.services.c
    public final q L(q qVar, BigInteger bigInteger) {
        h hVar = qVar.f89751a;
        h hVar2 = qVar.f89751a;
        if (!this.b.i(hVar)) {
            kotlinx.io.a.z();
            return null;
        }
        BigInteger bigIntegerMod = bigInteger.mod(hVar2.f89736d);
        org.bouncycastle.math.ec.endo.b bVar = this.f89776c;
        BigInteger[] bigIntegerArrA = bVar.a(bigIntegerMod);
        BigInteger bigInteger2 = bigIntegerArrA[0];
        BigInteger bigInteger3 = bigIntegerArrA[1];
        boolean z = bigInteger2.signum() < 0;
        boolean z2 = bigInteger3.signum() < 0;
        BigInteger bigIntegerAbs = bigInteger2.abs();
        BigInteger bigIntegerAbs2 = bigInteger3.abs();
        a0 a0VarK = b0.k(b0.f(Math.max(bigIntegerAbs.bitLength(), bigIntegerAbs2.bitLength()), 8, b0.f89560a), qVar);
        int i2 = 27;
        q qVar2 = ((org.bouncycastle.math.ec.endo.a) hVar2.p(qVar, "bc_endo", new in.swiggy.android.web.intentChooser.a(i2, bVar, qVar))).b;
        a0 a0Var = (a0) qVar2.f89751a.p(qVar2, "bc_wnaf", new in.swiggy.android.mndutils.m(i2, a0VarK, bVar.b));
        int iMin = Math.min(8, a0VarK.f89555f);
        int iMin2 = Math.min(8, a0Var.f89555f);
        return b0.h(z ? a0VarK.f89553d : a0VarK.f89552c, z ? a0VarK.f89552c : a0VarK.f89553d, b0.c(bigIntegerAbs, iMin), z2 ? a0Var.f89553d : a0Var.f89552c, z2 ? a0Var.f89552c : a0Var.f89553d, b0.c(bigIntegerAbs2, iMin2));
    }
}
