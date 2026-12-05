package in.swiggy.android.swiggylocation.location;

import android.location.Location;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/swiggylocation/location/LocationData;", "Lin/swiggy/android/swiggylocation/location/LocationEvent;", FirebaseAnalytics.Param.LOCATION}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class LocationData extends LocationEvent {
    public final Location b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f64737c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationData(Location location, e eVar) {
        super(null);
        location.getClass();
        this.b = location;
        this.f64737c = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationData)) {
            return false;
        }
        LocationData locationData = (LocationData) obj;
        return Intrinsics.e(this.b, locationData.b) && Intrinsics.e(this.f64737c, locationData.f64737c);
    }

    public final int hashCode() {
        return this.f64737c.hashCode() + (this.b.hashCode() * 31);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return "LocationData(location=" + this.b + ", log=" + this.f64737c + ")";
    }
}
