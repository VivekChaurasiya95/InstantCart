package in.swiggy.android.menu.header;

import com.google.android.gms.maps.model.LatLng;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menu.header.MenuHeaderDeliveryInfoViewModel$getGpsLocationDetails$1", f = "MenuHeaderDeliveryInfoViewModel.kt", l = {837}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuHeaderDeliveryInfoViewModel$getGpsLocationDetails$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55810a;
    public final /* synthetic */ t b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.core.e f55811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f55812d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuHeaderDeliveryInfoViewModel$getGpsLocationDetails$1(t tVar, in.swiggy.koordinates.core.e eVar, Function1 function1, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = tVar;
        this.f55811c = eVar;
        this.f55812d = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuHeaderDeliveryInfoViewModel$getGpsLocationDetails$1(this.b, this.f55811c, this.f55812d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuHeaderDeliveryInfoViewModel$getGpsLocationDetails$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f55810a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            in.swiggy.android.swiggylocation.reverseGeocode.a aVar = this.b.f2;
            if (aVar == null) {
                Intrinsics.l("reverseGeoCodeManager");
                throw null;
            }
            in.swiggy.koordinates.core.e eVar = this.f55811c;
            LatLng latLng = new LatLng(eVar.f85061a, eVar.b);
            this.f55810a = 1;
            obj = aVar.e(latLng, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        ((MenuHeaderDeliveryInfoViewModel$setLocationAnnotation$1) this.f55812d).invoke((in.swiggy.koordinates.core.c) obj);
        return Unit.f87273a;
    }
}
