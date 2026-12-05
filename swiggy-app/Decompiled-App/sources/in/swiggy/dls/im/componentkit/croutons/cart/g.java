package in.swiggy.dls.im.componentkit.croutons.cart;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f83531a;
    public final String b;

    public g(String str, String str2) {
        str2.getClass();
        this.f83531a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f83531a, gVar.f83531a) && Intrinsics.e(this.b, gVar.b);
    }

    public final int hashCode() {
        String str = this.f83531a;
        return this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("ImCartStackedItemData(image=", this.f83531a, ", productId=", this.b, ")");
    }
}
