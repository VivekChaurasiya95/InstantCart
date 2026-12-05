package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuCrossSellFxKt$MenuCrossSellEnterExitAnimation$1$1", f = "MenuCrossSellFx.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuCrossSellFxKt$MenuCrossSellEnterExitAnimation$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.n0 f34411a;
    public final /* synthetic */ androidx.compose.runtime.h1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuCrossSellFxKt$MenuCrossSellEnterExitAnimation$1$1(androidx.compose.animation.core.n0 n0Var, androidx.compose.runtime.h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f34411a = n0Var;
        this.b = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuCrossSellFxKt$MenuCrossSellEnterExitAnimation$1$1(this.f34411a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuCrossSellFxKt$MenuCrossSellEnterExitAnimation$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        androidx.compose.animation.core.n0 n0Var = this.f34411a;
        if (n0Var.w() && ((Boolean) ((androidx.compose.runtime.w2) n0Var.f2599c).getValue()).booleanValue()) {
            this.b.setValue(Boolean.TRUE);
        }
        return Unit.f87273a;
    }
}
