package in.swiggy.android.tejas.feature.home.model.configs;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final boolean clearCache;
    private final Boolean isLocationSaved;
    private double lat;
    private double lng;
    private String pageOffset;
    private final String pushNotificationsStatus;
    private final long ttl;
    private final String userSignalKey;
    private final String userSignalValue;
    private Integer pageLimit = null;
    private final String segmentId = null;
    private final String segmentDomain = null;

    public a(double d2, double d3, String str, long j2, boolean z, Boolean bool, String str2, String str3, String str4) {
        this.lat = d2;
        this.lng = d3;
        this.pageOffset = str;
        this.ttl = j2;
        this.clearCache = z;
        this.isLocationSaved = bool;
        this.userSignalKey = str2;
        this.userSignalValue = str3;
        this.pushNotificationsStatus = str4;
    }

    public final boolean a() {
        return this.clearCache;
    }

    public final double b() {
        return this.lat;
    }

    public final double c() {
        return this.lng;
    }

    public final Integer d() {
        return this.pageLimit;
    }

    public final String e() {
        return this.pageOffset;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return aVar.lat == this.lat && aVar.lng == this.lng && Intrinsics.e(aVar.pageLimit, this.pageLimit) && Intrinsics.e(aVar.pageOffset, this.pageOffset) && Intrinsics.e(aVar.segmentId, this.segmentId) && Intrinsics.e(aVar.segmentDomain, this.segmentDomain) && Intrinsics.e(aVar.userSignalKey, this.userSignalKey) && Intrinsics.e(aVar.userSignalValue, this.userSignalValue);
    }

    public final String f() {
        return this.pushNotificationsStatus;
    }

    public final String g() {
        return this.segmentDomain;
    }

    public final String h() {
        return this.segmentId;
    }

    public final int hashCode() {
        int iB = a1.b(this.lng, Double.hashCode(this.lat) * 31, 31);
        Integer num = this.pageLimit;
        int iIntValue = (iB + (num != null ? num.intValue() : 0)) * 31;
        String str = this.pageOffset;
        int iHashCode = (iIntValue + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.segmentId;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.segmentDomain;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.userSignalKey;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.userSignalValue;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final long i() {
        return this.ttl;
    }

    public final String j() {
        return this.userSignalKey;
    }

    public final String k() {
        return this.userSignalValue;
    }

    public final Boolean l() {
        return this.isLocationSaved;
    }

    public final String toString() {
        double d2 = this.lat;
        double d3 = this.lng;
        Integer num = this.pageLimit;
        String str = this.pageOffset;
        long j2 = this.ttl;
        String str2 = this.segmentId;
        String str3 = this.segmentDomain;
        String str4 = this.userSignalKey;
        String str5 = this.userSignalValue;
        StringBuilder sbP = a1.p("lat=", ", lng=", d2);
        sbP.append(d3);
        sbP.append(", pageLimit=");
        sbP.append(num);
        a1.B(sbP, ", pageOffset=", str, ", ttl=");
        sbP.append(j2);
        sbP.append(", segmentId=");
        sbP.append(str2);
        androidx.compose.ui.unit.a.z(sbP, ", segmentDomain=", str3, ", userSignalKey=", str4);
        return l.v(sbP, ", userSignalValue=", str5);
    }
}
