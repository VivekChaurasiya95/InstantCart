package in.swiggy.android.tejas.commons.feature.dineout.paybill.model.offers;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.GridScrollDotIndicator;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003JY\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020(HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013¨\u0006)"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/offers/RestaurantOffersList;", "", "header", "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "restaurantOfferList", "", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/offers/RestaurantOffer;", "scrollConfig", "Lin/swiggy/android/tejas/commons/home/model/AutoscrollConfig;", "dotScrollBar", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridScrollDotIndicator;", "orientation", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/offers/OrientationType;", "nextBestOffersList", "<init>", "(Lin/swiggy/android/tejas/commons/model/TextInfoV2;Ljava/util/List;Lin/swiggy/android/tejas/commons/home/model/AutoscrollConfig;Lin/swiggy/android/tejas/commons/listing/grid/model/GridScrollDotIndicator;Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/offers/OrientationType;Ljava/util/List;)V", "getHeader", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getRestaurantOfferList", "()Ljava/util/List;", "getScrollConfig", "()Lin/swiggy/android/tejas/commons/home/model/AutoscrollConfig;", "getDotScrollBar", "()Lin/swiggy/android/tejas/commons/listing/grid/model/GridScrollDotIndicator;", "getOrientation", "()Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/offers/OrientationType;", "getNextBestOffersList", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class RestaurantOffersList {
    private final GridScrollDotIndicator dotScrollBar;
    private final TextInfoV2 header;

    @NotNull
    private final List<RestaurantOffer> nextBestOffersList;
    private final OrientationType orientation;

    @NotNull
    private final List<RestaurantOffer> restaurantOfferList;
    private final AutoscrollConfig scrollConfig;

    public RestaurantOffersList(TextInfoV2 textInfoV2, @NotNull List<RestaurantOffer> list, AutoscrollConfig autoscrollConfig, GridScrollDotIndicator gridScrollDotIndicator, OrientationType orientationType, @NotNull List<RestaurantOffer> list2) {
        list.getClass();
        list2.getClass();
        this.header = textInfoV2;
        this.restaurantOfferList = list;
        this.scrollConfig = autoscrollConfig;
        this.dotScrollBar = gridScrollDotIndicator;
        this.orientation = orientationType;
        this.nextBestOffersList = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RestaurantOffersList copy$default(RestaurantOffersList restaurantOffersList, TextInfoV2 textInfoV2, List list, AutoscrollConfig autoscrollConfig, GridScrollDotIndicator gridScrollDotIndicator, OrientationType orientationType, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            textInfoV2 = restaurantOffersList.header;
        }
        if ((i2 & 2) != 0) {
            list = restaurantOffersList.restaurantOfferList;
        }
        if ((i2 & 4) != 0) {
            autoscrollConfig = restaurantOffersList.scrollConfig;
        }
        if ((i2 & 8) != 0) {
            gridScrollDotIndicator = restaurantOffersList.dotScrollBar;
        }
        if ((i2 & 16) != 0) {
            orientationType = restaurantOffersList.orientation;
        }
        if ((i2 & 32) != 0) {
            list2 = restaurantOffersList.nextBestOffersList;
        }
        OrientationType orientationType2 = orientationType;
        List list3 = list2;
        return restaurantOffersList.copy(textInfoV2, list, autoscrollConfig, gridScrollDotIndicator, orientationType2, list3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextInfoV2 getHeader() {
        return this.header;
    }

    @NotNull
    public final List<RestaurantOffer> component2() {
        return this.restaurantOfferList;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AutoscrollConfig getScrollConfig() {
        return this.scrollConfig;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final GridScrollDotIndicator getDotScrollBar() {
        return this.dotScrollBar;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OrientationType getOrientation() {
        return this.orientation;
    }

    @NotNull
    public final List<RestaurantOffer> component6() {
        return this.nextBestOffersList;
    }

    @NotNull
    public final RestaurantOffersList copy(TextInfoV2 header, @NotNull List<RestaurantOffer> restaurantOfferList, AutoscrollConfig scrollConfig, GridScrollDotIndicator dotScrollBar, OrientationType orientation, @NotNull List<RestaurantOffer> nextBestOffersList) {
        restaurantOfferList.getClass();
        nextBestOffersList.getClass();
        return new RestaurantOffersList(header, restaurantOfferList, scrollConfig, dotScrollBar, orientation, nextBestOffersList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RestaurantOffersList)) {
            return false;
        }
        RestaurantOffersList restaurantOffersList = (RestaurantOffersList) other;
        return Intrinsics.e(this.header, restaurantOffersList.header) && Intrinsics.e(this.restaurantOfferList, restaurantOffersList.restaurantOfferList) && Intrinsics.e(this.scrollConfig, restaurantOffersList.scrollConfig) && Intrinsics.e(this.dotScrollBar, restaurantOffersList.dotScrollBar) && this.orientation == restaurantOffersList.orientation && Intrinsics.e(this.nextBestOffersList, restaurantOffersList.nextBestOffersList);
    }

    public final GridScrollDotIndicator getDotScrollBar() {
        return this.dotScrollBar;
    }

    public final TextInfoV2 getHeader() {
        return this.header;
    }

    @NotNull
    public final List<RestaurantOffer> getNextBestOffersList() {
        return this.nextBestOffersList;
    }

    public final OrientationType getOrientation() {
        return this.orientation;
    }

    @NotNull
    public final List<RestaurantOffer> getRestaurantOfferList() {
        return this.restaurantOfferList;
    }

    public final AutoscrollConfig getScrollConfig() {
        return this.scrollConfig;
    }

    public int hashCode() {
        TextInfoV2 textInfoV2 = this.header;
        int iD = l.d((textInfoV2 == null ? 0 : textInfoV2.hashCode()) * 31, 31, this.restaurantOfferList);
        AutoscrollConfig autoscrollConfig = this.scrollConfig;
        int iHashCode = (iD + (autoscrollConfig == null ? 0 : autoscrollConfig.hashCode())) * 31;
        GridScrollDotIndicator gridScrollDotIndicator = this.dotScrollBar;
        int iHashCode2 = (iHashCode + (gridScrollDotIndicator == null ? 0 : gridScrollDotIndicator.hashCode())) * 31;
        OrientationType orientationType = this.orientation;
        return this.nextBestOffersList.hashCode() + ((iHashCode2 + (orientationType != null ? orientationType.hashCode() : 0)) * 31);
    }

    @NotNull
    public String toString() {
        return "RestaurantOffersList(header=" + this.header + ", restaurantOfferList=" + this.restaurantOfferList + ", scrollConfig=" + this.scrollConfig + ", dotScrollBar=" + this.dotScrollBar + ", orientation=" + this.orientation + ", nextBestOffersList=" + this.nextBestOffersList + ")";
    }
}
