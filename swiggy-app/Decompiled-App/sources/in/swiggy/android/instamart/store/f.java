package in.swiggy.android.instamart.store;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IFeatureFlags f54136a;
    public final in.swiggy.android.apputils.bottombar.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f54137c;

    public f(IFeatureFlags iFeatureFlags, in.swiggy.android.apputils.bottombar.d dVar) {
        iFeatureFlags.getClass();
        dVar.getClass();
        this.f54136a = iFeatureFlags;
        this.b = dVar;
        this.f54137c = LazyKt.lazy(new in.swiggy.android.fragments.scenesOnboarding.c(this, 20));
    }
}
