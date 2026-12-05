package in.swiggy.android.tejas.feature.order.model.network;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.util.Constants;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u001f\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\bR$\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010 \u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001fR$\u0010#\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0004\u001a\u0004\b$\u0010\u0006\"\u0004\b%\u0010\bR$\u0010&\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0004\u001a\u0004\b'\u0010\u0006\"\u0004\b(\u0010\bR$\u0010)\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010\u0004\u001a\u0004\b*\u0010\u0006\"\u0004\b+\u0010\bR$\u0010,\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010\u0004\u001a\u0004\b-\u0010\u0006\"\u0004\b.\u0010\bR$\u0010/\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b/\u0010\u0004\u001a\u0004\b0\u0010\u0006\"\u0004\b1\u0010\bR$\u00102\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b2\u0010\u0004\u001a\u0004\b3\u0010\u0006\"\u0004\b4\u0010\bR$\u00105\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b5\u0010\u0004\u001a\u0004\b6\u0010\u0006\"\u0004\b7\u0010\b¨\u00068"}, d2 = {"Lin/swiggy/android/tejas/feature/order/model/network/c;", "", "", "addressId", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "setAddressId", "(Ljava/lang/String;)V", "", AnalyticsAttribute.USER_ID_ATTRIBUTE, "Ljava/lang/Long;", "getUserId", "()Ljava/lang/Long;", "setUserId", "(Ljava/lang/Long;)V", "", "isDefaultAddress", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setDefaultAddress", "(Ljava/lang/Boolean;)V", "addressLine", "b", "setAddressLine", "", in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LATITUDE, "Ljava/lang/Double;", "h", "()Ljava/lang/Double;", "setLatitude", "(Ljava/lang/Double;)V", in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LONGITUDE, "i", "setLongitude", "flatNo", "f", "setFlatNo", in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY, "e", "setCity", "landmark", "g", "setLandmark", "annotation", "c", "setAnnotation", EntityTileTextContainer.AREA, PayUAnalyticsConstant.PA_CT_DATA_PARAM, "setArea", "name", "k", "setName", Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE, "j", "setMobile", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    @SerializedName("id")
    private String addressId = null;

    @SerializedName(AnalyticsAttribute.USER_ID_ATTRIBUTE)
    private Long userId = null;

    @SerializedName("defaultAddress")
    private Boolean isDefaultAddress = null;

    @SerializedName("address")
    private String addressLine = null;

    @SerializedName("lat")
    private Double latitude = null;

    @SerializedName("lng")
    private Double longitude = null;

    @SerializedName("flatNo")
    private String flatNo = null;

    @SerializedName(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY)
    private String city = null;

    @SerializedName("landmark")
    private String landmark = null;

    @SerializedName("annotation")
    private String annotation = null;

    @SerializedName(EntityTileTextContainer.AREA)
    private String area = null;

    @SerializedName("name")
    private String name = null;

    @SerializedName(Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE)
    private String mobile = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getAddressLine() {
        return this.addressLine;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getAnnotation() {
        return this.annotation;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getArea() {
        return this.area;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getCity() {
        return this.city;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.addressId, cVar.addressId) && Intrinsics.e(this.userId, cVar.userId) && Intrinsics.e(this.isDefaultAddress, cVar.isDefaultAddress) && Intrinsics.e(this.addressLine, cVar.addressLine) && Intrinsics.e(this.latitude, cVar.latitude) && Intrinsics.e(this.longitude, cVar.longitude) && Intrinsics.e(this.flatNo, cVar.flatNo) && Intrinsics.e(this.city, cVar.city) && Intrinsics.e(this.landmark, cVar.landmark) && Intrinsics.e(this.annotation, cVar.annotation) && Intrinsics.e(this.area, cVar.area) && Intrinsics.e(this.name, cVar.name) && Intrinsics.e(this.mobile, cVar.mobile);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getFlatNo() {
        return this.flatNo;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getLandmark() {
        return this.landmark;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Double getLatitude() {
        return this.latitude;
    }

    public final int hashCode() {
        String str = this.addressId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l2 = this.userId;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Boolean bool = this.isDefaultAddress;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.addressLine;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d2 = this.latitude;
        int iHashCode5 = (iHashCode4 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.longitude;
        int iHashCode6 = (iHashCode5 + (d3 == null ? 0 : d3.hashCode())) * 31;
        String str3 = this.flatNo;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.city;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.landmark;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.annotation;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.area;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.name;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.mobile;
        return iHashCode12 + (str9 != null ? str9.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Double getLongitude() {
        return this.longitude;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getMobile() {
        return this.mobile;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final String toString() {
        String str = this.addressId;
        Long l2 = this.userId;
        Boolean bool = this.isDefaultAddress;
        String str2 = this.addressLine;
        Double d2 = this.latitude;
        Double d3 = this.longitude;
        String str3 = this.flatNo;
        String str4 = this.city;
        String str5 = this.landmark;
        String str6 = this.annotation;
        String str7 = this.area;
        String str8 = this.name;
        String str9 = this.mobile;
        StringBuilder sb = new StringBuilder("DashAddress(addressId=");
        sb.append(str);
        sb.append(", userId=");
        sb.append(l2);
        sb.append(", isDefaultAddress=");
        com.appsflyer.internal.k.A(sb, bool, ", addressLine=", str2, ", latitude=");
        sb.append(d2);
        sb.append(", longitude=");
        sb.append(d3);
        sb.append(", flatNo=");
        androidx.compose.ui.unit.a.z(sb, str3, ", city=", str4, ", landmark=");
        androidx.compose.ui.unit.a.z(sb, str5, ", annotation=", str6, ", area=");
        androidx.compose.ui.unit.a.z(sb, str7, ", name=", str8, ", mobile=");
        return androidx.camera.camera2.internal.l.v(sb, str9, ")");
    }
}
