package in.swiggy.android.splashcommon.viewmodels.location.base;

import com.google.android.gms.maps.model.LatLng;
import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.splashcommon.viewmodels.location.base.BaseLocationSplashViewModel$getGpsLocationDetails$1$localDeferred$1", f = "BaseLocationSplashViewModel.kt", l = {178}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/splashcommon/usecase/c;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/splashcommon/usecase/c;"}, k = 3, mv = {2, 2, 0})
final class BaseLocationSplashViewModel$getGpsLocationDetails$1$localDeferred$1 extends SuspendLambda implements Function2<d0, d<? super in.swiggy.android.splashcommon.usecase.c>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f64589a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LatLng f64590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ double f64591d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLocationSplashViewModel$getGpsLocationDetails$1$localDeferred$1(b bVar, LatLng latLng, double d2, d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f64590c = latLng;
        this.f64591d = d2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new BaseLocationSplashViewModel$getGpsLocationDetails$1$localDeferred$1(this.b, this.f64590c, this.f64591d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BaseLocationSplashViewModel$getGpsLocationDetails$1$localDeferred$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f64589a;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
                return obj;
            }
            e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        in.swiggy.android.splashcommon.usecase.b bVar = (in.swiggy.android.splashcommon.usecase.b) this.b.C.getF87262a();
        this.f64589a = 1;
        Object objC = bVar.c(this.f64590c, this.f64591d, this);
        return objC == coroutineSingletons ? coroutineSingletons : objC;
    }
}
