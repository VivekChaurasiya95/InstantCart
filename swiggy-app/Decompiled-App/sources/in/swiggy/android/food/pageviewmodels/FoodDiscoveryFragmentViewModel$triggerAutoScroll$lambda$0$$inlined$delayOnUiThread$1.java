package in.swiggy.android.food.pageviewmodels;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.food.pageviewmodels.FoodDiscoveryFragmentViewModel$triggerAutoScroll$lambda$0$$inlined$delayOnUiThread$1", f = "FoodDiscoveryFragmentViewModel.kt", l = {138}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class FoodDiscoveryFragmentViewModel$triggerAutoScroll$lambda$0$$inlined$delayOnUiThread$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f50914a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f50915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f50916d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f50917e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoodDiscoveryFragmentViewModel$triggerAutoScroll$lambda$0$$inlined$delayOnUiThread$1(long j2, kotlin.coroutines.d dVar, y yVar, int i2) {
        super(2, dVar);
        this.f50915c = j2;
        this.f50916d = yVar;
        this.f50917e = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        FoodDiscoveryFragmentViewModel$triggerAutoScroll$lambda$0$$inlined$delayOnUiThread$1 foodDiscoveryFragmentViewModel$triggerAutoScroll$lambda$0$$inlined$delayOnUiThread$1 = new FoodDiscoveryFragmentViewModel$triggerAutoScroll$lambda$0$$inlined$delayOnUiThread$1(this.f50915c, dVar, this.f50916d, this.f50917e);
        foodDiscoveryFragmentViewModel$triggerAutoScroll$lambda$0$$inlined$delayOnUiThread$1.b = obj;
        return foodDiscoveryFragmentViewModel$triggerAutoScroll$lambda$0$$inlined$delayOnUiThread$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FoodDiscoveryFragmentViewModel$triggerAutoScroll$lambda$0$$inlined$delayOnUiThread$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f50914a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.b = d0Var;
            this.f50914a = 1;
            if (kotlinx.coroutines.n.l(this.f50915c, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        this.f50916d.n4.f(this.f50917e);
        return Unit.f87273a;
    }
}
