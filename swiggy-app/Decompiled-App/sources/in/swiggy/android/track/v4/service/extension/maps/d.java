package in.swiggy.android.track.v4.service.extension.maps;

import androidx.lifecycle.LifecycleOwnerKt;
import com.google.android.gms.maps.model.LatLngBounds;
import in.swiggy.android.track.v4.service.s;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67245a;
    public final /* synthetic */ s b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f67246c;

    public /* synthetic */ d(s sVar, Object obj, int i2) {
        this.f67245a = i2;
        this.b = sVar;
        this.f67246c = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f67245a;
        Object obj = this.f67246c;
        s sVar = this.b;
        switch (i2) {
            case 0:
                n.w(LifecycleOwnerKt.getLifecycleScope(sVar.f67289d), null, null, new TrackMapServicePathPolylineExtensionKt$processDirectionsSuccessResponse$1$1((in.swiggy.koordinates.compass.directions.data.a) obj, sVar, null), 3);
                break;
            case 1:
                g.b(sVar, (LatLngBounds) obj, true, 800, 8);
                break;
            default:
                com.google.android.gms.maps.model.g gVar = (com.google.android.gms.maps.model.g) obj;
                ArrayList arrayList = sVar.K;
                if (arrayList.size() > 0) {
                    arrayList.remove(0);
                    List listA = gVar.a();
                    listA.getClass();
                    arrayList.add(0, (ArrayList) listA);
                }
                break;
        }
        return Unit.f87273a;
    }
}
