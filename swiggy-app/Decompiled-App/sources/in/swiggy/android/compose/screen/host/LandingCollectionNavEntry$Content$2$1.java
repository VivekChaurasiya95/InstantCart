package in.swiggy.android.compose.screen.host;

import in.swiggy.android.dls.theme.ThemeColorMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.LandingCollectionNavEntry$Content$2$1", f = "LandingCollectionNavEntry.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LandingCollectionNavEntry$Content$2$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j1 f34023a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandingCollectionNavEntry$Content$2$1(j1 j1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f34023a = j1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new LandingCollectionNavEntry$Content$2$1(this.f34023a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LandingCollectionNavEntry$Content$2$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        j1 j1Var = this.f34023a;
        in.swiggy.android.compose.mrocart.x xVar = j1Var.F;
        ThemeColorMode themeColorMode = j1Var.n.f35043m;
        xVar.getClass();
        themeColorMode.getClass();
        if (xVar.s != themeColorMode) {
            xVar.s = themeColorMode;
            kotlinx.coroutines.flow.q0 q0Var = xVar.f33827l;
            q0Var.l(null, in.swiggy.android.compose.mrocart.t.a((in.swiggy.android.compose.mrocart.t) q0Var.getValue(), false, null, null, false, false, themeColorMode, themeColorMode != ThemeColorMode.Light, 31));
            if (!xVar.q) {
                xVar.m(xVar.y, false);
            }
        }
        return Unit.f87273a;
    }
}
