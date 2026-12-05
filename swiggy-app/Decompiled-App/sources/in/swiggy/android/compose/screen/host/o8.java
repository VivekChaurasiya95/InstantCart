package in.swiggy.android.compose.screen.host;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class o8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35329a;
    public final String b;

    public /* synthetic */ o8(String str, int i2) {
        this((i2 & 1) != 0 ? null : str, (String) null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o8)) {
            return false;
        }
        o8 o8Var = (o8) obj;
        return Intrinsics.e(this.f35329a, o8Var.f35329a) && Intrinsics.e(this.b, o8Var.b);
    }

    public final int hashCode() {
        String str = this.f35329a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("CartPriceState(currentPrice=", this.f35329a, ", originalPrice=", this.b, ")");
    }

    public o8(String str, String str2) {
        this.f35329a = str;
        this.b = str2;
    }
}
