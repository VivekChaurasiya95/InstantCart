package in.swiggy.address.v5.analytics;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g
public final class g {

    @NotNull
    public static final f Companion = new f();
    public static final Lazy[] o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f28947a;
    public final c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Double f28948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Double f28949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Double f28950e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Float f28951f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Double f28952g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Double f28953h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final GpsState f28954i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Boolean f28955j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f28956k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final k f28957l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Float f28958m;
    public final AddressFlowType n;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        o = new Lazy[]{null, null, null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.address.searchLocation.ui.addressComponent.e(4)), null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.address.searchLocation.ui.addressComponent.e(5))};
    }

    public /* synthetic */ g(int i2, c cVar, c cVar2, Double d2, Double d3, Double d4, Float f2, Double d5, Double d6, GpsState gpsState, Boolean bool, int i3, k kVar, Float f3, AddressFlowType addressFlowType) {
        if (16383 != (i2 & 16383)) {
            a2.b(i2, 16383, e.f28946a.getDescriptor());
            throw null;
        }
        this.f28947a = cVar;
        this.b = cVar2;
        this.f28948c = d2;
        this.f28949d = d3;
        this.f28950e = d4;
        this.f28951f = f2;
        this.f28952g = d5;
        this.f28953h = d6;
        this.f28954i = gpsState;
        this.f28955j = bool;
        this.f28956k = i3;
        this.f28957l = kVar;
        this.f28958m = f3;
        this.n = addressFlowType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f28947a, gVar.f28947a) && Intrinsics.e(this.b, gVar.b) && Intrinsics.e(this.f28948c, gVar.f28948c) && Intrinsics.e(this.f28949d, gVar.f28949d) && Intrinsics.e(this.f28950e, gVar.f28950e) && Intrinsics.e(this.f28951f, gVar.f28951f) && Intrinsics.e(this.f28952g, gVar.f28952g) && Intrinsics.e(this.f28953h, gVar.f28953h) && this.f28954i == gVar.f28954i && Intrinsics.e(this.f28955j, gVar.f28955j) && this.f28956k == gVar.f28956k && Intrinsics.e(this.f28957l, gVar.f28957l) && Intrinsics.e(this.f28958m, gVar.f28958m) && this.n == gVar.n;
    }

    public final int hashCode() {
        c cVar = this.f28947a;
        int iHashCode = (cVar == null ? 0 : cVar.hashCode()) * 31;
        c cVar2 = this.b;
        int iHashCode2 = (iHashCode + (cVar2 == null ? 0 : cVar2.hashCode())) * 31;
        Double d2 = this.f28948c;
        int iHashCode3 = (iHashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.f28949d;
        int iHashCode4 = (iHashCode3 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.f28950e;
        int iHashCode5 = (iHashCode4 + (d4 == null ? 0 : d4.hashCode())) * 31;
        Float f2 = this.f28951f;
        int iHashCode6 = (iHashCode5 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Double d5 = this.f28952g;
        int iHashCode7 = (iHashCode6 + (d5 == null ? 0 : d5.hashCode())) * 31;
        Double d6 = this.f28953h;
        int iHashCode8 = (iHashCode7 + (d6 == null ? 0 : d6.hashCode())) * 31;
        GpsState gpsState = this.f28954i;
        int iHashCode9 = (iHashCode8 + (gpsState == null ? 0 : gpsState.hashCode())) * 31;
        Boolean bool = this.f28955j;
        int iHashCode10 = (this.f28957l.hashCode() + androidx.camera.camera2.internal.l.b(this.f28956k, (iHashCode9 + (bool == null ? 0 : bool.hashCode())) * 31, 31)) * 31;
        Float f3 = this.f28958m;
        return this.n.hashCode() + ((iHashCode10 + (f3 != null ? f3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "AddressPinPageEventRequest(selectedAddress=" + this.f28947a + ", editingAddress=" + this.b + ", cxGpsLat=" + this.f28948c + ", cxGpsLng=" + this.f28949d + ", gpsAccuracy=" + this.f28950e + ", cxPinDistance=" + this.f28951f + ", pinLat=" + this.f28952g + ", pinLng=" + this.f28953h + ", gpsState=" + this.f28954i + ", originalPin=" + this.f28955j + ", pinMovementCounter=" + this.f28956k + ", poiContext=" + this.f28957l + ", zoomFactor=" + this.f28958m + ", addressFlowType=" + this.n + ")";
    }

    public g(c cVar, c cVar2, Double d2, Double d3, Double d4, Float f2, Double d5, Double d6, GpsState gpsState, Boolean bool, int i2, k kVar, Float f3, AddressFlowType addressFlowType) {
        addressFlowType.getClass();
        this.f28947a = cVar;
        this.b = cVar2;
        this.f28948c = d2;
        this.f28949d = d3;
        this.f28950e = d4;
        this.f28951f = f2;
        this.f28952g = d5;
        this.f28953h = d6;
        this.f28954i = gpsState;
        this.f28955j = bool;
        this.f28956k = i2;
        this.f28957l = kVar;
        this.f28958m = f3;
        this.n = addressFlowType;
    }
}
