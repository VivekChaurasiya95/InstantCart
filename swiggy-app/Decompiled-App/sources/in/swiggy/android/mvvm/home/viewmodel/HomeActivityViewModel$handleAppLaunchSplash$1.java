package in.swiggy.android.mvvm.home.viewmodel;

import androidx.lifecycle.ViewModelKt;
import com.google.android.gms.maps.model.LatLng;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.viewmodel.HomeActivityViewModel$handleAppLaunchSplash$1", f = "HomeActivityViewModel.kt", l = {2254}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HomeActivityViewModel$handleAppLaunchSplash$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f57723a;
    public final /* synthetic */ in.swiggy.koordinates.compass.core.dataModels.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ w f57724c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivityViewModel$handleAppLaunchSplash$1(in.swiggy.koordinates.compass.core.dataModels.j jVar, w wVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = jVar;
        this.f57724c = wVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new HomeActivityViewModel$handleAppLaunchSplash$1(this.b, this.f57724c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivityViewModel$handleAppLaunchSplash$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f57723a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            in.swiggy.koordinates.compass.core.dataModels.j jVar = this.b;
            in.swiggy.koordinates.core.e eVar = jVar.f84864a;
            LatLng latLng = new LatLng(eVar.f85061a, eVar.b);
            w wVar = this.f57724c;
            dagger.a aVar = wVar.j5;
            if (aVar == null) {
                Intrinsics.l("reverseGeocodeManager");
                throw null;
            }
            if (((in.swiggy.android.swiggylocation.reverseGeocode.a) aVar.get()).g() && (jVar.b instanceof in.swiggy.koordinates.compass.core.dataModels.n)) {
                dagger.a aVar2 = wVar.j5;
                if (aVar2 == null) {
                    Intrinsics.l("reverseGeocodeManager");
                    throw null;
                }
                in.swiggy.android.swiggylocation.reverseGeocode.a aVar3 = (in.swiggy.android.swiggylocation.reverseGeocode.a) aVar2.get();
                kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(wVar);
                this.f57723a = 1;
                if (aVar3.f(latLng, viewModelScope, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
