package in.swiggy.android.compose.search.result.filters;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes5.dex */
public final class y implements androidx.compose.ui.window.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36861a;

    public y(int i2) {
        this.f36861a = i2;
    }

    @Override // androidx.compose.ui.window.u
    public final long a(androidx.compose.ui.unit.l lVar, long j2, LayoutDirection layoutDirection, long j3) {
        lVar.getClass();
        layoutDirection.getClass();
        int i2 = lVar.f8734a;
        int i3 = this.f36861a;
        int i4 = i2 - i3;
        int i5 = ((int) (j2 >> 32)) - ((int) (j3 >> 32));
        if (i5 < 0) {
            i5 = 0;
        }
        int iD = kotlin.ranges.r.d(i4, 0, i5);
        int i6 = lVar.b - i3;
        return (((long) iD) << 32) | (((long) (i6 >= 0 ? i6 : 0)) & 4294967295L);
    }
}
