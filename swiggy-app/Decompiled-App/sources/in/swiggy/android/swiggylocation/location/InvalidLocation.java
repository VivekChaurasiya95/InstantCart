package in.swiggy.android.swiggylocation.location;

import android.location.Location;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/swiggylocation/location/InvalidLocation;", "Lin/swiggy/android/swiggylocation/location/LocationEvent;", FirebaseAnalytics.Param.LOCATION}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class InvalidLocation extends LocationEvent {
    public final LocationData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Throwable f64736c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvalidLocation(LocationData locationData, Throwable th, int i2) {
        super(null);
        locationData = (i2 & 1) != 0 ? new LocationData(new Location(""), new e(new d(null, 31), new f(null, null, null, null, null, 32767))) : locationData;
        th = (i2 & 2) != 0 ? null : th;
        this.b = locationData;
        this.f64736c = th;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InvalidLocation)) {
            return false;
        }
        InvalidLocation invalidLocation = (InvalidLocation) obj;
        return Intrinsics.e(this.b, invalidLocation.b) && Intrinsics.e(this.f64736c, invalidLocation.f64736c);
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        Throwable th = this.f64736c;
        return iHashCode + (th == null ? 0 : th.hashCode());
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return "InvalidLocation(locationData=" + this.b + ", throwable=" + this.f64736c + ")";
    }
}
