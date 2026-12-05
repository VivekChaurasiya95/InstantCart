package in.swiggy.android.imOverlay.multivariant.viewmodel;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IFeatureFlags f52613a;
    public final Lazy b = LazyKt.lazy(new in.swiggy.android.fragments.scenesOnboarding.c(this, 8));

    public g(IFeatureFlags iFeatureFlags) {
        this.f52613a = iFeatureFlags;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
