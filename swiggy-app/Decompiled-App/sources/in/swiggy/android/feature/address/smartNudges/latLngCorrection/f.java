package in.swiggy.android.feature.address.smartNudges.latLngCorrection;

import com.google.android.gms.maps.model.LatLng;
import in.swiggy.android.tejas.feature.address.model.Address;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47705a;
    public final /* synthetic */ i b;

    public /* synthetic */ f(i iVar, int i2) {
        this.f47705a = i2;
        this.b = iVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.tejas.feature.recommends.c cVar;
        in.swiggy.android.tejas.feature.recommends.d geometry;
        int i2 = this.f47705a;
        i iVar = this.b;
        int i3 = 0;
        switch (i2) {
            case 0:
                in.swiggy.android.tejas.feature.recommends.i iVar2 = (in.swiggy.android.tejas.feature.recommends.i) obj;
                iVar2.getClass();
                Address address = iVar.f47719m;
                List places = iVar2.getPlaces();
                if (places != null && !places.isEmpty() && address != null) {
                    List places2 = iVar2.getPlaces();
                    in.swiggy.android.tejas.feature.recommends.e location = (places2 == null || (cVar = (in.swiggy.android.tejas.feature.recommends.c) places2.get(0)) == null || (geometry = cVar.getGeometry()) == null) ? null : geometry.getLocation();
                    Double dValueOf = location != null ? Double.valueOf(location.getLat()) : null;
                    Double dValueOf2 = location != null ? Double.valueOf(location.getLng()) : null;
                    if (dValueOf != null && dValueOf2 != null) {
                        LatLng latLng = new LatLng(dValueOf.doubleValue(), dValueOf2.doubleValue());
                        iVar.K3(latLng, false);
                        iVar.N3(iVar2, latLng, address, true);
                        iVar.f47716j.f47720a.f(false);
                    }
                }
                break;
            default:
                String str = (String) obj;
                str.getClass();
                iVar.f47716j.f47720a.f(true);
                io.ktor.client.plugins.api.c cVar2 = iVar.r;
                ((HashMap) cVar2.b).clear();
                cVar2.f85983c = null;
                cVar2.f85984d = null;
                ConsumerSingleObserver consumerSingleObserver = iVar.o;
                if (consumerSingleObserver != null) {
                    DisposableHelper.dispose(consumerSingleObserver);
                }
                io.reactivex.internal.operators.single.d dVar = new io.reactivex.internal.operators.single.d(iVar.f47712f.d(str).e(io.reactivex.schedulers.f.f86927c), io.reactivex.android.schedulers.b.a(), 0);
                final f fVar = new f(iVar, i3);
                ConsumerSingleObserver consumerSingleObserver2 = new ConsumerSingleObserver(new io.reactivex.functions.b() { // from class: in.swiggy.android.feature.address.smartNudges.latLngCorrection.g
                    @Override // io.reactivex.functions.b
                    public final void accept(Object obj2) {
                        this.f47706a.invoke(obj2);
                    }
                }, new in.swiggy.android.docamerapaybill.fragments.a(new in.swiggy.android.dosplitbill.presentation.ui.b(5), 3));
                dVar.c(consumerSingleObserver2);
                iVar.o = consumerSingleObserver2;
                break;
        }
        return Unit.f87273a;
    }
}
