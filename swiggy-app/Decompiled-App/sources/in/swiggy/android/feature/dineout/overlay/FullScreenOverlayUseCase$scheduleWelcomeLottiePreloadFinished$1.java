package in.swiggy.android.feature.dineout.overlay;

import in.swiggy.android.discovery.pageviewmodels.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.dineout.overlay.FullScreenOverlayUseCase$scheduleWelcomeLottiePreloadFinished$1", f = "FullScreenOverlayUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FullScreenOverlayUseCase$scheduleWelcomeLottiePreloadFinished$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f48555a;
    public final /* synthetic */ boolean b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullScreenOverlayUseCase$scheduleWelcomeLottiePreloadFinished$1(c cVar, boolean z, d dVar) {
        super(2, dVar);
        this.f48555a = cVar;
        this.b = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new FullScreenOverlayUseCase$scheduleWelcomeLottiePreloadFinished$1(this.f48555a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FullScreenOverlayUseCase$scheduleWelcomeLottiePreloadFinished$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        c cVar = this.f48555a;
        q0 q0Var = cVar.f48581m;
        e eVar = cVar.t;
        if (eVar == null) {
            Boolean bool = Boolean.FALSE;
            q0Var.getClass();
            q0Var.l(null, bool);
        } else {
            cVar.t = null;
            Boolean bool2 = Boolean.FALSE;
            q0Var.getClass();
            q0Var.l(null, bool2);
            eVar.invoke(Boolean.valueOf(this.b));
        }
        return Unit.f87273a;
    }
}
