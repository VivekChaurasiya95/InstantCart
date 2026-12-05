package androidx.compose.foundation.text.contextmenu.internal;

import androidx.compose.ui.unit.LayoutDirection;
import in.swiggy.android.mvvm.home.e1;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements androidx.compose.ui.window.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e1 f4634a;
    public androidx.compose.ui.unit.m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LayoutDirection f4635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.compose.ui.unit.m f4636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.compose.ui.unit.k f4637e;

    public q(e1 e1Var) {
        this.f4634a = e1Var;
    }

    @Override // androidx.compose.ui.window.u
    public final long a(androidx.compose.ui.unit.l lVar, long j2, LayoutDirection layoutDirection, long j3) {
        androidx.compose.ui.unit.k kVar = this.f4637e;
        if (kVar != null) {
            androidx.compose.ui.unit.m mVar = this.b;
            if ((mVar == null ? false : androidx.compose.ui.unit.m.b(mVar.f8737a, j2)) && this.f4635c == layoutDirection) {
                androidx.compose.ui.unit.m mVar2 = this.f4636d;
                if (mVar2 != null ? androidx.compose.ui.unit.m.b(mVar2.f8737a, j3) : false) {
                    return kVar.f8732a;
                }
            }
        }
        long jA = this.f4634a.a(lVar, j2, layoutDirection, j3);
        this.b = new androidx.compose.ui.unit.m(j2);
        this.f4635c = layoutDirection;
        this.f4636d = new androidx.compose.ui.unit.m(j3);
        this.f4637e = new androidx.compose.ui.unit.k(jA);
        return jA;
    }
}
