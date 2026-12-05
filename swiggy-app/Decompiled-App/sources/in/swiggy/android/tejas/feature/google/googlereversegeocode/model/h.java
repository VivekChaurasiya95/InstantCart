package in.swiggy.android.tejas.feature.google.googlereversegeocode.model;

import androidx.camera.camera2.internal.l;
import com.google.android.gms.maps.model.LatLng;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bR\u001a\u0010\u000e\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/feature/google/googlereversegeocode/model/h;", "", "Lcom/google/android/gms/maps/model/LatLng;", "coordinates", "Lcom/google/android/gms/maps/model/LatLng;", "getCoordinates", "()Lcom/google/android/gms/maps/model/LatLng;", "", "displayableAddress", "Ljava/lang/String;", "getDisplayableAddress", "()Ljava/lang/String;", b.CITY, "getCity", EntityTileTextContainer.AREA, "getArea", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class h {

    @SerializedName(EntityTileTextContainer.AREA)
    @NotNull
    private final String area;

    @SerializedName(b.CITY)
    @NotNull
    private final String city;

    @SerializedName("coordinates")
    @NotNull
    private final LatLng coordinates;

    @SerializedName("displayableAddress")
    @NotNull
    private final String displayableAddress;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.coordinates, hVar.coordinates) && Intrinsics.e(this.displayableAddress, hVar.displayableAddress) && Intrinsics.e(this.city, hVar.city) && Intrinsics.e(this.area, hVar.area);
    }

    public final int hashCode() {
        return this.area.hashCode() + w.b(w.b(this.coordinates.hashCode() * 31, 31, this.displayableAddress), 31, this.city);
    }

    public final String toString() {
        LatLng latLng = this.coordinates;
        String str = this.displayableAddress;
        String str2 = this.city;
        String str3 = this.area;
        StringBuilder sb = new StringBuilder("GoogleReverseGeocodeAddress(coordinates=");
        sb.append(latLng);
        sb.append(", displayableAddress=");
        sb.append(str);
        sb.append(", city=");
        return l.w(sb, str2, ", area=", str3, ")");
    }
}
