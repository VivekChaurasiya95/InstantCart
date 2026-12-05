package in.swiggy.android.compose.search.result.filters;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes5.dex */
public final class s implements androidx.compose.ui.window.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36824a;

    public s(int i2) {
        this.f36824a = i2;
    }

    @Override // androidx.compose.ui.window.u
    public final long a(androidx.compose.ui.unit.l lVar, long j2, LayoutDirection layoutDirection, long j3) {
        lVar.getClass();
        layoutDirection.getClass();
        int i2 = lVar.f8734a;
        int i3 = ((int) (j2 >> 32)) - ((int) (j3 >> 32));
        if (i3 < 0) {
            i3 = 0;
        }
        int iD = kotlin.ranges.r.d(i2, 0, i3);
        int i4 = lVar.f8736d + this.f36824a;
        int i5 = ((int) (j2 & 4294967295L)) - ((int) (j3 & 4294967295L));
        if (i5 < 0) {
            i5 = 0;
        }
        return (((long) iD) << 32) | (((long) kotlin.ranges.r.d(i4, 0, i5)) & 4294967295L);
    }
}
