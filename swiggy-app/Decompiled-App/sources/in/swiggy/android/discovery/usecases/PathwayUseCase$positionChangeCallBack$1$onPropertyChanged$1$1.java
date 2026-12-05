package in.swiggy.android.discovery.usecases;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.usecases.PathwayUseCase$positionChangeCallBack$1$onPropertyChanged$1$1", f = "PathwayUseCase.kt", l = {234}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class PathwayUseCase$positionChangeCallBack$1$onPropertyChanged$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42750a;
    public final /* synthetic */ t1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PathwayUseCase$positionChangeCallBack$1$onPropertyChanged$1$1(t1 t1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = t1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new PathwayUseCase$positionChangeCallBack$1$onPropertyChanged$1$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PathwayUseCase$positionChangeCallBack$1$onPropertyChanged$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        t1 t1Var = this.b;
        in.swiggy.android.discovery.pageviewmodels.f0 f0Var = t1Var.o;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f42750a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f42750a = 1;
            if (kotlinx.coroutines.n.l(20L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        boolean zC = f0Var.c();
        Function2 function2 = t1Var.f42976m;
        if (zC) {
            function2.invoke(new Integer(0), new Integer(f0Var.n.b));
            f0Var.u = false;
        } else {
            function2.invoke(new Integer(0), new Integer(0));
        }
        return Unit.f87273a;
    }
}
