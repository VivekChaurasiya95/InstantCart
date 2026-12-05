package in.swiggy.android.repositories.cart.services;

import android.app.Application;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes6.dex */
public final class CartServiceFactory_Factory implements dagger.internal.e {
    private final dagger.internal.e applicationProvider;
    private final dagger.internal.e dineoutCartIOServiceProvider;
    private final dagger.internal.e locationContextProvider;
    private final dagger.internal.e persistentContextServiceProvider;
    private final dagger.internal.e sharedPreferencesProvider;
    private final dagger.internal.e userProvider;

    private CartServiceFactory_Factory(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, dagger.internal.e eVar5, dagger.internal.e eVar6) {
        this.applicationProvider = eVar;
        this.persistentContextServiceProvider = eVar2;
        this.locationContextProvider = eVar3;
        this.sharedPreferencesProvider = eVar4;
        this.userProvider = eVar5;
        this.dineoutCartIOServiceProvider = eVar6;
    }

    public static CartServiceFactory_Factory create(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, dagger.internal.e eVar5, dagger.internal.e eVar6) {
        return new CartServiceFactory_Factory(eVar, eVar2, eVar3, eVar4, eVar5, eVar6);
    }

    public static CartServiceFactory newInstance(Application application, in.swiggy.android.repositories.saveablecontexts.a aVar, in.swiggy.koordinates.compass.core.b bVar, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.a aVar2, in.swiggy.android.repositories.cart.b bVar2) {
        return new CartServiceFactory(application, aVar, bVar, sharedPreferences, aVar2, bVar2);
    }

    @Override // javax.inject.a
    public CartServiceFactory get() {
        return newInstance((Application) this.applicationProvider.get(), (in.swiggy.android.repositories.saveablecontexts.a) this.persistentContextServiceProvider.get(), (in.swiggy.koordinates.compass.core.b) this.locationContextProvider.get(), (SharedPreferences) this.sharedPreferencesProvider.get(), (in.swiggy.android.repositories.interfaces.a) this.userProvider.get(), (in.swiggy.android.repositories.cart.b) this.dineoutCartIOServiceProvider.get());
    }
}
