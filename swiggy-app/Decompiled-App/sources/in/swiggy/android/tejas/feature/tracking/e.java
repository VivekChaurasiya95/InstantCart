package in.swiggy.android.tejas.feature.tracking;

import com.google.android.gms.maps.model.LatLng;
import in.swiggy.android.tejas.feature.order.model.network.DashLocation;
import in.swiggy.android.tejas.feature.timeline.model.IntermediateMarkerPoint;
import in.swiggy.android.tejas.feature.timeline.model.Location;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    public static final d Companion = new d(0);

    @NotNull
    public static final String DELAYED = "DELAYED";

    @NotNull
    public static final String EARLY = "EARLY";

    @NotNull
    public static final String ON_TIME = "ON_TIME";

    @NotNull
    private final in.swiggy.android.tejas.feature.tracking.transformers.a etaDetailTransformer;

    public e(in.swiggy.android.tejas.feature.tracking.transformers.a aVar) {
        this.etaDetailTransformer = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        LatLng latLng;
        Object obj2;
        List list;
        DashLocation location;
        Double latitude;
        DashLocation location2;
        Double longitude;
        in.swiggy.android.tejas.commons.api.models.a aVar = (in.swiggy.android.tejas.commons.api.models.a) obj;
        aVar.getClass();
        in.swiggy.android.tejas.feature.tracking.model.network.e eVar = (in.swiggy.android.tejas.feature.tracking.model.network.e) aVar.getData();
        if (eVar == null) {
            return null;
        }
        in.swiggy.android.tejas.feature.tracking.model.network.a deDetails = eVar.getDeDetails();
        if (deDetails == null || (location = deDetails.getLocation()) == null || (latitude = location.getLatitude()) == null) {
            latLng = null;
        } else {
            double dDoubleValue = latitude.doubleValue();
            in.swiggy.android.tejas.feature.tracking.model.network.a deDetails2 = eVar.getDeDetails();
            latLng = (deDetails2 == null || (location2 = deDetails2.getLocation()) == null || (longitude = location2.getLongitude()) == null) ? null : new LatLng(dDoubleValue, longitude.doubleValue());
        }
        in.swiggy.android.tejas.feature.tracking.model.network.a deDetails3 = eVar.getDeDetails();
        String name = deDetails3 != null ? deDetails3.getName() : null;
        in.swiggy.android.tejas.feature.tracking.model.network.a deDetails4 = eVar.getDeDetails();
        String imageUrl = deDetails4 != null ? deDetails4.getImageUrl() : null;
        Integer etaInMinutes = eVar.getEtaInMinutes();
        in.swiggy.android.tejas.feature.tracking.model.network.a deDetails5 = eVar.getDeDetails();
        String number = deDetails5 != null ? deDetails5.getNumber() : null;
        Boolean showRouteLines = eVar.getShowRouteLines();
        boolean zBooleanValue = showRouteLines != null ? showRouteLines.booleanValue() : true;
        List intermediatePoints = eVar.getIntermediatePoints();
        if (intermediatePoints != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : intermediatePoints) {
                IntermediateMarkerPoint intermediateMarkerPoint = (IntermediateMarkerPoint) obj3;
                Location location3 = intermediateMarkerPoint.getLocation();
                if ((location3 != null ? location3.getLatitude() : null) != null) {
                    Location location4 = intermediateMarkerPoint.getLocation();
                    if ((location4 != null ? location4.getLongitude() : null) != null) {
                        arrayList.add(obj3);
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
            for (Iterator it = arrayList.iterator(); it.hasNext(); it = it) {
                IntermediateMarkerPoint intermediateMarkerPoint2 = (IntermediateMarkerPoint) it.next();
                Location location5 = intermediateMarkerPoint2.getLocation();
                Double latitude2 = location5 != null ? location5.getLatitude() : null;
                latitude2.getClass();
                ArrayList arrayList3 = arrayList2;
                double dDoubleValue2 = latitude2.doubleValue();
                Location location6 = intermediateMarkerPoint2.getLocation();
                Double longitude2 = location6 != null ? location6.getLongitude() : null;
                longitude2.getClass();
                arrayList3.add(new in.swiggy.android.tejas.feature.tracking.model.consumable.b(new LatLng(dDoubleValue2, longitude2.doubleValue()), intermediateMarkerPoint2.getCallout()));
                arrayList2 = arrayList3;
            }
            obj2 = null;
            list = arrayList2;
        } else {
            obj2 = null;
            list = EmptyList.f87280a;
        }
        this.etaDetailTransformer.getClass();
        return latLng != null ? new in.swiggy.android.tejas.feature.tracking.model.consumable.c(latLng, name, imageUrl, etaInMinutes, number, list, zBooleanValue, in.swiggy.android.tejas.feature.tracking.transformers.a.a(eVar), eVar.getOrderDetails()) : obj2;
    }
}
