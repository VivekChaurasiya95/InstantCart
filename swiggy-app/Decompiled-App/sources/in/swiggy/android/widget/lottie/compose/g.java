package in.swiggy.android.widget.lottie.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f74781a;
    public final int b;

    public g(String str, int i2) {
        str.getClass();
        this.f74781a = str;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f74781a, gVar.f74781a) && this.b == gVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.f74781a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.j(this.b, "LottieDynamicImage(imageId=", this.f74781a, ", cornerRadiusDp=", ")");
    }
}
