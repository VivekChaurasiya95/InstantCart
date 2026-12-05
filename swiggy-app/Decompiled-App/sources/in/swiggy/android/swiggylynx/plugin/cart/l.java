package in.swiggy.android.swiggylynx.plugin.cart;

import defpackage.w;

/* JADX INFO: loaded from: classes7.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f65086a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f65087c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f65088d;

    public l(int i2, int i3, int i4, int i5) {
        this.f65086a = i2;
        this.b = i3;
        this.f65087c = i4;
        this.f65088d = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f65086a == lVar.f65086a && this.b == lVar.b && this.f65087c == lVar.f65087c && this.f65088d == lVar.f65088d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f65088d) + androidx.camera.camera2.internal.l.b(this.f65087c, androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f65086a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.h(this.f65087c, this.f65088d, ", nativeItemCount=", ")", w.u("UpdateCartCountSnapshot(portalCartCount=", ", portalItemCount=", this.f65086a, this.b, ", nativeCartCount="));
    }
}
