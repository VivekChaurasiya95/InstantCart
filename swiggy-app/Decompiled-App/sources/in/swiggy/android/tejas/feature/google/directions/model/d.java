package in.swiggy.android.tejas.feature.google.directions.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/feature/google/directions/model/d;", "", "", "routeId", "Ljava/lang/String;", "getRouteId", "()Ljava/lang/String;", "Lin/swiggy/android/tejas/feature/google/directions/model/b;", "directionPolyline", "Lin/swiggy/android/tejas/feature/google/directions/model/b;", "a", "()Lin/swiggy/android/tejas/feature/google/directions/model/b;", "setDirectionPolyline", "(Lin/swiggy/android/tejas/feature/google/directions/model/b;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d {

    @SerializedName("routeId")
    private final String routeId = null;

    @SerializedName("overview_polyline")
    private b directionPolyline = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final b getDirectionPolyline() {
        return this.directionPolyline;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.routeId, dVar.routeId) && Intrinsics.e(this.directionPolyline, dVar.directionPolyline);
    }

    public final int hashCode() {
        String str = this.routeId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        b bVar = this.directionPolyline;
        return iHashCode + (bVar != null ? bVar.hashCode() : 0);
    }

    public final String toString() {
        return "SwiggyDirection(routeId=" + this.routeId + ", directionPolyline=" + this.directionPolyline + ")";
    }
}
