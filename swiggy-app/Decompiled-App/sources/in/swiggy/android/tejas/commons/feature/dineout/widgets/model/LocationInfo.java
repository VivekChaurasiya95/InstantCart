package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import androidx.appcompat.widget.a1;
import com.airbnb.lottie.compose.a;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LocationInfo;", "", "lat", "", "long", "<init>", "(DD)V", "getLat", "()D", "getLong", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class LocationInfo {
    private final double lat;
    private final double long;

    public LocationInfo(double d2, double d3) {
        this.lat = d2;
        this.long = d3;
    }

    public static /* synthetic */ LocationInfo copy$default(LocationInfo locationInfo, double d2, double d3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d2 = locationInfo.lat;
        }
        if ((i2 & 2) != 0) {
            d3 = locationInfo.long;
        }
        return locationInfo.copy(d2, d3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getLat() {
        return this.lat;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getLong() {
        return this.long;
    }

    @NotNull
    public final LocationInfo copy(double lat, double d2) {
        return new LocationInfo(lat, d2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocationInfo)) {
            return false;
        }
        LocationInfo locationInfo = (LocationInfo) other;
        return Double.compare(this.lat, locationInfo.lat) == 0 && Double.compare(this.long, locationInfo.long) == 0;
    }

    public final double getLat() {
        return this.lat;
    }

    public final double getLong() {
        return this.long;
    }

    public int hashCode() {
        return Double.hashCode(this.long) + (Double.hashCode(this.lat) * 31);
    }

    @NotNull
    public String toString() {
        double d2 = this.lat;
        return a.p(a1.p("LocationInfo(lat=", ", long=", d2), this.long, ")");
    }
}
