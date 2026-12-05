package in.swiggy.android.tejas.feature.location.model;

import android.os.Build;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006\"\u0004\b\u0012\u0010\bR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0004\u001a\u0004\b\u001b\u0010\u0006\"\u0004\b\u001c\u0010\bR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0004R\u001a\u0010\u001f\u001a\u00020\u001e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u001a\u0010&\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010$\u001a\u0004\b&\u0010%¨\u0006'"}, d2 = {"Lin/swiggy/android/tejas/feature/location/model/a;", "", "", "gpsSource", "Ljava/lang/String;", "getGpsSource", "()Ljava/lang/String;", "setGpsSource", "(Ljava/lang/String;)V", "", "addressLocationExperiment", "Ljava/lang/Boolean;", "getAddressLocationExperiment", "()Ljava/lang/Boolean;", "setAddressLocationExperiment", "(Ljava/lang/Boolean;)V", "halfCardSource", "getHalfCardSource", "setHalfCardSource", "", "fetchLocationInMillis", "Ljava/lang/Long;", "getFetchLocationInMillis", "()Ljava/lang/Long;", "setFetchLocationInMillis", "(Ljava/lang/Long;)V", AnalyticsAttribute.DEVICE_MODEL_ATTRIBUTE, "getDeviceModel", "setDeviceModel", "appSessionId", "", AnalyticsAttribute.OS_VERSION_ATTRIBUTE, "I", "getOsVersion", "()I", "isFromPN", "Z", "()Z", "isAddressReDefaulted", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName("address-location-experiment")
    private Boolean addressLocationExperiment;

    @SerializedName("app-session-id")
    public String appSessionId;

    @SerializedName("device-model")
    private String deviceModel;

    @SerializedName("fetch-location-in-millis")
    private Long fetchLocationInMillis;

    @SerializedName("gps-source")
    private String gpsSource;

    @SerializedName("half-card-source")
    private String halfCardSource;

    @SerializedName("address-redefaulted")
    private final boolean isAddressReDefaulted;

    @SerializedName("from-pn")
    private final boolean isFromPN;

    @SerializedName("os-version")
    private final int osVersion;

    public a() {
        int i2 = Build.VERSION.SDK_INT;
        this.gpsSource = null;
        this.addressLocationExperiment = null;
        this.halfCardSource = null;
        this.fetchLocationInMillis = 0L;
        this.deviceModel = null;
        this.appSessionId = null;
        this.osVersion = i2;
        this.isFromPN = false;
        this.isAddressReDefaulted = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.gpsSource, aVar.gpsSource) && Intrinsics.e(this.addressLocationExperiment, aVar.addressLocationExperiment) && Intrinsics.e(this.halfCardSource, aVar.halfCardSource) && Intrinsics.e(this.fetchLocationInMillis, aVar.fetchLocationInMillis) && Intrinsics.e(this.deviceModel, aVar.deviceModel) && Intrinsics.e(this.appSessionId, aVar.appSessionId) && this.osVersion == aVar.osVersion && this.isFromPN == aVar.isFromPN && this.isAddressReDefaulted == aVar.isAddressReDefaulted;
    }

    public final int hashCode() {
        String str = this.gpsSource;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.addressLocationExperiment;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.halfCardSource;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l2 = this.fetchLocationInMillis;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str3 = this.deviceModel;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.appSessionId;
        return Boolean.hashCode(this.isAddressReDefaulted) + w.c(l.b(this.osVersion, (iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31, 31), 31, this.isFromPN);
    }

    public final String toString() {
        String str = this.gpsSource;
        Boolean bool = this.addressLocationExperiment;
        String str2 = this.halfCardSource;
        Long l2 = this.fetchLocationInMillis;
        String str3 = this.deviceModel;
        String str4 = this.appSessionId;
        int i2 = this.osVersion;
        boolean z = this.isFromPN;
        boolean z2 = this.isAddressReDefaulted;
        StringBuilder sb = new StringBuilder("DefaultingEventSource(gpsSource=");
        sb.append(str);
        sb.append(", addressLocationExperiment=");
        sb.append(bool);
        sb.append(", halfCardSource=");
        sb.append(str2);
        sb.append(", fetchLocationInMillis=");
        sb.append(l2);
        sb.append(", deviceModel=");
        androidx.compose.ui.unit.a.z(sb, str3, ", appSessionId=", str4, ", osVersion=");
        h.B(sb, i2, ", isFromPN=", z, ", isAddressReDefaulted=");
        return w.q(sb, z2, ")");
    }
}
