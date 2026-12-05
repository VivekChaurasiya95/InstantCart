package in.swiggy.android.restaurantlistingpage;

import android.view.View;
import android.view.ViewStub;
import androidx.fragment.app.FragmentManager;
import in.swiggy.android.feature.menuv2.fragment.MenuItemDetailsBottomSheetFragmentV2;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.Optional;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class h implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62863a;
    public final /* synthetic */ RestaurantListingFragment b;

    public /* synthetic */ h(RestaurantListingFragment restaurantListingFragment, int i2) {
        this.f62863a = i2;
        this.b = restaurantListingFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        FragmentManager supportFragmentManager;
        ViewStub viewStub;
        ViewStub viewStub2;
        int i2 = this.f62863a;
        View viewInflate = null;
        RestaurantListingFragment restaurantListingFragment = this.b;
        switch (i2) {
            case 0:
                ListingCardEntity listingCardEntity = (ListingCardEntity) obj;
                int i3 = RestaurantListingFragment.y1;
                listingCardEntity.getClass();
                if (listingCardEntity instanceof MenuItemV2Entity) {
                    MenuItemV2Entity menuItemV2Entity = (MenuItemV2Entity) listingCardEntity;
                    MenuItem menuItem = menuItemV2Entity.getData().getMenuItem();
                    Restaurant restaurant = menuItemV2Entity.getData().getRestaurant();
                    AnalyticsData analyticsData = menuItemV2Entity.getAnalyticsData();
                    AnalyticsData restaurantAnalyticsData = menuItemV2Entity.getRestaurantAnalyticsData();
                    Optional optional = restaurantListingFragment.p1;
                    if (optional == null) {
                        Intrinsics.l("navigator");
                        throw null;
                    }
                    if (!optional.isPresent()) {
                        optional = null;
                    }
                    if (optional != null && ((in.swiggy.android.commonapp.navigator.g) optional.get()) != null && (supportFragmentManager = restaurantListingFragment.getSupportFragmentManager()) != null) {
                        in.swiggy.android.tejas.feature.relevance.b bVar = restaurantListingFragment.g1;
                        if (bVar == null) {
                            Intrinsics.l("relevanceManager");
                            throw null;
                        }
                        restaurant.getClass();
                        int i4 = MenuItemDetailsBottomSheetFragmentV2.b2;
                        in.swiggy.android.dodineoutwidgets.di.a.M(in.swiggy.android.commonapp.navigator.a.n(menuItem, restaurant, analyticsData, restaurantAnalyticsData, bVar), supportFragmentManager, "MenuItemDetailsBottomSheetFragmentV2", false);
                    }
                }
                return Unit.f87273a;
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i5 = RestaurantListingFragment.y1;
                androidx.compose.runtime.internal.b bVar2 = ((in.swiggy.android.restaurantlistingpage.databinding.a) restaurantListingFragment.t1()).x.w;
                bVar2.getClass();
                try {
                    if (bVar2.m()) {
                        viewInflate = (View) bVar2.f6553c;
                    } else if (zBooleanValue && (viewStub = (ViewStub) bVar2.f6552a) != null) {
                        viewInflate = viewStub.inflate();
                    }
                    break;
                } catch (Exception unused) {
                }
                if (viewInflate != null) {
                    in.swiggy.android.feature.logout.a.c(viewInflate);
                }
                return viewInflate;
            default:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                int i6 = RestaurantListingFragment.y1;
                androidx.compose.runtime.internal.b bVar3 = ((in.swiggy.android.restaurantlistingpage.databinding.a) restaurantListingFragment.t1()).x.y;
                bVar3.getClass();
                try {
                    if (bVar3.m()) {
                        viewInflate = (View) bVar3.f6553c;
                    } else if (zBooleanValue2 && (viewStub2 = (ViewStub) bVar3.f6552a) != null) {
                        viewInflate = viewStub2.inflate();
                    }
                    break;
                } catch (Exception unused2) {
                }
                if (viewInflate != null) {
                    in.swiggy.android.feature.logout.a.c(viewInflate);
                }
                return viewInflate;
        }
    }
}
