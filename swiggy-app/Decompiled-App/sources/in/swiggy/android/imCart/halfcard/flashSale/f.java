package in.swiggy.android.imCart.halfcard.flashSale;

import in.swiggy.android.imCart.data.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f52365a;
    public final String b;

    public f(l lVar, String str) {
        this.f52365a = lVar;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f52365a.equals(fVar.f52365a) && Intrinsics.e(this.b, fVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f52365a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "QuantityThreshold(cartItem=" + this.f52365a + ", screenName=" + this.b + ")";
    }
}
