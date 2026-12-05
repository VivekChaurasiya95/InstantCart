package in.swiggy.android.tejas.feature.discovery.pageskeleton.model;

import androidx.appcompat.widget.a1;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    private final String isFoodPageVisit;
    private final String isLocationSaved;
    private final boolean isPreferredBl;
    private final double latitude;
    private final double longitude;
    private final String pushNotificationsStatus;

    @NotNull
    private final c request;

    public b(double d2, double d3, boolean z, String str, String str2, String str3, c cVar) {
        this.latitude = d2;
        this.longitude = d3;
        this.isPreferredBl = z;
        this.isFoodPageVisit = str;
        this.isLocationSaved = str2;
        this.pushNotificationsStatus = str3;
        this.request = cVar;
    }

    public final double a() {
        return this.latitude;
    }

    public final double b() {
        return this.longitude;
    }

    public final String c() {
        return this.pushNotificationsStatus;
    }

    public final c d() {
        return this.request;
    }

    public final String e() {
        return this.isFoodPageVisit;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Double.compare(this.latitude, bVar.latitude) == 0 && Double.compare(this.longitude, bVar.longitude) == 0 && this.isPreferredBl == bVar.isPreferredBl && Intrinsics.e(this.isFoodPageVisit, bVar.isFoodPageVisit) && Intrinsics.e(this.isLocationSaved, bVar.isLocationSaved) && Intrinsics.e(this.pushNotificationsStatus, bVar.pushNotificationsStatus) && Intrinsics.e(this.request, bVar.request);
    }

    public final String f() {
        return this.isLocationSaved;
    }

    public final boolean g() {
        return this.isPreferredBl;
    }

    public final int hashCode() {
        int iC = w.c(a1.b(this.longitude, Double.hashCode(this.latitude) * 31, 31), 31, this.isPreferredBl);
        String str = this.isFoodPageVisit;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.isLocationSaved;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.pushNotificationsStatus;
        return this.request.hashCode() + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        double d2 = this.latitude;
        double d3 = this.longitude;
        boolean z = this.isPreferredBl;
        String str = this.isFoodPageVisit;
        String str2 = this.isLocationSaved;
        String str3 = this.pushNotificationsStatus;
        c cVar = this.request;
        StringBuilder sbP = a1.p("AggregatedSkeletonParams(latitude=", ", longitude=", d2);
        sbP.append(d3);
        sbP.append(", isPreferredBl=");
        sbP.append(z);
        androidx.compose.ui.unit.a.z(sbP, ", isFoodPageVisit=", str, ", isLocationSaved=", str2);
        sbP.append(", pushNotificationsStatus=");
        sbP.append(str3);
        sbP.append(", request=");
        sbP.append(cVar);
        sbP.append(")");
        return sbP.toString();
    }
}
