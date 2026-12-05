package in.swiggy.android.dash.tracking.map;

import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41320a;
    public final /* synthetic */ MapViewModel b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LatLng f41321c;

    public /* synthetic */ b(MapViewModel mapViewModel, LatLng latLng, int i2) {
        this.f41320a = i2;
        this.b = mapViewModel;
        this.f41321c = latLng;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f41320a;
        LatLng latLng = this.f41321c;
        MapViewModel mapViewModel = this.b;
        switch (i2) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                mapViewModel.f41300f.f41336l.clear();
                mapViewModel.f41300f.f41336l.addAll(arrayList);
                arrayList.getClass();
                ArrayList arrayList2 = (ArrayList) CollectionsKt.firstOrNull(arrayList);
                if (arrayList2 != null) {
                    mapViewModel.d(latLng, arrayList2);
                }
                break;
            default:
                mapViewModel.i(latLng);
                break;
        }
        return Unit.f87273a;
    }
}
