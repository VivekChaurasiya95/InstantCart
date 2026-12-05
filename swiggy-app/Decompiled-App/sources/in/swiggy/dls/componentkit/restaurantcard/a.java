package in.swiggy.dls.componentkit.restaurantcard;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f81759a;
    public final /* synthetic */ RestaurantCardItem b;

    public /* synthetic */ a(RestaurantCardItem restaurantCardItem, int i2) {
        this.f81759a = i2;
        this.b = restaurantCardItem;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f81759a;
        RestaurantCardItem restaurantCardItem = this.b;
        switch (i2) {
            case 0:
                int i3 = RestaurantCardItem.s;
                return Integer.valueOf(restaurantCardItem.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_offer_icon_height));
            case 1:
                int i4 = RestaurantCardItem.s;
                return Integer.valueOf(restaurantCardItem.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_18dp));
            case 2:
                return RestaurantCardItem.a(restaurantCardItem);
            case 3:
                return RestaurantCardItem.d(restaurantCardItem);
            case 4:
                return RestaurantCardItem.e(restaurantCardItem);
            default:
                restaurantCardItem.b.f80330a.performClick();
                return Unit.f87273a;
        }
    }
}
