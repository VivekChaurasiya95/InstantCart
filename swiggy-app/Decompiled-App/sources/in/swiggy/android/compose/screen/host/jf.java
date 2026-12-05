package in.swiggy.android.compose.screen.host;

import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class jf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.menucommons.datamodel.h1 f35136a;
    public final MenuRoute b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ICartServiceProvider f35137c;

    public jf(in.swiggy.android.menucommons.datamodel.h1 h1Var, MenuRoute menuRoute, ICartServiceProvider iCartServiceProvider) {
        h1Var.getClass();
        menuRoute.getClass();
        iCartServiceProvider.getClass();
        this.f35136a = h1Var;
        this.b = menuRoute;
        this.f35137c = iCartServiceProvider;
    }

    public static hf a(ListingCardEntity listingCardEntity) {
        if (listingCardEntity instanceof RestaurantEntity) {
            return new hf((RestaurantEntity) listingCardEntity, listingCardEntity.getRelevance());
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.header.model.f) {
            return new hf(((in.swiggy.android.tejas.feature.menu.header.model.f) listingCardEntity).a().e(), listingCardEntity.getRelevance());
        }
        return null;
    }

    public final void b(RestaurantEntity restaurantEntity) {
        in.swiggy.android.tejas.oldapi.models.cart.m0 m0VarO;
        in.swiggy.android.menucommons.datamodel.h1 h1Var = this.f35136a;
        h1Var.getClass();
        restaurantEntity.getClass();
        h1Var.f56068f = true;
        h1Var.f56064a = restaurantEntity;
        Restaurant data = restaurantEntity.getData();
        MenuRoute menuRoute = this.b;
        data.isSld = menuRoute.f34499e;
        String str = data.mId;
        if (str == null) {
            str = "";
        }
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = this.f35137c.getCartService(new CartServiceProviderContext(str, null, 2, null)).getCart();
        if (cart == null || !Intrinsics.e(cart.g0(), data.mId) || (m0VarO = cart.o()) == null) {
            return;
        }
        m0VarO.i(menuRoute.f34499e);
    }
}
