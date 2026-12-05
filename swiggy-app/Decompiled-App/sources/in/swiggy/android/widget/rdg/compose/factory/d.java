package in.swiggy.android.widget.rdg.compose.factory;

import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d implements dagger.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f76624a;
    public final /* synthetic */ in.swiggy.android.tejas.feature.listing.rdg.model.a b;

    public /* synthetic */ d(e eVar, in.swiggy.android.tejas.feature.listing.rdg.model.a aVar) {
        this.f76624a = eVar;
        this.b = aVar;
    }

    @Override // dagger.a
    public final Object get() {
        Object obj = this.f76624a.f76626c.get();
        obj.getClass();
        String str = this.b.a().a().getRestaurant().mId;
        str.getClass();
        return CartServiceProviderExtensionsKt.getCartServiceForRestaurant((ICartServiceProvider) obj, str);
    }
}
