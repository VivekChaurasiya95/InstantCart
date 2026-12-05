package in.swiggy.android.splashcommon.viewmodels.location.base;

import androidx.lifecycle.ViewModelKt;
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
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.splashcommon.viewmodels.location.base.BaseLocationSplashViewModel$getGpsLocationDetails$1$apiDeferred$1", f = "BaseLocationSplashViewModel.kt", l = {182, 184}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/koordinates/core/c;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/koordinates/core/c;"}, k = 3, mv = {2, 2, 0})
final class BaseLocationSplashViewModel$getGpsLocationDetails$1$apiDeferred$1 extends SuspendLambda implements Function2<d0, d<? super in.swiggy.koordinates.core.c>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f64587a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LatLng f64588c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLocationSplashViewModel$getGpsLocationDetails$1$apiDeferred$1(b bVar, LatLng latLng, d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f64588c = latLng;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new BaseLocationSplashViewModel$getGpsLocationDetails$1$apiDeferred$1(this.b, this.f64588c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BaseLocationSplashViewModel$getGpsLocationDetails$1$apiDeferred$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0040, code lost:
    
        if (r7 == r2) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0052, code lost:
    
        if (r7 == r2) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        b bVar = this.b;
        dagger.a aVar = bVar.f64593d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f64587a;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
                return (in.swiggy.koordinates.core.c) obj;
            }
            if (i2 == 2) {
                l.b(obj);
                return (in.swiggy.koordinates.core.c) obj;
            }
            e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        boolean zG = ((in.swiggy.android.swiggylocation.reverseGeocode.a) aVar.get()).g();
        LatLng latLng = this.f64588c;
        if (zG) {
            in.swiggy.android.swiggylocation.reverseGeocode.a aVar2 = (in.swiggy.android.swiggylocation.reverseGeocode.a) aVar.get();
            d0 viewModelScope = ViewModelKt.getViewModelScope(bVar);
            this.f64587a = 1;
            obj = aVar2.f(latLng, viewModelScope, this);
        } else {
            in.swiggy.android.swiggylocation.reverseGeocode.a aVar3 = (in.swiggy.android.swiggylocation.reverseGeocode.a) aVar.get();
            this.f64587a = 2;
            obj = aVar3.e(latLng, this);
        }
        return coroutineSingletons;
    }
}
