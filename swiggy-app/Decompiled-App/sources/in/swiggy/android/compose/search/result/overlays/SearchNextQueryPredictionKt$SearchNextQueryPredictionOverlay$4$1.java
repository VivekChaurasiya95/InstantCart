package in.swiggy.android.compose.search.result.overlays;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.w2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.result.overlays.SearchNextQueryPredictionKt$SearchNextQueryPredictionOverlay$4$1", f = "SearchNextQueryPrediction.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchNextQueryPredictionKt$SearchNextQueryPredictionOverlay$4$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.n0 f36985a;
    public final /* synthetic */ h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f36986c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchNextQueryPredictionKt$SearchNextQueryPredictionOverlay$4$1(androidx.compose.animation.core.n0 n0Var, h1 h1Var, h1 h1Var2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f36985a = n0Var;
        this.b = h1Var;
        this.f36986c = h1Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchNextQueryPredictionKt$SearchNextQueryPredictionOverlay$4$1(this.f36985a, this.b, this.f36986c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchNextQueryPredictionKt$SearchNextQueryPredictionOverlay$4$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        androidx.compose.animation.core.n0 n0Var = this.f36985a;
        h1 h1Var = n0Var.f2599c;
        if (n0Var.w() && ((Boolean) ((w2) h1Var).getValue()).booleanValue() == ((Boolean) ((w2) n0Var.f2600d).getValue()).booleanValue()) {
            (((Boolean) ((w2) h1Var).getValue()).booleanValue() ? (Function0) this.b.getValue() : (Function0) this.f36986c.getValue()).invoke();
        }
        return Unit.f87273a;
    }
}
