package in.swiggy.android.perfmetrics.utils;

import com.newrelic.agent.android.NewRelic;
import in.swiggy.android.analytics.newrelic.m;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f62146a = new b();
    public static volatile Lazy b;

    public final boolean a(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        Lazy lazy = b;
        if (lazy == null) {
            synchronized (this) {
                lazy = b;
                if (lazy == null) {
                    Lazy lazy2 = LazyKt.lazy(new in.swiggy.android.accounts.instamart.a(4, iFeatureFlags));
                    b = lazy2;
                    lazy = lazy2;
                }
            }
        }
        boolean zBooleanValue = ((Boolean) lazy.getF87262a()).booleanValue();
        if (!m.a()) {
            return zBooleanValue;
        }
        try {
            NewRelic.setAttribute("food_degradation_enabled", zBooleanValue);
        } catch (Throwable unused) {
        }
        return zBooleanValue;
    }
}
