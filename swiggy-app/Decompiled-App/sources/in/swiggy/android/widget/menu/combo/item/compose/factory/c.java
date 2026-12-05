package in.swiggy.android.widget.menu.combo.item.compose.factory;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f74938a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f74939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f74940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Float f74941e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Float f74942f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f74943g;

    public c(int i2, int i3, int i4, int i5, Float f2, Float f3, int i6) {
        i2 = (i6 & 1) != 0 ? 0 : i2;
        i3 = (i6 & 2) != 0 ? 0 : i3;
        i4 = (i6 & 4) != 0 ? 0 : i4;
        i5 = (i6 & 8) != 0 ? 0 : i5;
        f2 = (i6 & 16) != 0 ? null : f2;
        f3 = (i6 & 32) != 0 ? null : f3;
        boolean z = (i6 & 64) == 0;
        this.f74938a = i2;
        this.b = i3;
        this.f74939c = i4;
        this.f74940d = i5;
        this.f74941e = f2;
        this.f74942f = f3;
        this.f74943g = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f74938a == cVar.f74938a && this.b == cVar.b && this.f74939c == cVar.f74939c && this.f74940d == cVar.f74940d && Intrinsics.e(this.f74941e, cVar.f74941e) && Intrinsics.e(this.f74942f, cVar.f74942f) && this.f74943g == cVar.f74943g;
    }

    public final int hashCode() {
        int iB = l.b(this.f74940d, l.b(this.f74939c, l.b(this.b, Integer.hashCode(this.f74938a) * 31, 31), 31), 31);
        Float f2 = this.f74941e;
        int iHashCode = (iB + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.f74942f;
        return Boolean.hashCode(this.f74943g) + ((iHashCode + (f3 != null ? f3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbU = w.u("ImageDimensions(widthPx=", ", heightPx=", this.f74938a, this.b, ", sourceWidthPx=");
        l.B(this.f74939c, this.f74940d, ", sourceHeightPx=", ", widthFraction=", sbU);
        sbU.append(this.f74941e);
        sbU.append(", heightToWidthRatio=");
        sbU.append(this.f74942f);
        sbU.append(", usesBucketedWidth=");
        return w.q(sbU, this.f74943g, ")");
    }
}
