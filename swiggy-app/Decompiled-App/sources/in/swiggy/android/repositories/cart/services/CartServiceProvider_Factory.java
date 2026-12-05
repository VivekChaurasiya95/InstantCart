package in.swiggy.android.repositories.cart.services;

/* JADX INFO: loaded from: classes6.dex */
public final class CartServiceProvider_Factory implements dagger.internal.e {
    private final dagger.internal.e mroCartServiceProvider;

    private CartServiceProvider_Factory(dagger.internal.e eVar) {
        this.mroCartServiceProvider = eVar;
    }

    public static CartServiceProvider_Factory create(dagger.internal.e eVar) {
        return new CartServiceProvider_Factory(eVar);
    }

    public static CartServiceProvider newInstance(IMroCartService iMroCartService) {
        return new CartServiceProvider(iMroCartService);
    }

    @Override // javax.inject.a
    public CartServiceProvider get() {
        return newInstance((IMroCartService) this.mroCartServiceProvider.get());
    }
}
