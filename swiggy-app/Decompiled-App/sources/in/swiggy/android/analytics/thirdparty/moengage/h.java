package in.swiggy.android.analytics.thirdparty.moengage;

import in.swiggy.android.commons.utils.AppType;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends com.payu.crashlogger.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f30130a = new h();

    public final String X(AppType appType) {
        appType.getClass();
        return g.f30129a[appType.ordinal()] == 1 ? "Toing Order confirmed" : "Food Order Confirmed";
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof h);
    }

    public final int hashCode() {
        return 685994511;
    }

    public final String toString() {
        return "OrderConfirmed";
    }
}
