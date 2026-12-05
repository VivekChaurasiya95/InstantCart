package in.swiggy.android.widget.grid.open.item.v4.compose.factory;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.grid.open.item.v4.compose.factory.OpenItemV4SectionStateCoordinator$startCollecting$2", f = "OpenItemV4SectionStateCoordinator.kt", l = {50}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class OpenItemV4SectionStateCoordinator$startCollecting$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f72491a;
    public final /* synthetic */ androidx.camera.view.c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenItemV4SectionStateCoordinator$startCollecting$2(androidx.camera.view.c cVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new OpenItemV4SectionStateCoordinator$startCollecting$2(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OpenItemV4SectionStateCoordinator$startCollecting$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f72491a;
        int i3 = 1;
        if (i2 == 0) {
            kotlin.l.b(obj);
            androidx.camera.view.c cVar = this.b;
            q0 q0VarH = ((in.swiggy.android.imCart.y) cVar.b).h();
            d0 d0Var = new d0(cVar, i3);
            this.f72491a = 1;
            Object objCollect = q0VarH.collect(new kotlinx.coroutines.flow.p(new Ref$IntRef(), d0Var, 2), this);
            if (objCollect != CoroutineSingletons.COROUTINE_SUSPENDED) {
                objCollect = Unit.f87273a;
            }
            if (objCollect == coroutineSingletons) {
                return coroutineSingletons;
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
