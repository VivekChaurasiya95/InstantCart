package in.swiggy.android.compose.search.result.overlays;

import androidx.compose.animation.core.w1;
import androidx.compose.runtime.h1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.result.overlays.SearchContextualTriggerKt$SearchContextualTrigger$2$1", f = "SearchContextualTrigger.kt", l = {118}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchContextualTriggerKt$SearchContextualTrigger$2$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36961a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TriggerPresentation f36962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f36963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f36964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f36965f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f36966g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchContextualTriggerKt$SearchContextualTrigger$2$1(boolean z, TriggerPresentation triggerPresentation, s0 s0Var, h1 h1Var, androidx.compose.animation.core.b bVar, boolean z2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = z;
        this.f36962c = triggerPresentation;
        this.f36963d = s0Var;
        this.f36964e = h1Var;
        this.f36965f = bVar;
        this.f36966g = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchContextualTriggerKt$SearchContextualTrigger$2$1(this.b, this.f36962c, this.f36963d, this.f36964e, this.f36965f, this.f36966g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchContextualTriggerKt$SearchContextualTrigger$2$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        androidx.compose.animation.core.w wVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f36961a;
        h1 h1Var = this.f36964e;
        if (i2 == 0) {
            kotlin.l.b(obj);
            boolean z = this.b;
            TriggerPresentation triggerPresentation = this.f36962c;
            boolean z2 = (z || (triggerPresentation == TriggerPresentation.Hidden && this.f36963d == null)) ? false : true;
            ((Function1) h1Var.getValue()).invoke(Boolean.valueOf(z2));
            if (z2) {
                Float f2 = new Float(1.0f);
                TriggerPresentation triggerPresentation2 = TriggerPresentation.Expanded;
                int i3 = triggerPresentation == triggerPresentation2 ? 1200 : in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST;
                if (triggerPresentation == triggerPresentation2) {
                    wVar = d0.f37023a;
                } else {
                    wVar = this.f36966g ? d0.b : d0.f37024c;
                }
                w1 w1VarI = androidx.compose.animation.core.c.i(i3, 0, wVar, 2);
                this.f36961a = 1;
                if (androidx.compose.animation.core.b.c(this.f36965f, f2, w1VarI, null, null, this, 12) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        ((Function1) h1Var.getValue()).invoke(Boolean.FALSE);
        return Unit.f87273a;
    }
}
