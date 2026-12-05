package in.swiggy.android.analytics.appsflyer;

import com.appsflyer.AFInAppEventType;
import in.swiggy.android.commons.utils.AppType;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends com.bumptech.glide.f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final d f29962j = new d();

    public final String Q(AppType appType) {
        appType.getClass();
        return c.f29961a[appType.ordinal()] == 1 ? "af_toing_addtocart" : AFInAppEventType.ADD_TO_CART;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof d);
    }

    public final int hashCode() {
        return 1143550685;
    }

    public final String toString() {
        return "AddToCart";
    }
}
