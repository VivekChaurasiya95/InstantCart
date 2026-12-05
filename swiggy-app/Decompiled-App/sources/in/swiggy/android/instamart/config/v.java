package in.swiggy.android.instamart.config;

import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f53448a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f53449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f53450d;

    public v(int i2, int i3, int i4, int i5) {
        this.f53448a = i2;
        this.b = i3;
        this.f53449c = i4;
        this.f53450d = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f53448a == vVar.f53448a && this.b == vVar.b && this.f53449c == vVar.f53449c && this.f53450d == vVar.f53450d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f53450d) + androidx.camera.camera2.internal.l.b(this.f53449c, androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f53448a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.h(this.f53449c, this.f53450d, ", errorIconToTitleSpacingPx=", ")", w.u("ReelsShimmerIconSpec(widthPx=", ", heightPx=", this.f53448a, this.b, ", iconToTitleSpacingPx="));
    }
}
