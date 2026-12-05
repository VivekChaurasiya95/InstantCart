package in.swiggy.android.tejas.oldapi.network.responses;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.feature.listing.base.CroutonInfo;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class c0 {

    @SerializedName("currentOffset")
    public int currentOffset;

    @SerializedName("banner")
    public d0 mBanner;

    @SerializedName("blackZoneContent")
    public in.swiggy.android.tejas.oldapi.models.listing.a mBlackZoneContent;

    @SerializedName("filters")
    public List<in.swiggy.android.tejas.oldapi.models.listing.b> mFilterList;

    @SerializedName("globalCroutonInfo")
    private CroutonInfo mGlobalCroutonInfo;

    @SerializedName("slotInvalid")
    public boolean mIsSlotInValid;

    @SerializedName("popup")
    public in.swiggy.android.tejas.oldapi.models.popup.a mPopUp;

    @SerializedName("configs")
    public in.swiggy.android.tejas.commons.oldapi.models.restaurant.l mRestauranListingConfiguration;

    @SerializedName("scrubber")
    public int mScrubberVisibility;

    @SerializedName("sorts")
    public List<in.swiggy.android.tejas.oldapi.models.listing.e> mSortList;

    @SerializedName("cards")
    public List<in.swiggy.android.tejas.commons.oldapi.models.listing.cards.a> mWidgetList;

    @SerializedName("meta")
    public in.swiggy.android.tejas.oldapi.models.listing.d metaInfo;

    @SerializedName("totalSize")
    public int totalSize;

    @SerializedName("cacheExpiryTime")
    public int mCacheExpiryTimeInSecs = 0;

    @SerializedName("popType")
    private String popType = "NORMAL";

    public String toString() {
        return kotlin.jvm.internal.m.t().c(this);
    }
}
