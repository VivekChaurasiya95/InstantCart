package in.swiggy.android.imCart.crouton.compose;

import in.swiggy.android.couponless_offers_kit.data.discount.CouponLessCroutonData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CouponLessCroutonData f52083a;

    public c(CouponLessCroutonData couponLessCroutonData) {
        couponLessCroutonData.getClass();
        this.f52083a = couponLessCroutonData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.f52083a, ((c) obj).f52083a);
    }

    public final int hashCode() {
        return this.f52083a.hashCode();
    }

    public final String toString() {
        return "Show(data=" + this.f52083a + ")";
    }
}
