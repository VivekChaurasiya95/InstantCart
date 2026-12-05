package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.LandingCollectionContextualTriggerCoordinator$onDismiss$1", f = "LandingCollectionContextualTriggerCoordinator.kt", l = {125}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LandingCollectionContextualTriggerCoordinator$onDismiss$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33977a;
    public final /* synthetic */ androidx.profileinstaller.a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandingCollectionContextualTriggerCoordinator$onDismiss$1(androidx.profileinstaller.a aVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new LandingCollectionContextualTriggerCoordinator$onDismiss$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LandingCollectionContextualTriggerCoordinator$onDismiss$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f33977a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f33977a = 1;
            if (kotlinx.coroutines.n.l(400L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        androidx.profileinstaller.a aVar = this.b;
        if (((s5) ((kotlinx.coroutines.flow.q0) aVar.f11314g).getValue()).b == LandingCollectionContextualTriggerPresentation.Dismissing) {
            kotlinx.coroutines.flow.q0 q0Var = (kotlinx.coroutines.flow.q0) aVar.f11314g;
            s5 s5Var = new s5();
            q0Var.getClass();
            q0Var.l(null, s5Var);
        }
        return Unit.f87273a;
    }
}
