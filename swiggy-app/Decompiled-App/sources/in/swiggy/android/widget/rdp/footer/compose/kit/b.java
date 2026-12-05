package in.swiggy.android.widget.rdp.footer.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f76702a;
    public final String b;

    public b(int i2, String str) {
        this.f76702a = i2;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f76702a == bVar.f76702a && Intrinsics.e(this.b, bVar.b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f76702a) * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.k(this.f76702a, "CtaTap(index=", ", ctaLink=", this.b, ")");
    }
}
