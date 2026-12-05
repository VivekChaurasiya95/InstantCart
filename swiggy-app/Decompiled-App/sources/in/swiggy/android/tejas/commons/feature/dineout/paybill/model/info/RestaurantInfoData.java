package in.swiggy.android.tejas.commons.feature.dineout.paybill.model.info;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.LocationInfo;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.oldapi.models.FeeDetail;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003JA\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/info/RestaurantInfoData;", "", "name", "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", FirebaseAnalytics.Param.LOCATION, "locationInfo", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/LocationInfo;", AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME, "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/info/RestaurantInfoBackground;", FeeDetail.FEE_TYPE_LONG_DISTANCE, "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/info/RestaurantInfoDistance;", "<init>", "(Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/LocationInfo;Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/info/RestaurantInfoBackground;Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/info/RestaurantInfoDistance;)V", "getName", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getLocation", "getLocationInfo", "()Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/LocationInfo;", "getBackground", "()Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/info/RestaurantInfoBackground;", "getDistance", "()Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/info/RestaurantInfoDistance;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class RestaurantInfoData {

    @NotNull
    private final RestaurantInfoBackground background;
    private final RestaurantInfoDistance distance;
    private final TextInfoV2 location;
    private final LocationInfo locationInfo;

    @NotNull
    private final TextInfoV2 name;

    public RestaurantInfoData(@NotNull TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, LocationInfo locationInfo, @NotNull RestaurantInfoBackground restaurantInfoBackground, RestaurantInfoDistance restaurantInfoDistance) {
        textInfoV2.getClass();
        restaurantInfoBackground.getClass();
        this.name = textInfoV2;
        this.location = textInfoV3;
        this.locationInfo = locationInfo;
        this.background = restaurantInfoBackground;
        this.distance = restaurantInfoDistance;
    }

    public static /* synthetic */ RestaurantInfoData copy$default(RestaurantInfoData restaurantInfoData, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, LocationInfo locationInfo, RestaurantInfoBackground restaurantInfoBackground, RestaurantInfoDistance restaurantInfoDistance, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            textInfoV2 = restaurantInfoData.name;
        }
        if ((i2 & 2) != 0) {
            textInfoV3 = restaurantInfoData.location;
        }
        if ((i2 & 4) != 0) {
            locationInfo = restaurantInfoData.locationInfo;
        }
        if ((i2 & 8) != 0) {
            restaurantInfoBackground = restaurantInfoData.background;
        }
        if ((i2 & 16) != 0) {
            restaurantInfoDistance = restaurantInfoData.distance;
        }
        RestaurantInfoDistance restaurantInfoDistance2 = restaurantInfoDistance;
        LocationInfo locationInfo2 = locationInfo;
        return restaurantInfoData.copy(textInfoV2, textInfoV3, locationInfo2, restaurantInfoBackground, restaurantInfoDistance2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextInfoV2 getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextInfoV2 getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocationInfo getLocationInfo() {
        return this.locationInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final RestaurantInfoBackground getBackground() {
        return this.background;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final RestaurantInfoDistance getDistance() {
        return this.distance;
    }

    @NotNull
    public final RestaurantInfoData copy(@NotNull TextInfoV2 name, TextInfoV2 location, LocationInfo locationInfo, @NotNull RestaurantInfoBackground background, RestaurantInfoDistance distance) {
        name.getClass();
        background.getClass();
        return new RestaurantInfoData(name, location, locationInfo, background, distance);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RestaurantInfoData)) {
            return false;
        }
        RestaurantInfoData restaurantInfoData = (RestaurantInfoData) other;
        return Intrinsics.e(this.name, restaurantInfoData.name) && Intrinsics.e(this.location, restaurantInfoData.location) && Intrinsics.e(this.locationInfo, restaurantInfoData.locationInfo) && Intrinsics.e(this.background, restaurantInfoData.background) && Intrinsics.e(this.distance, restaurantInfoData.distance);
    }

    @NotNull
    public final RestaurantInfoBackground getBackground() {
        return this.background;
    }

    public final RestaurantInfoDistance getDistance() {
        return this.distance;
    }

    public final TextInfoV2 getLocation() {
        return this.location;
    }

    public final LocationInfo getLocationInfo() {
        return this.locationInfo;
    }

    @NotNull
    public final TextInfoV2 getName() {
        return this.name;
    }

    public int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        TextInfoV2 textInfoV2 = this.location;
        int iHashCode2 = (iHashCode + (textInfoV2 == null ? 0 : textInfoV2.hashCode())) * 31;
        LocationInfo locationInfo = this.locationInfo;
        int iHashCode3 = (this.background.hashCode() + ((iHashCode2 + (locationInfo == null ? 0 : locationInfo.hashCode())) * 31)) * 31;
        RestaurantInfoDistance restaurantInfoDistance = this.distance;
        return iHashCode3 + (restaurantInfoDistance != null ? restaurantInfoDistance.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RestaurantInfoData(name=" + this.name + ", location=" + this.location + ", locationInfo=" + this.locationInfo + ", background=" + this.background + ", distance=" + this.distance + ")";
    }
}
