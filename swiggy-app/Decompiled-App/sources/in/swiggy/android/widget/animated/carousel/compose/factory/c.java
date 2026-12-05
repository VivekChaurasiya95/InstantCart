package in.swiggy.android.widget.animated.carousel.compose.factory;

import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.reels.ReelListingEntity;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements dagger.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f68837a;
    public final /* synthetic */ e b;

    public /* synthetic */ c(f fVar, e eVar) {
        this.f68837a = fVar;
        this.b = eVar;
    }

    @Override // dagger.a
    public final Object get() {
        String str;
        in.swiggy.android.tejas.commons.feature.reels.d data;
        Restaurant restaurantJ;
        ICartServiceProvider iCartServiceProvider = this.f68837a.f68848e;
        e eVar = this.b;
        ReelListingEntity reelListingEntity = (ReelListingEntity) CollectionsKt.firstOrNull(eVar.b);
        if ((reelListingEntity == null || (data = reelListingEntity.getData()) == null || (restaurantJ = data.j()) == null || (str = restaurantJ.mId) == null) && (str = eVar.f68841d) == null) {
            str = "";
        }
        return iCartServiceProvider.getCartService(new CartServiceProviderContext(str, null, 2, null));
    }
}
