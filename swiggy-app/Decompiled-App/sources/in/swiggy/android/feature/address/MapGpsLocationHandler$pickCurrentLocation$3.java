package in.swiggy.android.feature.address;

import androidx.work.impl.model.p;
import in.swiggy.android.swiggylocation.location.InvalidLocation;
import in.swiggy.android.swiggylocation.location.LocationData;
import in.swiggy.android.swiggylocation.location.LocationEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.address.MapGpsLocationHandler$pickCurrentLocation$3", f = "MapGpsLocationHandler.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lin/swiggy/android/swiggylocation/location/LocationEvent;"}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class MapGpsLocationHandler$pickCurrentLocation$3 extends SuspendLambda implements Function2<LocationEvent, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f47621a;
    public final /* synthetic */ d b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapGpsLocationHandler$pickCurrentLocation$3(d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        MapGpsLocationHandler$pickCurrentLocation$3 mapGpsLocationHandler$pickCurrentLocation$3 = new MapGpsLocationHandler$pickCurrentLocation$3(this.b, dVar);
        mapGpsLocationHandler$pickCurrentLocation$3.f47621a = obj;
        return mapGpsLocationHandler$pickCurrentLocation$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MapGpsLocationHandler$pickCurrentLocation$3) create((LocationEvent) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LocationEvent locationEvent = (LocationEvent) this.f47621a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        boolean z = locationEvent instanceof LocationData;
        d dVar = this.b;
        if (z) {
            dVar.f47629c = (LocationData) locationEvent;
        } else {
            if (!(locationEvent instanceof InvalidLocation)) {
                p.j();
                return null;
            }
            dVar.f47630d = locationEvent;
        }
        return Unit.f87273a;
    }
}
