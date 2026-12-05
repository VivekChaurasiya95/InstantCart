package in.swiggy.android.tejas.feature.google.directionscache.api;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/feature/google/directionscache/api/c;", "", "", "clientId", "Ljava/lang/String;", "getClientId", "()Ljava/lang/String;", "Lin/swiggy/android/tejas/feature/google/directionscache/api/a;", FirebaseAnalytics.Param.ORIGIN, "Lin/swiggy/android/tejas/feature/google/directionscache/api/a;", "getOrigin", "()Lin/swiggy/android/tejas/feature/google/directionscache/api/a;", FirebaseAnalytics.Param.DESTINATION, "getDestination", "", "wayPoints", "Ljava/util/List;", "getWayPoints", "()Ljava/util/List;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    @SerializedName("clientId")
    @NotNull
    private final String clientId = "Swiggy-Android";

    @SerializedName(FirebaseAnalytics.Param.DESTINATION)
    @NotNull
    private final a destination;

    @SerializedName(FirebaseAnalytics.Param.ORIGIN)
    @NotNull
    private final a origin;

    @SerializedName("wayPoints")
    @NotNull
    private final List<a> wayPoints;

    public c(a aVar, a aVar2, ArrayList arrayList) {
        this.origin = aVar;
        this.destination = aVar2;
        this.wayPoints = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.clientId, cVar.clientId) && Intrinsics.e(this.origin, cVar.origin) && Intrinsics.e(this.destination, cVar.destination) && Intrinsics.e(this.wayPoints, cVar.wayPoints);
    }

    public final int hashCode() {
        return this.wayPoints.hashCode() + ((this.destination.hashCode() + ((this.origin.hashCode() + (this.clientId.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "SwiggyDirectionsRequest(clientId=" + this.clientId + ", origin=" + this.origin + ", destination=" + this.destination + ", wayPoints=" + this.wayPoints + ")";
    }
}
