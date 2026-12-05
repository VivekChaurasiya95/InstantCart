package in.swiggy.android.repositories.cart.services;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;

/* JADX INFO: loaded from: classes6.dex */
public final class MroUtils_Factory implements dagger.internal.e {
    private final dagger.internal.e featureFlagsProvider;

    private MroUtils_Factory(dagger.internal.e eVar) {
        this.featureFlagsProvider = eVar;
    }

    public static MroUtils_Factory create(dagger.internal.e eVar) {
        return new MroUtils_Factory(eVar);
    }

    public static MroUtils newInstance(IFeatureFlags iFeatureFlags) {
        return new MroUtils(iFeatureFlags);
    }

    @Override // javax.inject.a
    public MroUtils get() {
        return newInstance((IFeatureFlags) this.featureFlagsProvider.get());
    }
}
