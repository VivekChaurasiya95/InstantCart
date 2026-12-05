package in.swiggy.android.compose.screen.host;

import com.newrelic.agent.android.analytics.AnalyticsEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuCartFooterKt$MenuProgressMilestones$6$1", f = "MenuCartFooter.kt", l = {1203, 1215}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuCartFooterKt$MenuProgressMilestones$6$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34196a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q9 f34197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f34198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f34199e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f34200f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuCartFooterKt$MenuProgressMilestones$6$1(boolean z, q9 q9Var, boolean z2, int i2, androidx.compose.runtime.h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = z;
        this.f34197c = q9Var;
        this.f34198d = z2;
        this.f34199e = i2;
        this.f34200f = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuCartFooterKt$MenuProgressMilestones$6$1(this.b, this.f34197c, this.f34198d, this.f34199e, this.f34200f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuCartFooterKt$MenuProgressMilestones$6$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0038, code lost:
    
        if (kotlinx.coroutines.n.l(250, r7) == r0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0065, code lost:
    
        if (kotlinx.coroutines.n.l(r8, r7) == r0) goto L30;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f34196a;
        androidx.compose.runtime.h1 h1Var = this.f34200f;
        if (i2 == 0) {
            kotlin.l.b(obj);
            q9 q9Var = this.f34197c;
            boolean z = this.b;
            if (z && (q9Var.f35475m || q9Var.f35468f == MenuOfferProgressMilestone.Unlocked)) {
                this.f34196a = 1;
            } else if (z) {
                androidx.compose.animation.core.x xVar = e9.f34866a;
                h1Var.setValue(Boolean.TRUE);
            } else if (this.f34198d) {
                int i3 = q9Var.f35467e == MenuOfferProgressMilestone.Unlocked ? 650 : this.f34199e + AnalyticsEvent.EVENT_TYPE_LIMIT;
                this.f34196a = 2;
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
