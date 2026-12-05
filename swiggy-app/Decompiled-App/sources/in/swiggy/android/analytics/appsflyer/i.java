package in.swiggy.android.analytics.appsflyer;

import com.appsflyer.AFInAppEventType;
import in.swiggy.android.commons.utils.AppType;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends com.bumptech.glide.f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final i f29967j = new i();

    public final String Q(AppType appType) {
        appType.getClass();
        return h.f29966a[appType.ordinal()] == 1 ? "af_toing_completeregistration" : AFInAppEventType.COMPLETE_REGISTRATION;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof i);
    }

    public final int hashCode() {
        return 31790647;
    }

    public final String toString() {
        return "SignUp";
    }
}
