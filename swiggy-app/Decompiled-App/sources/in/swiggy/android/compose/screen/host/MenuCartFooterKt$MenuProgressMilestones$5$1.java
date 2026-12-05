package in.swiggy.android.compose.screen.host;

import com.newrelic.agent.android.analytics.AnalyticsEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuCartFooterKt$MenuProgressMilestones$5$1", f = "MenuCartFooter.kt", l = {1173, 1184}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuCartFooterKt$MenuProgressMilestones$5$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34190a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q9 f34191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f34192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f34193e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f34194f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f34195g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuCartFooterKt$MenuProgressMilestones$5$1(boolean z, q9 q9Var, int i2, boolean z2, int i3, androidx.compose.runtime.h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = z;
        this.f34191c = q9Var;
        this.f34192d = i2;
        this.f34193e = z2;
        this.f34194f = i3;
        this.f34195g = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuCartFooterKt$MenuProgressMilestones$5$1(this.b, this.f34191c, this.f34192d, this.f34193e, this.f34194f, this.f34195g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuCartFooterKt$MenuProgressMilestones$5$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0035, code lost:
    
        if (kotlinx.coroutines.n.l(r1, r6) == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0059, code lost:
    
        if (kotlinx.coroutines.n.l(r4, r6) == r0) goto L24;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f34190a;
        androidx.compose.runtime.h1 h1Var = this.f34195g;
        if (i2 == 0) {
            kotlin.l.b(obj);
            boolean z = this.b;
            if (z && this.f34191c.f35475m) {
                long j2 = this.f34192d + 500;
                this.f34190a = 1;
            } else if (z) {
                androidx.compose.animation.core.x xVar = e9.f34866a;
                h1Var.setValue(Boolean.TRUE);
            } else if (this.f34193e) {
                long j3 = this.f34194f + AnalyticsEvent.EVENT_TYPE_LIMIT;
                this.f34190a = 2;
            } else {
                androidx.compose.animation.core.x xVar2 = e9.f34866a;
                h1Var.setValue(Boolean.FALSE);
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
            androidx.compose.animation.core.x xVar3 = e9.f34866a;
            h1Var.setValue(Boolean.TRUE);
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
            androidx.compose.animation.core.x xVar4 = e9.f34866a;
            h1Var.setValue(Boolean.FALSE);
        }
        return Unit.f87273a;
    }
}
