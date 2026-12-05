package in.swiggy.android.tejas.feature.locationbased;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/feature/locationbased/h;", "", "Lin/swiggy/android/tejas/feature/locationbased/dash/b;", "dashAvailabilityData", "Lin/swiggy/android/tejas/feature/locationbased/dash/b;", "b", "()Lin/swiggy/android/tejas/feature/locationbased/dash/b;", "setDashAvailabilityData", "(Lin/swiggy/android/tejas/feature/locationbased/dash/b;)V", "Lin/swiggy/android/tejas/feature/locationbased/cityinfo/a;", "cityInfo", "Lin/swiggy/android/tejas/feature/locationbased/cityinfo/a;", "a", "()Lin/swiggy/android/tejas/feature/locationbased/cityinfo/a;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class h {

    @SerializedName("CITY_INFO")
    private final in.swiggy.android.tejas.feature.locationbased.cityinfo.a cityInfo;

    @SerializedName("SWIGGY_DASH")
    private in.swiggy.android.tejas.feature.locationbased.dash.b dashAvailabilityData;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final in.swiggy.android.tejas.feature.locationbased.cityinfo.a getCityInfo() {
        return this.cityInfo;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final in.swiggy.android.tejas.feature.locationbased.dash.b getDashAvailabilityData() {
        return this.dashAvailabilityData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.dashAvailabilityData, hVar.dashAvailabilityData) && Intrinsics.e(this.cityInfo, hVar.cityInfo);
    }

    public final int hashCode() {
        in.swiggy.android.tejas.feature.locationbased.dash.b bVar = this.dashAvailabilityData;
        int iHashCode = (bVar == null ? 0 : bVar.hashCode()) * 31;
        in.swiggy.android.tejas.feature.locationbased.cityinfo.a aVar = this.cityInfo;
        return iHashCode + (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        return "LocationBasedFeaturesResponseData(dashAvailabilityData=" + this.dashAvailabilityData + ", cityInfo=" + this.cityInfo + ")";
    }
}
