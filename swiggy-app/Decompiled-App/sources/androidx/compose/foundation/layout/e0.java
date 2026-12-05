package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes3.dex */
public final class e0 extends k {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f3560i;

    public e0(a aVar) {
        this.f3560i = aVar;
    }

    @Override // androidx.compose.foundation.layout.k
    public final int e(int i2, int i3, LayoutDirection layoutDirection, androidx.compose.ui.layout.t1 t1Var, int i4) {
        int iG0 = t1Var.g0(this.f3560i.f3537a);
        if (iG0 == Integer.MIN_VALUE) {
            return 0;
        }
        int i5 = i4 - iG0;
        return layoutDirection == LayoutDirection.Rtl ? (i2 - i3) - i5 : i5;
    }

    @Override // androidx.compose.foundation.layout.k
    public final Integer f(androidx.compose.ui.layout.t1 t1Var) {
        return Integer.valueOf(t1Var.g0(this.f3560i.f3537a));
    }
}
