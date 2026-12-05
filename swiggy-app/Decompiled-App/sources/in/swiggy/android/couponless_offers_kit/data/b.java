package in.swiggy.android.couponless_offers_kit.data;

import in.swiggy.android.couponless_offers_kit.data.discount.CouponLessCroutonData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CouponLessCroutonData f39087a;

    public b(CouponLessCroutonData couponLessCroutonData) {
        this.f39087a = couponLessCroutonData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.e(this.f39087a, ((b) obj).f39087a);
    }

    public final int hashCode() {
        CouponLessCroutonData couponLessCroutonData = this.f39087a;
        if (couponLessCroutonData == null) {
            return 0;
        }
        return couponLessCroutonData.hashCode();
    }

    public final String toString() {
        return "ShowCouponLessNudge(couponLessCroutonData=" + this.f39087a + ")";
    }
}
