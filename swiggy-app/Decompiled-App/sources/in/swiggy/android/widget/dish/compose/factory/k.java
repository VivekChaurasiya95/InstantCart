package in.swiggy.android.widget.dish.compose.factory;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes8.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f70792a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f70793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f70794d;

    public k(int i2, float f2, float f3, int i3) {
        this.f70792a = i2;
        this.b = f2;
        this.f70793c = i3;
        this.f70794d = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f70792a == kVar.f70792a && Float.compare(this.b, kVar.b) == 0 && this.f70793c == kVar.f70793c && Float.compare(this.f70794d, kVar.f70794d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f70794d) + androidx.camera.camera2.internal.l.b(this.f70793c, a1.c(this.b, Integer.hashCode(this.f70792a) * 31, 31), 31);
    }

    public final String toString() {
        return "CreativeDimensions(widthPx=" + this.f70792a + ", widthDp=" + this.b + ", heightPx=" + this.f70793c + ", heightDp=" + this.f70794d + ")";
    }
}
