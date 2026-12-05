package in.swiggy.android.feature.location;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.feature.bottombar.c;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IFeatureFlags f49535a;
    public final Lazy b;

    public a(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        this.f49535a = iFeatureFlags;
        this.b = LazyKt.lazy(new c(this, 4));
    }
}
