package in.swiggy.android.swiggylocation.location;

import androidx.camera.camera2.internal.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\u0010\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000b\u0010\u000fR\"\u0010\u0013\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006\"\u0004\b\u0003\u0010\bR\"\u0010\u0017\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0015\u0010\u0006\"\u0004\b\u0016\u0010\bR\"\u0010\u001b\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0004\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\b¨\u0006\u001c"}, d2 = {"Lin/swiggy/android/swiggylocation/location/d;", "", "", "a", "Ljava/lang/String;", "getGpsInaccuracy", "()Ljava/lang/String;", "setGpsInaccuracy", "(Ljava/lang/String;)V", "gpsInaccuracy", "", "b", "I", "getTryCount", "()I", "(I)V", "tryCount", "c", "getAccepted", "accepted", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "getSource", "setSource", "source", "e", "getType", "setType", "type", FirebaseAnalytics.Param.LOCATION}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("gps-inaccuracy")
    @NotNull
    private String gpsInaccuracy;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("try-count")
    private int tryCount;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("accepted")
    @NotNull
    private String accepted;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("source")
    @NotNull
    private String source;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("type")
    @NotNull
    private String type;

    public d(String str, int i2) {
        str = (i2 & 1) != 0 ? "0" : str;
        String str2 = (i2 & 4) != 0 ? "no" : "yes";
        str.getClass();
        this.gpsInaccuracy = str;
        this.tryCount = 1;
        this.accepted = str2;
        this.source = "";
        this.type = "";
    }

    public final void a() {
        this.accepted = "no";
    }

    public final void b(int i2) {
        this.tryCount = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.gpsInaccuracy, dVar.gpsInaccuracy) && this.tryCount == dVar.tryCount && Intrinsics.e(this.accepted, dVar.accepted) && Intrinsics.e(this.source, dVar.source) && Intrinsics.e(this.type, dVar.type);
    }

    public final int hashCode() {
        return this.type.hashCode() + w.b(w.b(l.b(this.tryCount, this.gpsInaccuracy.hashCode() * 31, 31), 31, this.accepted), 31, this.source);
    }

    public final String toString() {
        String str = this.gpsInaccuracy;
        int i2 = this.tryCount;
        String str2 = this.accepted;
        String str3 = this.source;
        String str4 = this.type;
        StringBuilder sbR = androidx.activity.a.r(i2, "LocationContextLog(gpsInaccuracy=", str, ", tryCount=", ", accepted=");
        androidx.compose.ui.unit.a.z(sbR, str2, ", source=", str3, ", type=");
        return l.v(sbR, str4, ")");
    }

    public d() {
        this(null, 31);
    }
}
