package in.swiggy.android.track.v4.service.extension.maps;

import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import in.swiggy.android.track.v4.service.s;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67252a;
    public final /* synthetic */ s b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.maps.model.g f67253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LatLngBounds f67254d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f67255e;

    public /* synthetic */ f(s sVar, com.google.android.gms.maps.model.g gVar, Object obj, LatLngBounds latLngBounds, int i2) {
        this.f67252a = i2;
        this.b = sVar;
        this.f67253c = gVar;
        this.f67255e = obj;
        this.f67254d = latLngBounds;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f67252a;
        LatLngBounds latLngBounds = this.f67254d;
        Object obj = this.f67255e;
        com.google.android.gms.maps.model.g gVar = this.f67253c;
        switch (i2) {
            case 0:
                LatLng latLng = (LatLng) obj;
                s sVar = this.b;
                com.google.android.gms.maps.model.e eVar = sVar.o;
                TrackMapServicePathPolylineExtensionKt$createPolyLines$1$1$1$1 trackMapServicePathPolylineExtensionKt$createPolyLines$1$1$1$1 = new TrackMapServicePathPolylineExtensionKt$createPolyLines$1$1$1$1(4, sVar, g.class, "animateRiderMarker", "animateRiderMarker(Lin/swiggy/android/track/v4/service/TrackMapHandlerService;Lcom/google/android/gms/maps/model/Marker;Lcom/google/android/gms/maps/model/Polyline;Lcom/google/android/gms/maps/model/LatLng;Lcom/google/android/gms/maps/model/LatLngBounds;)V", 1);
                if (eVar != null) {
                    trackMapServicePathPolylineExtensionKt$createPolyLines$1$1$1$1.invoke(eVar, gVar, latLng, latLngBounds);
                }
                break;
            default:
                in.swiggy.koordinates.compass.directions.data.a aVar = (in.swiggy.koordinates.compass.directions.data.a) obj;
                s sVar2 = this.b;
                com.google.android.gms.maps.model.e eVar2 = sVar2.o;
                if (eVar2 != null) {
                    in.swiggy.android.track.utils.b bVar = in.swiggy.android.track.utils.b.f66413a;
                    g.a(sVar2, eVar2, gVar, in.swiggy.android.track.utils.b.g(aVar.b), latLngBounds);
                }
                break;
        }
        return Unit.f87273a;
    }
}
