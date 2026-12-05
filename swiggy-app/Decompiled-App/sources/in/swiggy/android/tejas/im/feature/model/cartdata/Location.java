package in.swiggy.android.tejas.im.feature.model.cartdata;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/Location;", "", b.LONGITUDE, "", b.LATITUDE, "<init>", "(Ljava/lang/Double;Ljava/lang/Double;)V", "getLongitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLatitude", "component1", "component2", "copy", "(Ljava/lang/Double;Ljava/lang/Double;)Lin/swiggy/android/tejas/im/feature/model/cartdata/Location;", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class Location {

    @SerializedName(b.LATITUDE)
    private final Double latitude;

    @SerializedName(b.LONGITUDE)
    private final Double longitude;

    public /* synthetic */ Location(Double d2, Double d3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : d2, (i2 & 2) != 0 ? null : d3);
    }

    public static /* synthetic */ Location copy$default(Location location, Double d2, Double d3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d2 = location.longitude;
        }
        if ((i2 & 2) != 0) {
            d3 = location.latitude;
        }
        return location.copy(d2, d3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getLongitude() {
        return this.longitude;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getLatitude() {
        return this.latitude;
    }

    @NotNull
    public final Location copy(Double longitude, Double latitude) {
        return new Location(longitude, latitude);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Location)) {
            return false;
        }
        Location location = (Location) other;
        return Intrinsics.e(this.longitude, location.longitude) && Intrinsics.e(this.latitude, location.latitude);
    }

    public final Double getLatitude() {
        return this.latitude;
    }

    public final Double getLongitude() {
        return this.longitude;
    }

    public int hashCode() {
        Double d2 = this.longitude;
        int iHashCode = (d2 == null ? 0 : d2.hashCode()) * 31;
        Double d3 = this.latitude;
        return iHashCode + (d3 != null ? d3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Location(longitude=" + this.longitude + ", latitude=" + this.latitude + ")";
    }

    public Location(Double d2, Double d3) {
        this.longitude = d2;
        this.latitude = d3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Location() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
