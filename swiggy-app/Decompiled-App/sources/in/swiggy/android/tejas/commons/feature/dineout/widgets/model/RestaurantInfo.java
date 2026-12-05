package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J?\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/RestaurantInfo;", "", EntityTileTextContainer.RX_NAME, "", b.LOCALITY, b.CITY, "locationInfo", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LocationInfo;", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LocationInfo;Ljava/lang/String;)V", "getRestaurantName", "()Ljava/lang/String;", "getLocality", "getCity", "getLocationInfo", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LocationInfo;", "getRestaurantId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class RestaurantInfo {
    private final String city;

    @NotNull
    private final String locality;

    @NotNull
    private final LocationInfo locationInfo;
    private final String restaurantId;

    @NotNull
    private final String restaurantName;

    public RestaurantInfo(@NotNull String str, @NotNull String str2, String str3, @NotNull LocationInfo locationInfo, String str4) {
        str.getClass();
        str2.getClass();
        locationInfo.getClass();
        this.restaurantName = str;
        this.locality = str2;
        this.city = str3;
        this.locationInfo = locationInfo;
        this.restaurantId = str4;
    }

    public static /* synthetic */ RestaurantInfo copy$default(RestaurantInfo restaurantInfo, String str, String str2, String str3, LocationInfo locationInfo, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = restaurantInfo.restaurantName;
        }
        if ((i2 & 2) != 0) {
            str2 = restaurantInfo.locality;
        }
        if ((i2 & 4) != 0) {
            str3 = restaurantInfo.city;
        }
        if ((i2 & 8) != 0) {
            locationInfo = restaurantInfo.locationInfo;
        }
        if ((i2 & 16) != 0) {
            str4 = restaurantInfo.restaurantId;
        }
        String str5 = str4;
        String str6 = str3;
        return restaurantInfo.copy(str, str2, str6, locationInfo, str5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRestaurantName() {
        return this.restaurantName;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLocality() {
        return this.locality;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCity() {
        return this.city;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocationInfo getLocationInfo() {
        return this.locationInfo;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRestaurantId() {
        return this.restaurantId;
    }

    @NotNull
    public final RestaurantInfo copy(@NotNull String restaurantName, @NotNull String locality, String city, @NotNull LocationInfo locationInfo, String restaurantId) {
        restaurantName.getClass();
        locality.getClass();
        locationInfo.getClass();
        return new RestaurantInfo(restaurantName, locality, city, locationInfo, restaurantId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RestaurantInfo)) {
            return false;
        }
        RestaurantInfo restaurantInfo = (RestaurantInfo) other;
        return Intrinsics.e(this.restaurantName, restaurantInfo.restaurantName) && Intrinsics.e(this.locality, restaurantInfo.locality) && Intrinsics.e(this.city, restaurantInfo.city) && Intrinsics.e(this.locationInfo, restaurantInfo.locationInfo) && Intrinsics.e(this.restaurantId, restaurantInfo.restaurantId);
    }

    public final String getCity() {
        return this.city;
    }

    @NotNull
    public final String getLocality() {
        return this.locality;
    }

    @NotNull
    public final LocationInfo getLocationInfo() {
        return this.locationInfo;
    }

    public final String getRestaurantId() {
        return this.restaurantId;
    }

    @NotNull
    public final String getRestaurantName() {
        return this.restaurantName;
    }

    public int hashCode() {
        int iB = w.b(this.restaurantName.hashCode() * 31, 31, this.locality);
        String str = this.city;
        int iHashCode = (this.locationInfo.hashCode() + ((iB + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        String str2 = this.restaurantId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.restaurantName;
        String str2 = this.locality;
        String str3 = this.city;
        LocationInfo locationInfo = this.locationInfo;
        String str4 = this.restaurantId;
        StringBuilder sbW = w.w("RestaurantInfo(restaurantName=", str, ", locality=", str2, ", city=");
        sbW.append(str3);
        sbW.append(", locationInfo=");
        sbW.append(locationInfo);
        sbW.append(", restaurantId=");
        return l.v(sbW, str4, ")");
    }
}
