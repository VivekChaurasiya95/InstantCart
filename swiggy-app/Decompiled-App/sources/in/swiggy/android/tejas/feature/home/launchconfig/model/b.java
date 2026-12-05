package in.swiggy.android.tejas.feature.home.launchconfig.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/feature/home/launchconfig/model/b;", "", "Lin/swiggy/android/tejas/feature/home/launchconfig/model/d;", "gpsLocation", "Lin/swiggy/android/tejas/feature/home/launchconfig/model/d;", "getGpsLocation", "()Lin/swiggy/android/tejas/feature/home/launchconfig/model/d;", "pinLocation", "getPinLocation", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    @SerializedName("gps_location")
    @NotNull
    private final d gpsLocation;

    @SerializedName("pin_location")
    @NotNull
    private final d pinLocation;

    public b(d dVar, d dVar2) {
        this.gpsLocation = dVar;
        this.pinLocation = dVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.gpsLocation, bVar.gpsLocation) && Intrinsics.e(this.pinLocation, bVar.pinLocation);
    }

    public final int hashCode() {
        return this.pinLocation.hashCode() + (this.gpsLocation.hashCode() * 31);
    }

    public final String toString() {
        return "LaunchConfigRequestParams(gpsLocation=" + this.gpsLocation + ", pinLocation=" + this.pinLocation + ")";
    }
}
