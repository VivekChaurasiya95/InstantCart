package in.swiggy.android.analytics.thirdparty.moengage;

import in.swiggy.android.commons.utils.AppType;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends com.payu.crashlogger.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f30126a = new d();

    public final String X(AppType appType) {
        appType.getClass();
        return c.f30125a[appType.ordinal()] == 1 ? "Toing Collection Listing Viewed" : "Collection Listing Viewed";
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof d);
    }

    public final int hashCode() {
        return -1856532775;
    }

    public final String toString() {
        return "CollectionListingDisplayed";
    }
}
