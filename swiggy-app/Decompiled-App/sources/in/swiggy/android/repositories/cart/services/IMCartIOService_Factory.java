package in.swiggy.android.repositories.cart.services;

/* JADX INFO: loaded from: classes6.dex */
public final class IMCartIOService_Factory implements dagger.internal.e {
    private final dagger.internal.e persistentContextServiceProvider;

    private IMCartIOService_Factory(dagger.internal.e eVar) {
        this.persistentContextServiceProvider = eVar;
    }

    public static IMCartIOService_Factory create(dagger.internal.e eVar) {
        return new IMCartIOService_Factory(eVar);
    }

    public static IMCartIOService newInstance(in.swiggy.android.repositories.saveablecontexts.a aVar) {
        return new IMCartIOService(aVar);
    }

    @Override // javax.inject.a
    public IMCartIOService get() {
        return newInstance((in.swiggy.android.repositories.saveablecontexts.a) this.persistentContextServiceProvider.get());
    }
}
