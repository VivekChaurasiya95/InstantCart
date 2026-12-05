package in.swiggy.android.feature.rating.sampling.analytics;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49907a;
    public final int b;

    public a(String str, int i2) {
        this.f49907a = str;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f49907a, aVar.f49907a) && this.b == aVar.b;
    }

    public final int hashCode() {
        String str = this.f49907a;
        return Integer.hashCode(this.b) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.j(this.b, "RatingSampleRatedItem(productId=", this.f49907a, ", rating=", ")");
    }
}
