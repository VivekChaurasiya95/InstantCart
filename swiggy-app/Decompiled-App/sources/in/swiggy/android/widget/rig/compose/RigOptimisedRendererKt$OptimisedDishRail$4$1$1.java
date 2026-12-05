package in.swiggy.android.widget.rig.compose;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.rig.compose.RigOptimisedRendererKt$OptimisedDishRail$4$1$1", f = "RigOptimisedRenderer.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/foundation/gestures/t0;", "Landroidx/compose/ui/geometry/b;", "it", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/t0;Landroidx/compose/ui/geometry/b;)V"}, k = 3, mv = {2, 2, 0})
final class RigOptimisedRendererKt$OptimisedDishRail$4$1$1 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.focus.j f77346a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RigOptimisedRendererKt$OptimisedDishRail$4$1$1(androidx.compose.ui.focus.j jVar, kotlin.coroutines.d dVar) {
        super(3, dVar);
        this.f77346a = jVar;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long j2 = ((androidx.compose.ui.geometry.b) obj2).f6991a;
        return new RigOptimisedRendererKt$OptimisedDishRail$4$1$1(this.f77346a, (kotlin.coroutines.d) obj3).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        ((androidx.compose.ui.focus.m) this.f77346a).c(false);
        return Unit.f87273a;
    }
}
