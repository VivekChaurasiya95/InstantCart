package in.swiggy.android.tejas.feature.order.gifting;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.util.Constants;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import com.payu.threeDS2.constants.LoggingConstants;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0015\u0010\u0006R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0004\u001a\u0004\b\u0019\u0010\u0006R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0004\u001a\u0004\b\u001b\u0010\u0006R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0004\u001a\u0004\b\u001d\u0010\u0006R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0004\u001a\u0004\b\u001f\u0010\u0006R\u001c\u0010 \u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u0004\u001a\u0004\b!\u0010\u0006R\u001c\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\u0004\u001a\u0004\b#\u0010\u0006R\u001c\u0010$\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010\u0004\u001a\u0004\b%\u0010\u0006R\u001c\u0010&\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010\u0004\u001a\u0004\b'\u0010\u0006R\u001c\u0010(\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010\u0004\u001a\u0004\b)\u0010\u0006R\u001c\u0010*\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010\u0004\u001a\u0004\b+\u0010\u0006R\u001a\u0010-\u001a\u00020,8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/R\u001a\u00100\u001a\u00020,8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b0\u0010.\u001a\u0004\b1\u0010/¨\u00062"}, d2 = {"Lin/swiggy/android/tejas/feature/order/gifting/c;", "", "", "id", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "", LoggingConstants.VERSION_KEY, "I", "getVersion", "()I", "name", "k", "addressLine1", "getAddressLine1", "addressLine2", "getAddressLine2", "address", "a", "landmark", "g", EntityTileTextContainer.AREA, "c", Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE, "j", "alternateMobile", "getAlternateMobile", "annotation", "b", "instructions", "getInstructions", "voiceDirectionsS3Uri", "getVoiceDirectionsS3Uri", "email", "getEmail", "flatNo", "e", in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY, PayUAnalyticsConstant.PA_CT_DATA_PARAM, "lat", "h", "lng", "i", "", "isVerified", "Z", "()Z", "reverseGeoCodeFailed", "getReverseGeoCodeFailed", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    @SerializedName("id")
    private final String id = null;

    @SerializedName(LoggingConstants.VERSION_KEY)
    private final int version = 0;

    @SerializedName("name")
    private final String name = null;

    @SerializedName("address_line1")
    private final String addressLine1 = null;

    @SerializedName("address_line2")
    private final String addressLine2 = null;

    @SerializedName("address")
    private final String address = null;

    @SerializedName("landmark")
    private final String landmark = null;

    @SerializedName(EntityTileTextContainer.AREA)
    private final String area = null;

    @SerializedName(Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE)
    private final String mobile = null;

    @SerializedName("alternate_mobile")
    private final String alternateMobile = null;

    @SerializedName("annotation")
    private final String annotation = null;

    @SerializedName("instructions")
    private final String instructions = null;

    @SerializedName("voice_directions_s3_uri")
    private final String voiceDirectionsS3Uri = null;

    @SerializedName("email")
    private final String email = null;

    @SerializedName("flat_no")
    private final String flatNo = null;

    @SerializedName(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY)
    private final String city = null;

    @SerializedName("lat")
    private final String lat = null;

    @SerializedName("lng")
    private final String lng = null;

    @SerializedName("is_verified")
    private final boolean isVerified = false;

    @SerializedName("reverse_geo_code_failed")
    private final boolean reverseGeoCodeFailed = false;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getAnnotation() {
        return this.annotation;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getArea() {
        return this.area;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getCity() {
        return this.city;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getFlatNo() {
        return this.flatNo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.id, cVar.id) && this.version == cVar.version && Intrinsics.e(this.name, cVar.name) && Intrinsics.e(this.addressLine1, cVar.addressLine1) && Intrinsics.e(this.addressLine2, cVar.addressLine2) && Intrinsics.e(this.address, cVar.address) && Intrinsics.e(this.landmark, cVar.landmark) && Intrinsics.e(this.area, cVar.area) && Intrinsics.e(this.mobile, cVar.mobile) && Intrinsics.e(this.alternateMobile, cVar.alternateMobile) && Intrinsics.e(this.annotation, cVar.annotation) && Intrinsics.e(this.instructions, cVar.instructions) && Intrinsics.e(this.voiceDirectionsS3Uri, cVar.voiceDirectionsS3Uri) && Intrinsics.e(this.email, cVar.email) && Intrinsics.e(this.flatNo, cVar.flatNo) && Intrinsics.e(this.city, cVar.city) && Intrinsics.e(this.lat, cVar.lat) && Intrinsics.e(this.lng, cVar.lng) && this.isVerified == cVar.isVerified && this.reverseGeoCodeFailed == cVar.reverseGeoCodeFailed;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getLandmark() {
        return this.landmark;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getLat() {
        return this.lat;
    }

    public final int hashCode() {
        String str = this.id;
        int iB = androidx.camera.camera2.internal.l.b(this.version, (str == null ? 0 : str.hashCode()) * 31, 31);
        String str2 = this.name;
        int iHashCode = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.addressLine1;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.addressLine2;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.address;
        int iHashCode4 = (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.landmark;
        int iHashCode5 = (iHashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.area;
        int iHashCode6 = (iHashCode5 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.mobile;
        int iHashCode7 = (iHashCode6 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.alternateMobile;
        int iHashCode8 = (iHashCode7 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.annotation;
        int iHashCode9 = (iHashCode8 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.instructions;
        int iHashCode10 = (iHashCode9 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.voiceDirectionsS3Uri;
        int iHashCode11 = (iHashCode10 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.email;
        int iHashCode12 = (iHashCode11 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.flatNo;
        int iHashCode13 = (iHashCode12 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.city;
        int iHashCode14 = (iHashCode13 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.lat;
        int iHashCode15 = (iHashCode14 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.lng;
        return Boolean.hashCode(this.reverseGeoCodeFailed) + w.c((iHashCode15 + (str17 != null ? str17.hashCode() : 0)) * 31, 31, this.isVerified);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getLng() {
        return this.lng;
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
        String str = this.id;
        int i2 = this.version;
        String str2 = this.name;
        String str3 = this.addressLine1;
        String str4 = this.addressLine2;
        String str5 = this.address;
        String str6 = this.landmark;
        String str7 = this.area;
        String str8 = this.mobile;
        String str9 = this.alternateMobile;
        String str10 = this.annotation;
        String str11 = this.instructions;
        String str12 = this.voiceDirectionsS3Uri;
        String str13 = this.email;
        String str14 = this.flatNo;
        String str15 = this.city;
        String str16 = this.lat;
        String str17 = this.lng;
        boolean z = this.isVerified;
        boolean z2 = this.reverseGeoCodeFailed;
        StringBuilder sbR = androidx.activity.a.r(i2, "DeliveryAddress(id=", str, ", version=", ", name=");
        androidx.compose.ui.unit.a.z(sbR, str2, ", addressLine1=", str3, ", addressLine2=");
        androidx.compose.ui.unit.a.z(sbR, str4, ", address=", str5, ", landmark=");
        androidx.compose.ui.unit.a.z(sbR, str6, ", area=", str7, ", mobile=");
        androidx.compose.ui.unit.a.z(sbR, str8, ", alternateMobile=", str9, ", annotation=");
        androidx.compose.ui.unit.a.z(sbR, str10, ", instructions=", str11, ", voiceDirectionsS3Uri=");
        androidx.compose.ui.unit.a.z(sbR, str12, ", email=", str13, ", flatNo=");
        androidx.compose.ui.unit.a.z(sbR, str14, ", city=", str15, ", lat=");
        androidx.compose.ui.unit.a.z(sbR, str16, ", lng=", str17, ", isVerified=");
        return com.appsflyer.internal.k.k(sbR, z, ", reverseGeoCodeFailed=", z2, ")");
    }
}
