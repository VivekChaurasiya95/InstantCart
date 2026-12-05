package in.swiggy.android.widget.instamart.item.grid.viewModel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.instamart.item.grid.viewModel.BaseInstamartItemViewModel$cartUpdated$1", f = "BaseInstamartItemViewModel.kt", l = {690}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class BaseInstamartItemViewModel$cartUpdated$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f74136a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f74137c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseInstamartItemViewModel$cartUpdated$1(d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.f74137c = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        BaseInstamartItemViewModel$cartUpdated$1 baseInstamartItemViewModel$cartUpdated$1 = new BaseInstamartItemViewModel$cartUpdated$1(this.f74137c, dVar);
        baseInstamartItemViewModel$cartUpdated$1.b = obj;
        return baseInstamartItemViewModel$cartUpdated$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BaseInstamartItemViewModel$cartUpdated$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f74136a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.b = d0Var;
            this.f74136a = 1;
            if (kotlinx.coroutines.n.l(500L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        if (kotlinx.coroutines.n.u(d0Var)) {
            this.f74137c.n1(new in.swiggy.android.imCart.operations.d(false));
        }
        return Unit.f87273a;
    }
}
