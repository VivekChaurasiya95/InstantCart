package in.swiggy.android.tejas.oldapi.models;

import android.location.Location;
import androidx.appcompat.widget.a1;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public final class h {
    private float accuracy;
    private double latitude;
    private double longitude;
    private long time;

    public static h b(Location location) {
        h hVar = new h();
        hVar.time = 0L;
        hVar.latitude = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        hVar.longitude = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        hVar.accuracy = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        hVar.latitude = location.getLatitude();
        hVar.longitude = location.getLongitude();
        hVar.time = location.getTime();
        hVar.accuracy = location.getAccuracy();
        return hVar;
    }

    public final Location a() {
        Location location = new Location("");
        location.setLatitude(this.latitude);
        location.setLongitude(this.longitude);
        location.setTime(this.time);
        location.setAccuracy(this.accuracy);
        return location;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && h.class == obj.getClass()) {
            h hVar = (h) obj;
            if (this.time == hVar.time && Double.compare(hVar.latitude, this.latitude) == 0 && Double.compare(hVar.longitude, this.longitude) == 0 && Float.compare(hVar.accuracy, this.accuracy) == 0) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.time), Double.valueOf(this.latitude), Double.valueOf(this.longitude), Float.valueOf(this.accuracy));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SimpleLocation{time=");
        sb.append(this.time);
        sb.append(", latitude=");
        sb.append(this.latitude);
        sb.append(", longitude=");
        sb.append(this.longitude);
        sb.append(", accuracy=");
        return a1.k(sb, this.accuracy, '}');
    }
}
