package in.swiggy.android.tejas.feature.address.model;

import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/feature/address/model/j;", "", "", "lat", "D", "getLat", "()D", "setLat", "(D)V", "lng", "getLng", "setLng", "", "cart_id", "Ljava/lang/String;", "getCart_id", "()Ljava/lang/String;", "setCart_id", "(Ljava/lang/String;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class j {

    @SerializedName("cart_id")
    private String cart_id;

    @SerializedName("lat")
    private double lat;

    @SerializedName("lng")
    private double lng;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Double.compare(this.lat, jVar.lat) == 0 && Double.compare(this.lng, jVar.lng) == 0 && Intrinsics.e(this.cart_id, jVar.cart_id);
    }

    public final int hashCode() {
        int iB = a1.b(this.lng, Double.hashCode(this.lat) * 31, 31);
        String str = this.cart_id;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        double d2 = this.lat;
        double d3 = this.lng;
        String str = this.cart_id;
        StringBuilder sbP = a1.p("PostableCheckServiceability(lat=", ", lng=", d2);
        sbP.append(d3);
        sbP.append(", cart_id=");
        sbP.append(str);
        sbP.append(")");
        return sbP.toString();
    }
}
