package in.swiggy.android.analytics.appsflyer;

import com.appsflyer.AFInAppEventType;
import in.swiggy.android.commons.utils.AppType;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends com.bumptech.glide.f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final g f29965j = new g();

    public final String Q(AppType appType) {
        appType.getClass();
        return f.f29964a[appType.ordinal()] == 1 ? "af_toing_purchase" : AFInAppEventType.PURCHASE;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof g);
    }

    public final int hashCode() {
        return -1492292176;
    }

    public final String toString() {
        return "OrderConfirmed";
    }
}
