package in.swiggy.android.analytics.thirdparty.moengage;

import in.swiggy.android.commons.utils.AppType;

/* JADX INFO: loaded from: classes3.dex */
public final class n extends com.payu.crashlogger.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f30136a = new n();

    public final String X(AppType appType) {
        appType.getClass();
        return m.f30135a[appType.ordinal()] == 1 ? "Toing Search Results Displayed" : "Food Search Results Displayed";
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof n);
    }

    public final int hashCode() {
        return -572985762;
    }

    public final String toString() {
        return "SearchResultDisplayed";
    }
}
