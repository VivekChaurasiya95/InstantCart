package in.swiggy.android.foodcartcommons.services;

import in.swiggy.android.repositories.cart.services.CartService;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements in.swiggy.android.customisationsheets.utils.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51306a;
    public final /* synthetic */ MenuItem b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Restaurant f51307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CartService f51308d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f51309e;

    public /* synthetic */ a(b bVar, MenuItem menuItem, Restaurant restaurant, CartService cartService, int i2) {
        this.f51306a = i2;
        this.f51309e = bVar;
        this.b = menuItem;
        this.f51307c = restaurant;
        this.f51308d = cartService;
    }

    @Override // in.swiggy.android.customisationsheets.utils.b
    public final void a() {
        int i2 = this.f51306a;
        CartService cartService = this.f51308d;
        Restaurant restaurant = this.f51307c;
        MenuItem menuItem = this.b;
        b bVar = this.f51309e;
        switch (i2) {
            case 0:
                b.C(bVar, menuItem, restaurant, cartService);
                break;
            case 1:
                b.C(bVar, menuItem, restaurant, cartService);
                break;
            case 2:
                b.C(bVar, menuItem, restaurant, cartService);
                break;
            default:
                b.C(bVar, menuItem, restaurant, cartService);
                break;
        }
    }
}
