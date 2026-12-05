package in.swiggy.android.widget.compact.item.v2.compose.kit;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f69819a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f69820c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f69821d;

    public /* synthetic */ i(int i2, int i3, int i4, int i5, int i6) {
        this(i2, (i5 & 2) != 0 ? 0 : i3, 0, (i5 & 8) != 0 ? 0 : i4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f69819a == iVar.f69819a && this.b == iVar.b && this.f69820c == iVar.f69820c && this.f69821d == iVar.f69821d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f69821d) + l.b(this.f69820c, l.b(this.b, Integer.hashCode(this.f69819a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.h(this.f69820c, this.f69821d, ", bottomDp=", ")", w.u("CompactItemV2RatingMargins(startDp=", ", topDp=", this.f69819a, this.b, ", endDp="));
    }

    public i(int i2, int i3, int i4, int i5) {
        this.f69819a = i2;
        this.b = i3;
        this.f69820c = i4;
        this.f69821d = i5;
    }
}
