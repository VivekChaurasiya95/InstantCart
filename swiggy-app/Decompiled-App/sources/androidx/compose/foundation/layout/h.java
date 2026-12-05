package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements g, j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f3571a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f3572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f3573d;

    public h(float f2, boolean z, i iVar) {
        this.f3571a = f2;
        this.b = z;
        this.f3572c = iVar;
        this.f3573d = f2;
    }

    @Override // androidx.compose.foundation.layout.j
    public final void a(androidx.compose.ui.unit.d dVar, int i2, int[] iArr, int[] iArr2) {
        z(dVar, i2, iArr, LayoutDirection.Ltr, iArr2);
    }

    @Override // androidx.compose.foundation.layout.g, androidx.compose.foundation.layout.j
    public final float e() {
        return this.f3573d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return androidx.compose.ui.unit.g.c(this.f3571a, hVar.f3571a) && this.b == hVar.b && Intrinsics.e(this.f3572c, hVar.f3572c);
    }

    public final int hashCode() {
        int iC = defpackage.w.c(Float.hashCode(this.f3571a) * 31, 31, this.b);
        i iVar = this.f3572c;
        return iC + (iVar == null ? 0 : iVar.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.b ? "" : "Absolute");
        sb.append("Arrangement#spacedAligned(");
        sb.append((Object) androidx.compose.ui.unit.g.d(this.f3571a));
        sb.append(", ");
        sb.append(this.f3572c);
        sb.append(')');
        return sb.toString();
    }

    @Override // androidx.compose.foundation.layout.g
    public final void z(androidx.compose.ui.unit.d dVar, int i2, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
        int i3;
        if (iArr.length == 0) {
            return;
        }
        int iS = dVar.S(this.f3571a);
        boolean z = this.b && layoutDirection == LayoutDirection.Rtl;
        if (z) {
            int length = iArr.length;
            int i4 = 0;
            int iMin = 0;
            int i5 = 0;
            while (i4 < length) {
                int iMax = Math.max(0, i2 - iArr[i4]);
                iArr2[i5] = iMax;
                iMin = Math.min(iS, iMax);
                i2 = iArr2[i5] - iMin;
                i4++;
                i5++;
            }
            i3 = i2 + iMin;
        } else {
            int length2 = iArr.length;
            int i6 = 0;
            int i7 = 0;
            int i8 = 0;
            int i9 = 0;
            while (i6 < length2) {
                int i10 = iArr[i6];
                int iMin2 = Math.min(i7, i2 - i10);
                iArr2[i9] = iMin2;
                int iMin3 = Math.min(iS, (i2 - iMin2) - i10);
                int i11 = iArr2[i9] + i10 + iMin3;
                i6++;
                i8 = iMin3;
                i7 = i11;
                i9++;
            }
            i3 = i2 - (i7 - i8);
        }
        i iVar = this.f3572c;
        if (iVar == null || i3 <= 0) {
            return;
        }
        int iE = iVar.e(i3, layoutDirection);
        if (z) {
            iE -= i3;
        }
        if (iE != 0) {
            int length3 = iArr2.length;
            for (int i12 = 0; i12 < length3; i12++) {
                iArr2[i12] = iArr2[i12] + iE;
            }
        }
    }
}
