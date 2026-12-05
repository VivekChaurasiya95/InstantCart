package in.swiggy.android.dls.compose.filterchip.dropdown;

import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.u;

/* JADX INFO: loaded from: classes6.dex */
public final class o implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f44248a;
    public final int b;

    public o(int i2, int i3) {
        this.f44248a = i2;
        this.b = i3;
    }

    @Override // androidx.compose.ui.window.u
    public final long a(androidx.compose.ui.unit.l lVar, long j2, LayoutDirection layoutDirection, long j3) {
        int i2;
        lVar.getClass();
        layoutDirection.getClass();
        int i3 = lVar.f8734a;
        int i4 = lVar.b;
        if (i3 < 0) {
            i2 = 0;
        } else {
            int i5 = (int) (j3 >> 32);
            int i6 = (int) (j2 >> 32);
            int i7 = i6 - i3;
            int i8 = this.f44248a;
            i2 = i5 > i7 ? (i6 - i5) - i8 : i3 - i8;
        }
        int i9 = this.b;
        int i10 = (int) (j3 & 4294967295L);
        return (((long) (((((int) (j2 & 4294967295L)) - i4) - i9) - lVar.a() < i10 ? (lVar.f8736d + i9) - i10 : i4 - i9)) & 4294967295L) | (((long) i2) << 32);
    }
}
