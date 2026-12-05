package in.swiggy.android.feature.address;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.l;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.address.MapGpsLocationHandler$pickCurrentLocation$2", f = "MapGpsLocationHandler.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/swiggylocation/location/LocationEvent;", "", "it", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
final class MapGpsLocationHandler$pickCurrentLocation$2 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Throwable f47620a;
    public final /* synthetic */ d b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapGpsLocationHandler$pickCurrentLocation$2(d dVar, kotlin.coroutines.d dVar2) {
        super(3, dVar2);
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MapGpsLocationHandler$pickCurrentLocation$2 mapGpsLocationHandler$pickCurrentLocation$2 = new MapGpsLocationHandler$pickCurrentLocation$2(this.b, (kotlin.coroutines.d) obj3);
        mapGpsLocationHandler$pickCurrentLocation$2.f47620a = (Throwable) obj2;
        return mapGpsLocationHandler$pickCurrentLocation$2.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Throwable th = this.f47620a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        this.b.f47630d = th;
        return Unit.f87273a;
    }
}
