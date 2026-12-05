package in.swiggy.android.tejas.feature.recommends;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001R*\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0018\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\f\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u0010¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/tejas/feature/recommends/c;", "", "", "Lin/swiggy/android/tejas/feature/recommends/a;", "addressComponents", "Ljava/util/List;", "b", "()Ljava/util/List;", "setAddressComponents", "(Ljava/util/List;)V", "", "address", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "setAddress", "(Ljava/lang/String;)V", "Lin/swiggy/android/tejas/feature/recommends/d;", "geometry", "Lin/swiggy/android/tejas/feature/recommends/d;", "c", "()Lin/swiggy/android/tejas/feature/recommends/d;", "setGeometry", "(Lin/swiggy/android/tejas/feature/recommends/d;)V", "placeId", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "setPlaceId", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    @SerializedName("formatted_address")
    private String address;

    @SerializedName("address_components")
    private List<a> addressComponents;

    @SerializedName("geometry")
    private d geometry;

    @SerializedName("place_id")
    private String placeId;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getAddressComponents() {
        return this.addressComponents;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final d getGeometry() {
        return this.geometry;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getPlaceId() {
        return this.placeId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.addressComponents, cVar.addressComponents) && Intrinsics.e(this.address, cVar.address) && Intrinsics.e(this.geometry, cVar.geometry) && Intrinsics.e(this.placeId, cVar.placeId);
    }

    public final int hashCode() {
        List<a> list = this.addressComponents;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.address;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        d dVar = this.geometry;
        int iHashCode3 = (iHashCode2 + (dVar == null ? 0 : dVar.hashCode())) * 31;
        String str2 = this.placeId;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        List<a> list = this.addressComponents;
        String str = this.address;
        d dVar = this.geometry;
        String str2 = this.placeId;
        StringBuilder sbK = com.google.android.gms.internal.ads.a.k("RecommendsData(addressComponents=", ", address=", str, list, ", geometry=");
        sbK.append(dVar);
        sbK.append(", placeId=");
        sbK.append(str2);
        sbK.append(")");
        return sbK.toString();
    }
}
