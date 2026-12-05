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
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\r\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\fR\u001a\u0010\u0013\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\n\u001a\u0004\b\u0012\u0010\fR\u001a\u0010\u0016\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0015\u0010\fR\u001a\u0010\u0019\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\n\u001a\u0004\b\u0018\u0010\f¨\u0006\u001a"}, d2 = {"Lin/swiggy/android/feature/address/smartNudges/latLngCorrection/analytics/a;", "", "Lin/swiggy/android/feature/address/smartNudges/d;", "a", "Lin/swiggy/android/feature/address/smartNudges/d;", "getSmartNudgeAddressAnalytics", "()Lin/swiggy/android/feature/address/smartNudges/d;", "smartNudgeAddressAnalytics", "", "b", "Ljava/lang/String;", "getAddressId", "()Ljava/lang/String;", "addressId", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "getSuggestedLatitude", "suggestedLatitude", "e", "getSuggestedLongitude", "suggestedLongitude", "f", "getFinalLatitude", "finalLatitude", "g", "getFinalLongitude", "finalLongitude", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("smart_nudges_details")
    private final d smartNudgeAddressAnalytics;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName(EditReceiverDetailsProcessor.KEY_ADDRESS_ID)
    @NotNull
    private final String addressId;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f47687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("suggested_latitude")
    @NotNull
    private final String suggestedLatitude;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("suggested longitude")
    @NotNull
    private final String suggestedLongitude;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @SerializedName("final_latitude")
    @NotNull
    private final String finalLatitude;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @SerializedName("final_longitude")
    @NotNull
    private final String finalLongitude;

    public a(d dVar, String str, String str2, String str3, String str4, String str5, String str6) {
        str5.getClass();
        str6.getClass();
        this.smartNudgeAddressAnalytics = dVar;
        this.addressId = str;
        this.f47687c = str2;
        this.suggestedLatitude = str3;
        this.suggestedLongitude = str4;
        this.finalLatitude = str5;
        this.finalLongitude = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.smartNudgeAddressAnalytics, aVar.smartNudgeAddressAnalytics) && Intrinsics.e(this.addressId, aVar.addressId) && this.f47687c.equals(aVar.f47687c) && Intrinsics.e(this.suggestedLatitude, aVar.suggestedLatitude) && Intrinsics.e(this.suggestedLongitude, aVar.suggestedLongitude) && Intrinsics.e(this.finalLatitude, aVar.finalLatitude) && Intrinsics.e(this.finalLongitude, aVar.finalLongitude);
    }

    public final int hashCode() {
        d dVar = this.smartNudgeAddressAnalytics;
        return this.finalLongitude.hashCode() + w.b(w.b(w.b(w.b(w.b((dVar == null ? 0 : dVar.hashCode()) * 31, 31, this.addressId), 31, this.f47687c), 31, this.suggestedLatitude), 31, this.suggestedLongitude), 31, this.finalLatitude);
    }

    public final String toString() {
        d dVar = this.smartNudgeAddressAnalytics;
        String str = this.addressId;
        String str2 = this.suggestedLatitude;
        String str3 = this.suggestedLongitude;
        String str4 = this.finalLatitude;
        String str5 = this.finalLongitude;
        StringBuilder sb = new StringBuilder("FinalLatLngCorrectionAnalytics(smartNudgeAddressAnalytics=");
        sb.append(dVar);
        sb.append(", addressId=");
        sb.append(str);
        sb.append(", source=");
        androidx.compose.ui.unit.a.z(sb, this.f47687c, ", suggestedLatitude=", str2, ", suggestedLongitude=");
        androidx.compose.ui.unit.a.z(sb, str3, ", finalLatitude=", str4, ", finalLongitude=");
        return l.v(sb, str5, ")");
    }
}
