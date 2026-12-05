package in.swiggy.android.tejas.feature.recommends;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/tejas/feature/recommends/d;", "", "Lin/swiggy/android/tejas/feature/recommends/e;", FirebaseAnalytics.Param.LOCATION, "Lin/swiggy/android/tejas/feature/recommends/e;", "a", "()Lin/swiggy/android/tejas/feature/recommends/e;", "setLocation", "(Lin/swiggy/android/tejas/feature/recommends/e;)V", "", "locationType", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "setLocationType", "(Ljava/lang/String;)V", "Lin/swiggy/android/tejas/feature/recommends/h;", "viewport", "Lin/swiggy/android/tejas/feature/recommends/h;", "getViewport", "()Lin/swiggy/android/tejas/feature/recommends/h;", "setViewport", "(Lin/swiggy/android/tejas/feature/recommends/h;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d {

    @SerializedName(FirebaseAnalytics.Param.LOCATION)
    private e location = null;

    @SerializedName("location_type")
    private String locationType = null;

    @SerializedName("viewport")
    private h viewport = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final e getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getLocationType() {
        return this.locationType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.location, dVar.location) && Intrinsics.e(this.locationType, dVar.locationType) && Intrinsics.e(this.viewport, dVar.viewport);
    }

    public final int hashCode() {
        e eVar = this.location;
        int iHashCode = (eVar == null ? 0 : eVar.hashCode()) * 31;
        String str = this.locationType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        h hVar = this.viewport;
        return iHashCode2 + (hVar != null ? hVar.hashCode() : 0);
    }

    public final String toString() {
        return "RecommendsGeometry(location=" + this.location + ", locationType=" + this.locationType + ", viewport=" + this.viewport + ")";
    }
}
