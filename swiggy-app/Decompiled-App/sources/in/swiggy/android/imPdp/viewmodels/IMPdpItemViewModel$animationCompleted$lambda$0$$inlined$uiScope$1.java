package in.swiggy.android.imPdp.viewmodels;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imPdp.viewmodels.IMPdpItemViewModel$animationCompleted$lambda$0$$inlined$uiScope$1", f = "IMPdpItemViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class IMPdpItemViewModel$animationCompleted$lambda$0$$inlined$uiScope$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f52800a;
    public final /* synthetic */ u b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g0 f52801c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMPdpItemViewModel$animationCompleted$lambda$0$$inlined$uiScope$1(kotlin.coroutines.d dVar, u uVar, g0 g0Var) {
        super(2, dVar);
        this.b = uVar;
        this.f52801c = g0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        IMPdpItemViewModel$animationCompleted$lambda$0$$inlined$uiScope$1 iMPdpItemViewModel$animationCompleted$lambda$0$$inlined$uiScope$1 = new IMPdpItemViewModel$animationCompleted$lambda$0$$inlined$uiScope$1(dVar, this.b, this.f52801c);
        iMPdpItemViewModel$animationCompleted$lambda$0$$inlined$uiScope$1.f52800a = obj;
        return iMPdpItemViewModel$animationCompleted$lambda$0$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IMPdpItemViewModel$animationCompleted$lambda$0$$inlined$uiScope$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        g0 g0Var = this.f52801c;
        this.b.x4(g0Var.f52865a, g0Var.b);
        return Unit.f87273a;
    }
}
