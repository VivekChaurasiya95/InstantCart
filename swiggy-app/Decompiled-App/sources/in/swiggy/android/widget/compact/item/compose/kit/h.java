package in.swiggy.android.widget.compact.item.compose.kit;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f69717a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f69718c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f69719d;

    public /* synthetic */ h(int i2, int i3, int i4, int i5, int i6) {
        this(i2, (i5 & 2) != 0 ? 0 : i3, 0, (i5 & 8) != 0 ? 0 : i4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f69717a == hVar.f69717a && this.b == hVar.b && this.f69718c == hVar.f69718c && this.f69719d == hVar.f69719d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f69719d) + l.b(this.f69718c, l.b(this.b, Integer.hashCode(this.f69717a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.h(this.f69718c, this.f69719d, ", bottomDp=", ")", w.u("CompactItemRatingMargins(startDp=", ", topDp=", this.f69717a, this.b, ", endDp="));
    }

    public h(int i2, int i3, int i4, int i5) {
        this.f69717a = i2;
        this.b = i3;
        this.f69718c = i4;
        this.f69719d = i5;
    }
}
