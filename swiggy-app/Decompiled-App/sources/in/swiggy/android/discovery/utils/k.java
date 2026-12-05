package in.swiggy.android.discovery.utils;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IFeatureFlags f43209a;
    public final Lazy b;

    public k(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        this.f43209a = iFeatureFlags;
        this.b = LazyKt.lazy(new com.moengage.core.internal.data.reports.l(this, 29));
    }

    public final boolean a() {
        return ((Boolean) this.b.getF87262a()).booleanValue();
    }
}
