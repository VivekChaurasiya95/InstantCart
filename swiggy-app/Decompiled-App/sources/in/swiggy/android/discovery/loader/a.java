package in.swiggy.android.discovery.loader;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dataencryption.c;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IFeatureFlags f42008a;
    public final Lazy b = LazyKt.lazy(new c(this, 3));

    public a(IFeatureFlags iFeatureFlags) {
        this.f42008a = iFeatureFlags;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
