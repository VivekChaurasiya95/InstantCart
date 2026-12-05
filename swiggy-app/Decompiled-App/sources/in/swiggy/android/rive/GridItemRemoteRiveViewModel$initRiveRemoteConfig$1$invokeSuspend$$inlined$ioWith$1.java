package in.swiggy.android.rive;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.rive.GridItemRemoteRiveViewModel$initRiveRemoteConfig$1$invokeSuspend$$inlined$ioWith$1", f = "GridItemRemoteRiveViewModel.kt", l = {66}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lkotlinx/coroutines/d0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
public final class GridItemRemoteRiveViewModel$initRiveRemoteConfig$1$invokeSuspend$$inlined$ioWith$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super in.swiggy.android.tejas.feature.home.grid.service.data.a>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f62888a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f62889c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GridItemRemoteRiveViewModel$initRiveRemoteConfig$1$invokeSuspend$$inlined$ioWith$1(e eVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f62889c = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        GridItemRemoteRiveViewModel$initRiveRemoteConfig$1$invokeSuspend$$inlined$ioWith$1 gridItemRemoteRiveViewModel$initRiveRemoteConfig$1$invokeSuspend$$inlined$ioWith$1 = new GridItemRemoteRiveViewModel$initRiveRemoteConfig$1$invokeSuspend$$inlined$ioWith$1(this.f62889c, dVar);
        gridItemRemoteRiveViewModel$initRiveRemoteConfig$1$invokeSuspend$$inlined$ioWith$1.b = obj;
        return gridItemRemoteRiveViewModel$initRiveRemoteConfig$1$invokeSuspend$$inlined$ioWith$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GridItemRemoteRiveViewModel$initRiveRemoteConfig$1$invokeSuspend$$inlined$ioWith$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f62888a;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        e eVar = this.f62889c;
        dagger.a aVar = eVar.z;
        if (aVar == null) {
            Intrinsics.l("riveCacheService");
            throw null;
        }
        in.swiggy.android.tejas.feature.home.grid.service.a aVar2 = (in.swiggy.android.tejas.feature.home.grid.service.a) aVar.get();
        String str = eVar.H;
        this.b = null;
        this.f62888a = 1;
        Object objA = aVar2.a(str, this);
        return objA == coroutineSingletons ? coroutineSingletons : objA;
    }
}
