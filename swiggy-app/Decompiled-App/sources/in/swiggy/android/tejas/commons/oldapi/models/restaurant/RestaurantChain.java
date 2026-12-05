package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.OrderabilityCommunication;
import in.swiggy.android.tejas.commons.oldapi.models.listing.VideoElementRestaurantCard;
import in.swiggy.android.tejas.commons.oldapi.models.listing.VideosListing;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public class RestaurantChain implements Serializable {

    @SerializedName("adTrackingID")
    public String adTrackingID;

    @SerializedName("feeDetails")
    public RestaurantFee feeDetails;

    @SerializedName("sld")
    public boolean isSld;

    @SerializedName("aggregatedDiscountInfo")
    public AggregatedDiscountInfo mAggregatedDiscountInfo;

    @SerializedName(EntityTileTextContainer.AREA)
    public String mArea;

    @SerializedName("availability")
    public RestaurantAvailability mAvailability;

    @SerializedName("avgRatingString")
    public String mAvgRatingString;

    @SerializedName("id")
    public String mId;

    @SerializedName("opened")
    public boolean mIsOpen;
    private boolean mIsParentPromoted;

    @SerializedName("tmpClosed")
    public boolean mIsTmpClosed;

    @SerializedName(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.LOCALITY)
    public String mLocality;

    @SerializedName("name")
    public String mName;
    private String mParentId;

    @SerializedName("avgRating")
    public String mPopularity;

    @SerializedName("slugs")
    public RestaurantSlug mRestaurantSlug;

    @SerializedName("sla")
    public RestaurantSla mSla;

    @SerializedName("slaString")
    public String mSlaString;

    @SerializedName("totalRatingsString")
    public String mTotalRatingsString;

    @SerializedName("uuid")
    public String mUuid;

    @SerializedName("area_name")
    public String newAreaName;

    @SerializedName("orderabilityCommunication")
    public OrderabilityCommunication orderabilityCommunication;
    public Boolean showSwiggyBlackExpressColoredSla;

    @SerializedName("hasVideos")
    public boolean mHasVideos = false;

    @SerializedName("tradeCampaignHeaders")
    public List<TradeCampaignHeader> mTradeCampaignHeaders = new ArrayList(1);

    @SerializedName("menuItems")
    public List<MenuItem> mSearchRestMenuList = new ArrayList();

    @SerializedName("unserviceable")
    public boolean isUnserviceable = false;

    public static RestaurantChain b(Restaurant restaurant) {
        List<VideoElementRestaurantCard> list;
        if (restaurant == null) {
            return null;
        }
        RestaurantChain restaurantChain = new RestaurantChain();
        restaurantChain.mName = restaurant.mName;
        restaurantChain.mId = restaurant.mId;
        restaurantChain.mUuid = restaurant.mUuid;
        restaurantChain.showSwiggyBlackExpressColoredSla = Boolean.valueOf(restaurant.t());
        RestaurantSla restaurantSla = restaurant.sla;
        if (restaurantSla == null) {
            int i2 = restaurant.mEstimatedDeliveryTimeInMinutes;
            int i3 = restaurant.minDeliveryTime;
            int i4 = restaurant.maxDeliveryTime;
            String str = restaurant.mSlaString;
            RestaurantSla restaurantSla2 = new RestaurantSla();
            restaurantSla2.deliveryTime = i2;
            restaurantSla2.minDeliveryTime = i3;
            restaurantSla2.maxDeliveryTime = i4;
            restaurantSla2.slaString = str;
            restaurantChain.mSla = restaurantSla2;
        } else {
            restaurantChain.mSla = restaurantSla;
        }
        restaurantChain.mLocality = restaurant.locality;
        restaurantChain.mArea = restaurant.mArea;
        restaurantChain.mPopularity = restaurant.l();
        restaurantChain.mAvgRatingString = restaurant.mAvgRatingString;
        restaurantChain.mTotalRatingsString = restaurant.mTotalRatingsString;
        RestaurantAvailability restaurantAvailability = restaurant.availability;
        if (restaurantAvailability == null) {
            boolean zQ = restaurant.q();
            String str2 = restaurant.mNextOpenMessage;
            String str3 = restaurant.mNextCloseMessage;
            RestaurantAvailability restaurantAvailability2 = new RestaurantAvailability();
            restaurantAvailability2.isOpen = zQ;
            restaurantAvailability2.nextOpenMessage = str2;
            restaurantAvailability2.nextCloseMessage = str3;
            restaurantChain.mAvailability = restaurantAvailability2;
        } else {
            restaurantChain.mAvailability = restaurantAvailability;
        }
        restaurantChain.mTradeCampaignHeaders = restaurant.mTradeCampaignHeaders;
        restaurantChain.mAggregatedDiscountInfo = restaurant.mAggregatedDiscountInfo;
        VideosListing videosListing = restaurant.mBigCardDisplayVideos;
        restaurantChain.mHasVideos = (videosListing == null || (list = videosListing.videoElements) == null || list.size() <= 0) ? false : true;
        restaurantChain.feeDetails = restaurant.feeDetails;
        restaurantChain.mParentId = restaurant.mId;
        restaurantChain.mIsParentPromoted = restaurant.isPromoted;
        restaurantChain.mSlaString = restaurant.mSlaString;
        restaurantChain.adTrackingID = restaurant.adTrackingID;
        restaurantChain.isSld = restaurant.isSld;
        restaurantChain.orderabilityCommunication = restaurant.orderabilityCommunication;
        restaurantChain.mIsOpen = restaurant.mIsOpen;
        restaurantChain.isUnserviceable = restaurant.isUnserviceable;
        restaurantChain.mIsTmpClosed = restaurant.mIsTmpClosed;
        restaurantChain.newAreaName = restaurant.newAreaName;
        return restaurantChain;
    }

    public final String a() {
        if (!com.bumptech.glide.d.e0(this.mLocality)) {
            return com.bumptech.glide.d.d0(this.newAreaName) ? this.newAreaName : this.mArea;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.mLocality);
        sb.append(", ");
        sb.append(com.bumptech.glide.d.d0(this.newAreaName) ? this.newAreaName : this.mArea);
        return sb.toString();
    }

    public final String c() {
        if (com.bumptech.glide.d.e0(this.mAvgRatingString)) {
            return this.mAvgRatingString;
        }
        return com.bumptech.glide.d.e0(this.mPopularity) ? this.mPopularity : "";
    }

    public final boolean d() {
        RestaurantAvailability restaurantAvailability = this.mAvailability;
        if (restaurantAvailability != null) {
            return restaurantAvailability.isOpen && e();
        }
        return this.mIsOpen && e();
    }

    public final boolean e() {
        RestaurantSla restaurantSla = this.mSla;
        if (restaurantSla != null) {
            return restaurantSla.serviceability.equalsIgnoreCase("SERVICEABLE");
        }
        return (this.mIsTmpClosed || this.isUnserviceable) ? false : true;
    }

    public final String toString() {
        return m.t().c(this);
    }
}
