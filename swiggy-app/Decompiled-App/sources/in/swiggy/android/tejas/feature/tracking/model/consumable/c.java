package in.swiggy.android.tejas.feature.tracking.model.consumable;

import androidx.camera.camera2.internal.l;
import com.google.android.gms.maps.model.LatLng;
import defpackage.w;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {
    private final Integer eta;
    private final a etaInfo;
    private final String imageUrl;

    @NotNull
    private final List<b> intermediateMarkerData;

    @NotNull
    private final LatLng location;
    private final String name;
    private final String number;
    private final in.swiggy.android.tejas.feature.tracking.model.network.b orderDetails;
    private final boolean showRouteLines;

    public c(LatLng latLng, String str, String str2, Integer num, String str3, List list, boolean z, a aVar, in.swiggy.android.tejas.feature.tracking.model.network.b bVar) {
        list.getClass();
        this.location = latLng;
        this.name = str;
        this.imageUrl = str2;
        this.eta = num;
        this.number = str3;
        this.intermediateMarkerData = list;
        this.showRouteLines = z;
        this.etaInfo = aVar;
        this.orderDetails = bVar;
    }

    public final Integer a() {
        return this.eta;
    }

    public final a b() {
        return this.etaInfo;
    }

    public final List c() {
        return this.intermediateMarkerData;
    }

    public final LatLng d() {
        return this.location;
    }

    public final boolean e() {
        return this.showRouteLines;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.location, cVar.location) && Intrinsics.e(this.name, cVar.name) && Intrinsics.e(this.imageUrl, cVar.imageUrl) && Intrinsics.e(this.eta, cVar.eta) && Intrinsics.e(this.number, cVar.number) && Intrinsics.e(this.intermediateMarkerData, cVar.intermediateMarkerData) && this.showRouteLines == cVar.showRouteLines && Intrinsics.e(this.etaInfo, cVar.etaInfo) && Intrinsics.e(this.orderDetails, cVar.orderDetails);
    }

    public final int hashCode() {
        int iHashCode = this.location.hashCode() * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.imageUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.eta;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.number;
        int iC = w.c(l.d((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.intermediateMarkerData), 31, this.showRouteLines);
        a aVar = this.etaInfo;
        int iHashCode5 = (iC + (aVar == null ? 0 : aVar.hashCode())) * 31;
        in.swiggy.android.tejas.feature.tracking.model.network.b bVar = this.orderDetails;
        return iHashCode5 + (bVar != null ? bVar.hashCode() : 0);
    }

    public final String toString() {
        LatLng latLng = this.location;
        String str = this.name;
        String str2 = this.imageUrl;
        Integer num = this.eta;
        String str3 = this.number;
        List<b> list = this.intermediateMarkerData;
        boolean z = this.showRouteLines;
        a aVar = this.etaInfo;
        in.swiggy.android.tejas.feature.tracking.model.network.b bVar = this.orderDetails;
        StringBuilder sb = new StringBuilder("TrackData(location=");
        sb.append(latLng);
        sb.append(", name=");
        sb.append(str);
        sb.append(", imageUrl=");
        androidx.activity.a.y(num, str2, ", eta=", ", number=", sb);
        androidx.activity.a.A(sb, str3, ", intermediateMarkerData=", list, ", showRouteLines=");
        sb.append(z);
        sb.append(", etaInfo=");
        sb.append(aVar);
        sb.append(", orderDetails=");
        sb.append(bVar);
        sb.append(")");
        return sb.toString();
    }
}
