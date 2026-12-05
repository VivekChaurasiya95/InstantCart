package in.swiggy.android.compose.screen.host;

import com.newrelic.agent.android.analytics.AnalyticsEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuCartFooterKt$MenuProgressMilestones$3$1", f = "MenuCartFooter.kt", l = {1133, 1138, 1140}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuCartFooterKt$MenuProgressMilestones$3$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34184a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q9 f34185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f34186d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f34187e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuCartFooterKt$MenuProgressMilestones$3$1(int i2, q9 q9Var, androidx.compose.animation.core.b bVar, float f2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = i2;
        this.f34185c = q9Var;
        this.f34186d = bVar;
        this.f34187e = f2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuCartFooterKt$MenuProgressMilestones$3$1(this.b, this.f34185c, this.f34186d, this.f34187e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuCartFooterKt$MenuProgressMilestones$3$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0044, code lost:
    
        if (r5.f(r13, r12) == r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0060, code lost:
    
        if (androidx.compose.animation.core.b.c(r5, r6, r7, null, null, r12, 12) == r0) goto L23;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f34184a;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.l.b(obj);
            } else {
                if (i2 != 2 && i2 != 3) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        int i3 = this.b;
        if (i3 > 0) {
            this.f34184a = 1;
            if (kotlinx.coroutines.n.l(i3, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        boolean z = this.f34185c.f35475m;
        float f2 = this.f34187e;
        androidx.compose.animation.core.b bVar = this.f34186d;
        if (z) {
            Float f3 = new Float(f2);
            this.f34184a = 2;
        } else {
            Float f4 = new Float(f2);
            androidx.compose.animation.core.w1 w1VarI = androidx.compose.animation.core.c.i(AnalyticsEvent.EVENT_TYPE_LIMIT, 0, e9.f34866a, 2);
            this.f34184a = 3;
        }
    }
}
