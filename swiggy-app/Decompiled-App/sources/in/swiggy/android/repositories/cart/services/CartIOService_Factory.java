package in.swiggy.android.repositories.cart.services;

import android.content.Context;

/* JADX INFO: loaded from: classes6.dex */
public final class CartIOService_Factory implements dagger.internal.e {
    private final dagger.internal.e contextProvider;
    private final dagger.internal.e locationContextProvider;
    private final dagger.internal.e persistentContextServiceProvider;
    private final dagger.internal.e userProvider;

    private CartIOService_Factory(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4) {
        this.contextProvider = eVar;
        this.persistentContextServiceProvider = eVar2;
        this.locationContextProvider = eVar3;
        this.userProvider = eVar4;
    }

    public static CartIOService_Factory create(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4) {
        return new CartIOService_Factory(eVar, eVar2, eVar3, eVar4);
    }

    public static CartIOService newInstance(Context context, in.swiggy.android.repositories.saveablecontexts.a aVar, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.repositories.interfaces.a aVar2) {
        return new CartIOService(context, aVar, bVar, aVar2);
    }

    @Override // javax.inject.a
    public CartIOService get() {
        return newInstance((Context) this.contextProvider.get(), (in.swiggy.android.repositories.saveablecontexts.a) this.persistentContextServiceProvider.get(), (in.swiggy.koordinates.compass.core.b) this.locationContextProvider.get(), (in.swiggy.android.repositories.interfaces.a) this.userProvider.get());
    }
}
