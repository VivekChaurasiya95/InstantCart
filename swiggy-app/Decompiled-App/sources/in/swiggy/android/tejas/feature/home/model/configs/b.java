package in.swiggy.android.tejas.feature.home.model.configs;

import androidx.appcompat.widget.a1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    private final boolean clearCache;
    private boolean isDefaultPage;
    private final boolean isFirstCall;
    private boolean isFoodPageVisit;
    private final Boolean isLocationSaved;
    private final boolean isPathwaysEnabled;
    private final boolean isTopNavEntry;
    private double lat;
    private double lng;
    private final String pushNotificationsStatus;

    @NotNull
    private Object requestBody;
    private final String requestedFoodPathwayTab;
    private final long ttl;

    public b(double d2, double d3, Object obj, long j2, boolean z, boolean z2, boolean z3, Boolean bool, boolean z4, String str, boolean z5, boolean z6, String str2) {
        this.lat = d2;
        this.lng = d3;
        this.requestBody = obj;
        this.ttl = j2;
        this.clearCache = z;
        this.isFoodPageVisit = z2;
        this.isDefaultPage = z3;
        this.isLocationSaved = bool;
        this.isTopNavEntry = z4;
        this.pushNotificationsStatus = str;
        this.isFirstCall = z5;
        this.isPathwaysEnabled = z6;
        this.requestedFoodPathwayTab = str2;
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

    public final String d() {
        return this.pushNotificationsStatus;
    }

    public final Object e() {
        return this.requestBody;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return bVar.lat == this.lat && bVar.lng == this.lng && Intrinsics.e(bVar.requestBody, this.requestBody) && bVar.isTopNavEntry == this.isTopNavEntry;
    }

    public final String f() {
        return this.requestedFoodPathwayTab;
    }

    public final long g() {
        return this.ttl;
    }

    public final boolean h() {
        return this.isDefaultPage;
    }

    public final int hashCode() {
        return this.requestBody.hashCode() + a1.b(this.lng, Double.hashCode(this.lat) * 31, 31);
    }

    public final boolean i() {
        return this.isFirstCall;
    }

    public final boolean j() {
        return this.isFoodPageVisit;
    }

    public final Boolean k() {
        return this.isLocationSaved;
    }

    public final boolean l() {
        return this.isPathwaysEnabled;
    }

    public final boolean m() {
        return this.isTopNavEntry;
    }

    public final String toString() {
        double d2 = this.lat;
        double d3 = this.lng;
        Object obj = this.requestBody;
        long j2 = this.ttl;
        StringBuilder sbP = a1.p("lat=", ", lng=", d2);
        sbP.append(d3);
        sbP.append(", requestBody=");
        sbP.append(obj);
        sbP.append(", ttl=");
        sbP.append(j2);
        return sbP.toString();
    }
}
