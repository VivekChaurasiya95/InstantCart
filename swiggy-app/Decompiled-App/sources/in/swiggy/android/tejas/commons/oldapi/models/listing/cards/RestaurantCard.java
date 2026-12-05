package in.swiggy.android.tejas.commons.oldapi.models.listing.cards;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.feature.listing.base.BaseCard;
import in.swiggy.android.tejas.commons.oldapi.models.listing.c;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public class RestaurantCard extends BaseCard {

    @SerializedName("data")
    public Restaurant mRestaurant;

    @SerializedName("scrubber")
    private c mScrubberData;

    @Override // in.swiggy.android.tejas.commons.feature.listing.base.BaseCard
    public final String toString() {
        return m.t().c(this);
    }
}
