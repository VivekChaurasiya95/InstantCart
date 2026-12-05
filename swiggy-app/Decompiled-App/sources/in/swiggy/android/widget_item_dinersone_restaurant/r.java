package in.swiggy.android.widget_item_dinersone_restaurant;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.LocationInfo;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;

/* JADX INFO: loaded from: classes8.dex */
public final class r extends q {
    public final DinersoneRestaurantEntity X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(DinersoneRestaurantEntity dinersoneRestaurantEntity, int i2, int i3, int i4, in.swiggy.android.analytics.interfaces.a aVar, String str, in.swiggy.android.exoplayer.b bVar, IFeatureFlags iFeatureFlags) {
        super(dinersoneRestaurantEntity, i2, i3, i4, aVar, str, bVar, iFeatureFlags);
        str.getClass();
        this.X = dinersoneRestaurantEntity;
    }

    @Override // in.swiggy.android.widget_item_dinersone_restaurant.q
    public final String V0() {
        LocationInfo locationInfo = this.X.getData().getLocationInfo();
        if (locationInfo != null) {
            return locationInfo.getDistanceString();
        }
        return null;
    }
}
