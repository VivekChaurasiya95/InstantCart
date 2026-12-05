package in.swiggy.android.tejas.feature.launch.model.network;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/tejas/feature/launch/model/network/d;", "", "", "appsFlyerId", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "advertisingId", "b", "firebaseId", "f", "appSetId", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "androidId", "c", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d {

    @SerializedName("advertisingId")
    @NotNull
    private final String advertisingId;

    @SerializedName("andi")
    @NotNull
    private final String androidId;

    @SerializedName("asid")
    @NotNull
    private final String appSetId;

    @SerializedName("appsFlyerId")
    @NotNull
    private final String appsFlyerId;

    @SerializedName("firebaseId")
    @NotNull
    private final String firebaseId;

    public d(String str, String str2, String str3, String str4, String str5) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        this.appsFlyerId = str;
        this.advertisingId = str2;
        this.firebaseId = str3;
        this.appSetId = str4;
        this.androidId = str5;
    }

    public static d a(d dVar, String str, String str2) {
        String str3 = dVar.firebaseId;
        String str4 = dVar.appSetId;
        String str5 = dVar.androidId;
        str3.getClass();
        str4.getClass();
        str5.getClass();
        return new d(str, str2, str3, str4, str5);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getAdvertisingId() {
        return this.advertisingId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getAndroidId() {
        return this.androidId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getAppSetId() {
        return this.appSetId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getAppsFlyerId() {
        return this.appsFlyerId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.appsFlyerId, dVar.appsFlyerId) && Intrinsics.e(this.advertisingId, dVar.advertisingId) && Intrinsics.e(this.firebaseId, dVar.firebaseId) && Intrinsics.e(this.appSetId, dVar.appSetId) && Intrinsics.e(this.androidId, dVar.androidId);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getFirebaseId() {
        return this.firebaseId;
    }

    public final int hashCode() {
        return this.androidId.hashCode() + w.b(w.b(w.b(this.appsFlyerId.hashCode() * 31, 31, this.advertisingId), 31, this.firebaseId), 31, this.appSetId);
    }

    public final String toString() {
        String str = this.appsFlyerId;
        String str2 = this.advertisingId;
        String str3 = this.firebaseId;
        String str4 = this.appSetId;
        String str5 = this.androidId;
        StringBuilder sbW = w.w("LaunchHeaders(appsFlyerId=", str, ", advertisingId=", str2, ", firebaseId=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", appSetId=", str4, ", androidId=");
        return l.v(sbW, str5, ")");
    }

    public d() {
        this("", "", "", "", "");
    }
}
