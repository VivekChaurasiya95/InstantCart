package androidx.compose.foundation.layout;

/* JADX INFO: loaded from: classes3.dex */
public final class d2 extends androidx.compose.ui.p implements androidx.compose.ui.node.w {
    public a2 o;

    @Override // androidx.compose.ui.node.w
    public final androidx.compose.ui.layout.a1 i(androidx.compose.ui.layout.b1 b1Var, androidx.compose.ui.layout.y0 y0Var, long j2) {
        float fB = this.o.b(b1Var.getLayoutDirection());
        float fD = this.o.d();
        float fC = this.o.c(b1Var.getLayoutDirection());
        float fA = this.o.a();
        if (!((androidx.compose.ui.unit.g.b(fB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) >= 0) & (androidx.compose.ui.unit.g.b(fD, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) >= 0) & (androidx.compose.ui.unit.g.b(fC, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) >= 0) & (androidx.compose.ui.unit.g.b(fA, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) >= 0))) {
            androidx.compose.foundation.layout.internal.a.a("Padding must be non-negative");
        }
        int iS = b1Var.S(fB);
        int iS2 = b1Var.S(fC) + iS;
        int iS3 = b1Var.S(fD);
        int iS4 = b1Var.S(fA) + iS3;
        androidx.compose.ui.layout.t1 t1VarR = y0Var.R(androidx.compose.ui.unit.c.i(-iS2, -iS4, j2));
        return b1Var.c0(androidx.compose.ui.unit.c.g(t1VarR.f7711a + iS2, j2), androidx.compose.ui.unit.c.f(t1VarR.b + iS4, j2), kotlin.collections.p0.c(), new h1(t1VarR, iS, iS3, 1));
    }
}
