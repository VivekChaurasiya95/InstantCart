package in.swiggy.android.food.pageviewmodels;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.food.pageviewmodels.FoodDiscoveryFragmentViewModel$onMakeApiCompletion$$inlined$ioScope$1", f = "FoodDiscoveryFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class FoodDiscoveryFragmentViewModel$onMakeApiCompletion$$inlined$ioScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f50884a;
    public final /* synthetic */ y b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoodDiscoveryFragmentViewModel$onMakeApiCompletion$$inlined$ioScope$1(y yVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = yVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        FoodDiscoveryFragmentViewModel$onMakeApiCompletion$$inlined$ioScope$1 foodDiscoveryFragmentViewModel$onMakeApiCompletion$$inlined$ioScope$1 = new FoodDiscoveryFragmentViewModel$onMakeApiCompletion$$inlined$ioScope$1(this.b, dVar);
        foodDiscoveryFragmentViewModel$onMakeApiCompletion$$inlined$ioScope$1.f50884a = obj;
        return foodDiscoveryFragmentViewModel$onMakeApiCompletion$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FoodDiscoveryFragmentViewModel$onMakeApiCompletion$$inlined$ioScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        in.swiggy.android.tejas.feature.discovery.food.d dVar = this.b.o2;
        if (dVar != null) {
            dVar.b(false);
            return Unit.f87273a;
        }
        Intrinsics.l("foodDiscoveryStoreManager");
        throw null;
    }
}
