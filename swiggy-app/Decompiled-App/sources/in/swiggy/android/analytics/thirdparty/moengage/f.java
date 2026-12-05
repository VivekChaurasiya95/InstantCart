package in.swiggy.android.analytics.thirdparty.moengage;

import in.swiggy.android.commons.utils.AppType;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends com.payu.crashlogger.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f30128a = new f();

    public final String X(AppType appType) {
        appType.getClass();
        return e.f30127a[appType.ordinal()] == 1 ? "Toing First Order Confirmed" : "Food First Order Confirmed";
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof f);
    }

    public final int hashCode() {
        return 876220380;
    }

    public final String toString() {
        return "FirstOrder";
    }
}
