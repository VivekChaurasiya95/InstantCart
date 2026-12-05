package in.swiggy.android.tejas.feature.google.googlereversegeocode.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/feature/google/googlereversegeocode/model/e;", "", "Lin/swiggy/android/tejas/feature/google/googlereversegeocode/model/g;", FirebaseAnalytics.Param.LOCATION, "Lin/swiggy/android/tejas/feature/google/googlereversegeocode/model/g;", "a", "()Lin/swiggy/android/tejas/feature/google/googlereversegeocode/model/g;", "b", "(Lin/swiggy/android/tejas/feature/google/googlereversegeocode/model/g;)V", "", "locationType", "Ljava/lang/String;", "getLocationType", "()Ljava/lang/String;", "setLocationType", "(Ljava/lang/String;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class e {

    @SerializedName(FirebaseAnalytics.Param.LOCATION)
    private g location;

    @SerializedName("location_type")
    private String locationType;

    public e(g gVar, String str) {
        this.location = gVar;
        this.locationType = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final g getLocation() {
        return this.location;
    }

    public final void b(g gVar) {
        this.location = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.location, eVar.location) && Intrinsics.e(this.locationType, eVar.locationType);
    }

    public final int hashCode() {
        g gVar = this.location;
        int iHashCode = (gVar == null ? 0 : gVar.hashCode()) * 31;
        String str = this.locationType;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "GooglePlaceGeometry(location=" + this.location + ", locationType=" + this.locationType + ")";
    }

    public e() {
        this(null, null);
    }
}
