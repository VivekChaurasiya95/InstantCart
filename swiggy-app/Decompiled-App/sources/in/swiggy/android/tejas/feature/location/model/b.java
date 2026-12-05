package in.swiggy.android.tejas.feature.location.model;

import androidx.camera.camera2.internal.l;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    public static final a Companion = new a(0);

    @NotNull
    private static final String FRESH_GPS_LOCATION = "fresh-gps-location";

    @NotNull
    private static final String LAST_KNOWN_LOCATION = "last-known-location";

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.location.model.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lin/swiggy/android/tejas/feature/location/model/b$b;", "", "", "lat", "Ljava/lang/Double;", "getLat", "()Ljava/lang/Double;", "setLat", "(Ljava/lang/Double;)V", "lng", "getLng", "setLng", "", "gpsInaccuracy", "Ljava/lang/Float;", "getGpsInaccuracy", "()Ljava/lang/Float;", "setGpsInaccuracy", "(Ljava/lang/Float;)V", "", "gpsStaleInMillis", "Ljava/lang/Long;", "getGpsStaleInMillis", "()Ljava/lang/Long;", "setGpsStaleInMillis", "(Ljava/lang/Long;)V", "", "locationType", "Ljava/lang/String;", "getLocationType", "()Ljava/lang/String;", "setLocationType", "(Ljava/lang/String;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class C0116b {

        @SerializedName("inaccuracy-in-metres")
        private Float gpsInaccuracy;

        @SerializedName("stale-in-millis")
        private Long gpsStaleInMillis;

        @SerializedName("lat")
        private Double lat;

        @SerializedName("lng")
        private Double lng;

        @SerializedName("location-type")
        private String locationType;

        public C0116b() {
            Double dValueOf = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
            Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            this.lat = dValueOf;
            this.lng = dValueOf;
            this.gpsInaccuracy = fValueOf;
            this.gpsStaleInMillis = 0L;
            this.locationType = null;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0116b)) {
                return false;
            }
            C0116b c0116b = (C0116b) obj;
            return Intrinsics.e(this.lat, c0116b.lat) && Intrinsics.e(this.lng, c0116b.lng) && Intrinsics.e(this.gpsInaccuracy, c0116b.gpsInaccuracy) && Intrinsics.e(this.gpsStaleInMillis, c0116b.gpsStaleInMillis) && Intrinsics.e(this.locationType, c0116b.locationType);
        }

        public final int hashCode() {
            Double d2 = this.lat;
            int iHashCode = (d2 == null ? 0 : d2.hashCode()) * 31;
            Double d3 = this.lng;
            int iHashCode2 = (iHashCode + (d3 == null ? 0 : d3.hashCode())) * 31;
            Float f2 = this.gpsInaccuracy;
            int iHashCode3 = (iHashCode2 + (f2 == null ? 0 : f2.hashCode())) * 31;
            Long l2 = this.gpsStaleInMillis;
            int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
            String str = this.locationType;
            return iHashCode4 + (str != null ? str.hashCode() : 0);
        }

        public final String toString() {
            Double d2 = this.lat;
            Double d3 = this.lng;
            Float f2 = this.gpsInaccuracy;
            Long l2 = this.gpsStaleInMillis;
            String str = this.locationType;
            StringBuilder sb = new StringBuilder("DiscardedLocationAttributes(lat=");
            sb.append(d2);
            sb.append(", lng=");
            sb.append(d3);
            sb.append(", gpsInaccuracy=");
            sb.append(f2);
            sb.append(", gpsStaleInMillis=");
            sb.append(l2);
            sb.append(", locationType=");
            return l.v(sb, str, ")");
        }
    }

    public static final class a {
        public /* synthetic */ a(int i2) {
            this();
        }

        private a() {
        }
    }
}
