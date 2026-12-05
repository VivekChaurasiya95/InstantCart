package in.swiggy.android.swiggylocation.location;

import androidx.appcompat.widget.a1;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.tejas.feature.address.v2.LocationGps;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b \b\u0086\b\u0018\u00002\u00020\u0001R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\u0003\u0010\bR$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006\"\u0004\b\u000f\u0010\bR\"\u0010\u0014\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006\"\u0004\b\u0013\u0010\bR\u001a\u0010\u001a\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\"\u0010\u001e\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0004\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR$\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0004\u001a\u0004\b \u0010\u0006\"\u0004\b!\u0010\bR$\u0010&\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0004\u001a\u0004\b$\u0010\u0006\"\u0004\b%\u0010\bR$\u0010.\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u00102\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b/\u0010)\u001a\u0004\b0\u0010+\"\u0004\b1\u0010-R$\u00106\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b3\u0010)\u001a\u0004\b4\u0010+\"\u0004\b5\u0010-R$\u0010:\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b7\u0010)\u001a\u0004\b8\u0010+\"\u0004\b9\u0010-R$\u0010>\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b;\u0010)\u001a\u0004\b<\u0010+\"\u0004\b=\u0010-R$\u0010B\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b?\u0010\u0004\u001a\u0004\b@\u0010\u0006\"\u0004\bA\u0010\bR$\u0010F\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bC\u0010)\u001a\u0004\bD\u0010+\"\u0004\bE\u0010-¨\u0006G"}, d2 = {"Lin/swiggy/android/swiggylocation/location/f;", "", "", "a", "Ljava/lang/String;", "getAddressLatLng", "()Ljava/lang/String;", "setAddressLatLng", "(Ljava/lang/String;)V", "addressLatLng", "b", "getFinalGpsInaccuracy", "finalGpsInaccuracy", "c", "getStaleness", "setStaleness", "staleness", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "getGps", "setGps", "gps", "Lin/swiggy/android/tejas/feature/address/v2/LocationGps;", "e", "Lin/swiggy/android/tejas/feature/address/v2/LocationGps;", "getXpFlag", "()Lin/swiggy/android/tejas/feature/address/v2/LocationGps;", "xpFlag", "f", "getOriginalPing", "setOriginalPing", "originalPing", "g", "getAddressId", "setAddressId", "addressId", "h", "getAddressUid", "setAddressUid", "addressUid", "", "i", "Ljava/lang/Integer;", "getPinMovementCount", "()Ljava/lang/Integer;", "setPinMovementCount", "(Ljava/lang/Integer;)V", "pinMovementCount", "j", "getRecenterClickCount", "setRecenterClickCount", "recenterClickCount", "k", "getZoomInCount", "setZoomInCount", "zoomInCount", "l", "getZoomOutCount", "setZoomOutCount", "zoomOutCount", "m", "getNearbyPolygonCountTouched", "setNearbyPolygonCountTouched", "nearbyPolygonCountTouched", "n", "getMapsRecenterIconRevamp", "setMapsRecenterIconRevamp", "mapsRecenterIconRevamp", "o", "getAddressAccuracy", "setAddressAccuracy", "addressAccuracy", FirebaseAnalytics.Param.LOCATION}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("address-lat-long")
    @NotNull
    private String addressLatLng;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("final-gps-inaccuracy")
    @NotNull
    private String finalGpsInaccuracy;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("staleness")
    private String staleness;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("gps")
    @NotNull
    private String gps;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("xp-flag")
    @NotNull
    private final LocationGps xpFlag;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @SerializedName("original-ping")
    @NotNull
    private String originalPing;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @SerializedName("address-id")
    private String addressId;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @SerializedName("address-uid")
    private String addressUid;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @SerializedName("pin-movement-count")
    private Integer pinMovementCount;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @SerializedName("recenter-click-count")
    private Integer recenterClickCount;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @SerializedName("zoom-in-count")
    private Integer zoomInCount;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @SerializedName("zoom-out-count")
    private Integer zoomOutCount;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @SerializedName("nearby-polygon-count-touched")
    private Integer nearbyPolygonCountTouched;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @SerializedName("maps_recenter_icon_revamp")
    private String mapsRecenterIconRevamp;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @SerializedName("address_accuracy")
    private Integer addressAccuracy;

    public f(String str, String str2, String str3, LocationGps locationGps, String str4, int i2) {
        str = (i2 & 1) != 0 ? "0.0,0.0" : str;
        str2 = (i2 & 4) != 0 ? null : str2;
        str3 = (i2 & 8) != 0 ? "on" : str3;
        locationGps = (i2 & 16) != 0 ? new LocationGps(null, null, null, 7, null) : locationGps;
        str4 = (i2 & 32) != 0 ? "no" : str4;
        this.addressLatLng = str;
        this.finalGpsInaccuracy = "0";
        this.staleness = str2;
        this.gps = str3;
        this.xpFlag = locationGps;
        this.originalPing = str4;
        this.addressId = null;
        this.addressUid = null;
        this.pinMovementCount = 0;
        this.recenterClickCount = 0;
        this.zoomInCount = 0;
        this.zoomOutCount = 0;
        this.nearbyPolygonCountTouched = 0;
        this.mapsRecenterIconRevamp = null;
        this.addressAccuracy = null;
    }

    public final void a(String str) {
        str.getClass();
        this.finalGpsInaccuracy = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.addressLatLng, fVar.addressLatLng) && Intrinsics.e(this.finalGpsInaccuracy, fVar.finalGpsInaccuracy) && Intrinsics.e(this.staleness, fVar.staleness) && Intrinsics.e(this.gps, fVar.gps) && Intrinsics.e(this.xpFlag, fVar.xpFlag) && Intrinsics.e(this.originalPing, fVar.originalPing) && Intrinsics.e(this.addressId, fVar.addressId) && Intrinsics.e(this.addressUid, fVar.addressUid) && Intrinsics.e(this.pinMovementCount, fVar.pinMovementCount) && Intrinsics.e(this.recenterClickCount, fVar.recenterClickCount) && Intrinsics.e(this.zoomInCount, fVar.zoomInCount) && Intrinsics.e(this.zoomOutCount, fVar.zoomOutCount) && Intrinsics.e(this.nearbyPolygonCountTouched, fVar.nearbyPolygonCountTouched) && Intrinsics.e(this.mapsRecenterIconRevamp, fVar.mapsRecenterIconRevamp) && Intrinsics.e(this.addressAccuracy, fVar.addressAccuracy);
    }

    public final int hashCode() {
        int iB = w.b(this.addressLatLng.hashCode() * 31, 31, this.finalGpsInaccuracy);
        String str = this.staleness;
        int iB2 = w.b((this.xpFlag.hashCode() + w.b((iB + (str == null ? 0 : str.hashCode())) * 31, 31, this.gps)) * 31, 31, this.originalPing);
        String str2 = this.addressId;
        int iHashCode = (iB2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.addressUid;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.pinMovementCount;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.recenterClickCount;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.zoomInCount;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.zoomOutCount;
        int iHashCode6 = (iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.nearbyPolygonCountTouched;
        int iHashCode7 = (iHashCode6 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str4 = this.mapsRecenterIconRevamp;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num6 = this.addressAccuracy;
        return iHashCode8 + (num6 != null ? num6.hashCode() : 0);
    }

    public final String toString() {
        String str = this.addressLatLng;
        String str2 = this.finalGpsInaccuracy;
        String str3 = this.staleness;
        String str4 = this.gps;
        LocationGps locationGps = this.xpFlag;
        String str5 = this.originalPing;
        String str6 = this.addressId;
        String str7 = this.addressUid;
        Integer num = this.pinMovementCount;
        Integer num2 = this.recenterClickCount;
        Integer num3 = this.zoomInCount;
        Integer num4 = this.zoomOutCount;
        Integer num5 = this.nearbyPolygonCountTouched;
        String str8 = this.mapsRecenterIconRevamp;
        Integer num6 = this.addressAccuracy;
        StringBuilder sbW = w.w("LocationObjectLog(addressLatLng=", str, ", finalGpsInaccuracy=", str2, ", staleness=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", gps=", str4, ", xpFlag=");
        sbW.append(locationGps);
        sbW.append(", originalPing=");
        sbW.append(str5);
        sbW.append(", addressId=");
        androidx.compose.ui.unit.a.z(sbW, str6, ", addressUid=", str7, ", pinMovementCount=");
        a1.A(sbW, num, ", recenterClickCount=", num2, ", zoomInCount=");
        a1.A(sbW, num3, ", zoomOutCount=", num4, ", nearbyPolygonCountTouched=");
        a1.y(num5, ", mapsRecenterIconRevamp=", str8, ", addressAccuracy=", sbW);
        return a1.l(sbW, num6, ")");
    }

    public f() {
        this(null, null, null, null, null, 32767);
    }
}
