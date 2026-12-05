package in.swiggy.android.tejas.oldapi.models;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSlug;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public class c {
    public static final String CAROUSEL_TYPE_COLLECTION = "collection";
    public static final String CAROUSEL_TYPE_COLLECTION_V2 = "restaurantCollectionV2";
    public static final String CAROUSEL_TYPE_DEEPLINK = "deeplink";
    public static final String CAROUSEL_TYPE_RESTAURANT = "restaurant";
    public static final String CAROUSEL_TYPE_STATIC = "static";
    public static final String ITEM_LINK_NOTIFICATION = "NOTIFICATION";
    public static final String ITEM_LINK_OFFER = "OFFERS";
    public static final String ITEM_LINK_ORDERS = "ORDERS";
    public static final String ITEM_LINK_POP = "POP";
    public static final String ITEM_LINK_REFERRAL = "REFERRAL";
    public static final String ITEM_LINK_SUPER = "SUPER-LANDING";

    @SerializedName("adTrackingID")
    public String adTrackingID;

    @SerializedName("bannerId")
    public String mBannerId;

    @SerializedName(EntityTileTextContainer.TITLE)
    public String mBannerName;

    @SerializedName(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY)
    public String mCity;

    @SerializedName("creativeId")
    public String mItemImagePath;

    @SerializedName("link")
    public String mItemLink;

    @SerializedName("type")
    public String mItemType;

    @SerializedName("restaurantSlug")
    public RestaurantSlug mRestaurantSlug;

    @SerializedName("subtitle")
    public String mSubTitle;

    @SerializedName("restaurantUuid")
    public String mUuid;

    public final String toString() {
        return m.t().c(this);
    }
}
