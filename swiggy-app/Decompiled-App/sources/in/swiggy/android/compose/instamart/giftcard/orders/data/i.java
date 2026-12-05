package in.swiggy.android.compose.instamart.giftcard.orders.data;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes5.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33399a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f33400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f33401d;

    public i(int i2, int i3, int i4, int i5) {
        this.f33399a = i2;
        this.b = i3;
        this.f33400c = i4;
        this.f33401d = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f33399a == iVar.f33399a && this.b == iVar.b && this.f33400c == iVar.f33400c && this.f33401d == iVar.f33401d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f33401d) + l.b(this.f33400c, l.b(this.b, Integer.hashCode(this.f33399a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.h(this.f33400c, this.f33401d, ", right=", ")", w.u("OrderPadding(top=", ", bottom=", this.f33399a, this.b, ", left="));
    }
}
