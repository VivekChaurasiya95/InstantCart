package in.swiggy.android.splashrevamped.viewmodel;

import in.swiggy.android.splashcommon.models.f;
import in.swiggy.android.splashrevamped.SplashInstrumentationEvent;
import in.swiggy.android.splashrevamped.b;
import in.swiggy.koordinates.compass.core.dataModels.j;
import in.swiggy.koordinates.compass.core.dataModels.n;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.splashrevamped.viewmodel.LocationSplashRevampedControllerViewModel$dismissSplash$1", f = "LocationSplashRevampedControllerViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LocationSplashRevampedControllerViewModel$dismissSplash$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f64661a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationSplashRevampedControllerViewModel$dismissSplash$1(a aVar, d dVar) {
        super(2, dVar);
        this.f64661a = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new LocationSplashRevampedControllerViewModel$dismissSplash$1(this.f64661a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LocationSplashRevampedControllerViewModel$dismissSplash$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        a aVar = this.f64661a;
        aVar.z.setValue(new in.swiggy.android.commons.utils.l(new f(false)));
        b bVar = aVar.J;
        bVar.b(SplashInstrumentationEvent.MiddleToEndState, p0.c());
        bVar.b(SplashInstrumentationEvent.OverallTime, p0.g(new Pair("last_state", "last_state_end"), new Pair("reverse_geocoding_optimisation", String.valueOf(((in.swiggy.android.swiggylocation.reverseGeocode.a) aVar.E.get()).g())), new Pair("is_location_source_gps", String.valueOf(((j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) aVar.F.get())).f85010f.getValue()).b instanceof n))));
        aVar.k4();
        return Unit.f87273a;
    }
}
