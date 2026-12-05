package in.swiggy.android.compose.search.result.overlays;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.w2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.result.overlays.SearchContextualTriggerKt$rememberTriggerLottieAnimation$2$1", f = "SearchContextualTrigger.kt", l = {394}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchContextualTriggerKt$rememberTriggerLottieAnimation$2$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36967a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.lottie.compose.f f36968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f36969d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f36970e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchContextualTriggerKt$rememberTriggerLottieAnimation$2$1(boolean z, com.airbnb.lottie.compose.f fVar, h1 h1Var, h1 h1Var2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = z;
        this.f36968c = fVar;
        this.f36969d = h1Var;
        this.f36970e = h1Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchContextualTriggerKt$rememberTriggerLottieAnimation$2$1(this.b, this.f36968c, this.f36969d, this.f36970e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchContextualTriggerKt$rememberTriggerLottieAnimation$2$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f36967a;
        h1 h1Var = this.f36969d;
        if (i2 == 0) {
            kotlin.l.b(obj);
            androidx.compose.animation.core.s sVar = d0.f37023a;
            h1Var.setValue(Boolean.FALSE);
            if (this.b && ((Boolean) this.f36970e.getValue()).booleanValue()) {
                this.f36967a = 1;
                if (kotlinx.coroutines.n.l(5000L, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Unit.f87273a;
        }
        if (i2 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        if (((Boolean) ((w2) this.f36968c.f14238a).getValue()).booleanValue()) {
            androidx.compose.animation.core.s sVar2 = d0.f37023a;
            h1Var.setValue(Boolean.TRUE);
        }
        return Unit.f87273a;
    }
}
