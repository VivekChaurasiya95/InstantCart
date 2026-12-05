package in.swiggy.android.dish.impl;

import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.dishkit.m;
import in.swiggy.android.dishkit.q;
import in.swiggy.android.dishkit.u;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MutableLiveData f43725a;
    public final MutableLiveData b;

    public a() {
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f43725a = mutableLiveData;
        this.b = mutableLiveData;
    }

    public final void a(MenuItem menuItem, Restaurant restaurant) {
        menuItem.getClass();
        restaurant.getClass();
        this.f43725a.setValue(new l(new m(menuItem, restaurant)));
    }

    public final MutableLiveData b() {
        return this.b;
    }

    public final void c(MenuItem menuItem, Restaurant restaurant) {
        menuItem.getClass();
        restaurant.getClass();
        this.f43725a.setValue(new l(new q(menuItem, restaurant)));
    }

    public final void d(ListingCardEntity listingCardEntity) {
        listingCardEntity.getClass();
        this.f43725a.setValue(new l(new u(listingCardEntity)));
    }
}
