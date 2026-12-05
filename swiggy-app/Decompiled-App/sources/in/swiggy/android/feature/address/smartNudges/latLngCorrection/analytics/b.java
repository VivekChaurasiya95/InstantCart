package in.swiggy.android.feature.address.smartNudges.latLngCorrection.analytics;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import in.swiggy.android.feature.address.smartNudges.d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\u0003\u0010\nR\u001a\u0010\u000e\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\nR\u001a\u0010\u0011\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u0010\u0010\n¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/feature/address/smartNudges/latLngCorrection/analytics/b;", "", "Lin/swiggy/android/feature/address/smartNudges/d;", "a", "Lin/swiggy/android/feature/address/smartNudges/d;", "b", "()Lin/swiggy/android/feature/address/smartNudges/d;", "smartNudgeAddressAnalytics", "", "Ljava/lang/String;", "()Ljava/lang/String;", "addressId", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "getLatitude", in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LATITUDE, "e", "getLongitude", in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LONGITUDE, Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("smart_nudges_details")
    @NotNull
    private final d smartNudgeAddressAnalytics;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName(EditReceiverDetailsProcessor.KEY_ADDRESS_ID)
    @NotNull
    private final String addressId;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f47693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("address_latitude")
    @NotNull
    private final String latitude;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("address_longitude")
    @NotNull
    private final String longitude;

    public b(d dVar, String str, String str2, String str3, String str4) {
        this.smartNudgeAddressAnalytics = dVar;
        this.addressId = str;
        this.f47693c = str2;
        this.latitude = str3;
        this.longitude = str4;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final d getSmartNudgeAddressAnalytics() {
        return this.smartNudgeAddressAnalytics;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.smartNudgeAddressAnalytics, bVar.smartNudgeAddressAnalytics) && Intrinsics.e(this.addressId, bVar.addressId) && this.f47693c.equals(bVar.f47693c) && Intrinsics.e(this.latitude, bVar.latitude) && Intrinsics.e(this.longitude, bVar.longitude);
    }

    public final int hashCode() {
        return this.longitude.hashCode() + w.b(w.b(w.b(this.smartNudgeAddressAnalytics.hashCode() * 31, 31, this.addressId), 31, this.f47693c), 31, this.latitude);
    }

    public final String toString() {
        d dVar = this.smartNudgeAddressAnalytics;
        String str = this.addressId;
        String str2 = this.latitude;
        String str3 = this.longitude;
        StringBuilder sb = new StringBuilder("LatLngCorrectionAnalytics(smartNudgeAddressAnalytics=");
        sb.append(dVar);
        sb.append(", addressId=");
        sb.append(str);
        sb.append(", source=");
        androidx.compose.ui.unit.a.z(sb, this.f47693c, ", latitude=", str2, ", longitude=");
        return l.v(sb, str3, ")");
    }
}
