package in.swiggy.android.analytics.thirdparty.moengage;

import in.swiggy.android.commons.utils.AppType;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends com.payu.crashlogger.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f30132a = new j();

    public final String X(AppType appType) {
        appType.getClass();
        return i.f30131a[appType.ordinal()] == 1 ? "Toing Order Payment Failed" : "Food Order Payment Failed";
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof j);
    }

    public final int hashCode() {
        return 1481239699;
    }

    public final String toString() {
        return "OrderPaymentFailed";
    }
}
