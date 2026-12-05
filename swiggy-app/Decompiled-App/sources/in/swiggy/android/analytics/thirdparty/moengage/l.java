package in.swiggy.android.analytics.thirdparty.moengage;

import in.swiggy.android.commons.utils.AppType;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends com.payu.crashlogger.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f30134a = new l();

    public final String X(AppType appType) {
        appType.getClass();
        return k.f30133a[appType.ordinal()] == 1 ? "Toing RX page view " : "Restaurant Menu Viewed";
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof l);
    }

    public final int hashCode() {
        return 71067263;
    }

    public final String toString() {
        return "RestaurantViewed";
    }
}
