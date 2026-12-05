package in.swiggy.android.overlays.imRatingCrouton.util;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61414a;
    public final int b;

    public b(String str, int i2) {
        str.getClass();
        this.f61414a = str;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f61414a, bVar.f61414a) && this.b == bVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.f61414a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.j(this.b, "RatingItem(productId=", this.f61414a, ", rating=", ")");
    }
}
