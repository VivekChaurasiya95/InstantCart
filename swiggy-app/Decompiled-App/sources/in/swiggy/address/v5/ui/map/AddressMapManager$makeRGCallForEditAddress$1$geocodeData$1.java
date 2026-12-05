package in.swiggy.address.v5.ui.map;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.v5.ui.map.AddressMapManager$makeRGCallForEditAddress$1$geocodeData$1", f = "AddressMapManager.kt", l = {385}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "", "Lin/swiggy/android/compass/reverseGeocode/p;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
final class AddressMapManager$makeRGCallForEditAddress$1$geocodeData$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super List<? extends in.swiggy.android.compass.reverseGeocode.p>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29095a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.core.e f29096c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddressMapManager$makeRGCallForEditAddress$1$geocodeData$1(b bVar, in.swiggy.koordinates.core.e eVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f29096c = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AddressMapManager$makeRGCallForEditAddress$1$geocodeData$1(this.b, this.f29096c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AddressMapManager$makeRGCallForEditAddress$1$geocodeData$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f29095a;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        in.swiggy.android.compass.reverseGeocode.q qVar = this.b.f29142c;
        String strG = androidx.compose.ui.unit.a.g();
        this.f29095a = 1;
        Object objA = qVar.a(this.f29096c, strG, this);
        return objA == coroutineSingletons ? coroutineSingletons : objA;
    }
}
