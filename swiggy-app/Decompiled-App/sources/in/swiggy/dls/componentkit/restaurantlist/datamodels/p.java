package in.swiggy.dls.componentkit.restaurantlist.datamodels;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class p implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f81901a;
    public final /* synthetic */ RestaurantListItem b;

    public /* synthetic */ p(RestaurantListItem restaurantListItem, int i2) {
        this.f81901a = i2;
        this.b = restaurantListItem;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f81901a;
        RestaurantListItem restaurantListItem = this.b;
        switch (i2) {
            case 0:
                return RestaurantListItem.q(restaurantListItem);
            case 1:
                return RestaurantListItem.w(restaurantListItem);
            default:
                return RestaurantListItem.o(restaurantListItem);
        }
    }
}
