package in.swiggy.android.nux.loginsignup.ui.locationpermissionhandling;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.discovery.pageskeleton.request.SkeletonTrigger;
import in.swiggy.android.widget.rxcards.viewmodels.rig.o;
import in.swiggy.koordinates.addressDefaulting.models.f;
import in.swiggy.koordinates.addressDefaulting.models.g;
import in.swiggy.koordinates.addressDefaulting.models.h;
import in.swiggy.koordinates.addressDefaulting.models.i;
import in.swiggy.koordinates.compass.core.b;
import in.swiggy.koordinates.core.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.nux.loginsignup.ui.locationpermissionhandling.LocationPermissionHandlerImpl$setCurrentLocation$3", f = "LocationPermissionHandlerImpl.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LocationPermissionHandlerImpl$setCurrentLocation$3 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f60830a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f60831c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationPermissionHandlerImpl$setCurrentLocation$3(i iVar, a aVar, e eVar, d dVar) {
        super(2, dVar);
        this.f60830a = iVar;
        this.b = aVar;
        this.f60831c = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new LocationPermissionHandlerImpl$setCurrentLocation$3(this.f60830a, this.b, this.f60831c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LocationPermissionHandlerImpl$setCurrentLocation$3) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        e eVar;
        a aVar = this.b;
        b bVar = aVar.f60834d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        in.swiggy.koordinates.addressDefaulting.models.c cVar = in.swiggy.koordinates.addressDefaulting.models.c.f84787a;
        i iVar = this.f60830a;
        if (Intrinsics.e(iVar, cVar) || (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.d) || (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.e)) {
            p.c(aVar.p);
            aVar.c(false);
        } else if (iVar instanceof f) {
            in.swiggy.koordinates.core.a aVar2 = ((f) iVar).f84790a;
            ((in.swiggy.koordinates.compass.impl.c) bVar).g(aVar2.b, aVar2.f85041a);
        } else if (iVar instanceof g) {
            in.swiggy.koordinates.core.a aVar3 = ((g) iVar).f84792a;
            ((in.swiggy.koordinates.compass.impl.c) bVar).g(aVar3.b, aVar3.f85041a);
        } else if (iVar instanceof h) {
            ((in.swiggy.koordinates.compass.impl.c) bVar).e();
        }
        if ((aVar.f60835e.getString("deferred_deeplink", null) == null && aVar.f60837g.s() == null) || (eVar = this.f60831c) == null) {
            aVar.n.invoke();
            return Unit.f87273a;
        }
        p.c(aVar.p);
        aVar.p = kotlinx.coroutines.flow.i.o(new q(((in.swiggy.android.discovery.pageskeleton.request.f) aVar.f60838h).c(new in.swiggy.android.discovery.pageskeleton.request.c(eVar, SkeletonTrigger.NUX_LOCATION, "nux_location_screen", null), new in.swiggy.android.discovery.fragment.c(3)), new LocationPermissionHandlerImpl$callPageSkeletonApi$1(aVar, null), 3), aVar.f60832a);
        in.swiggy.koordinates.compass.core.dataModels.a aVar4 = (in.swiggy.koordinates.compass.core.dataModels.a) ((in.swiggy.koordinates.compass.impl.c) bVar).f85012h.getValue();
        o.c0(aVar4 != null ? aVar4.f84847a : new e(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
        o.c0(eVar);
        Intrinsics.l("mSwiggyEventHandler");
        throw null;
    }
}
