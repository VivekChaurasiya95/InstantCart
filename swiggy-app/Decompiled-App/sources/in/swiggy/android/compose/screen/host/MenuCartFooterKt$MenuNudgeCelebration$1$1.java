package in.swiggy.android.compose.screen.host;

import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuCartFooterKt$MenuNudgeCelebration$1$1", f = "MenuCartFooter.kt", l = {1789, 1799}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuCartFooterKt$MenuNudgeCelebration$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34149a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f34150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f34152e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r9 f34153f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f34154g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.hapticfeedback.a f34155h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f34156i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuCartFooterKt$MenuNudgeCelebration$1$1(int i2, r9 r9Var, View view, androidx.compose.ui.hapticfeedback.a aVar, androidx.compose.runtime.h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f34152e = i2;
        this.f34153f = r9Var;
        this.f34154g = view;
        this.f34155h = aVar;
        this.f34156i = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuCartFooterKt$MenuNudgeCelebration$1$1(this.f34152e, this.f34153f, this.f34154g, this.f34155h, this.f34156i, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuCartFooterKt$MenuNudgeCelebration$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b4, code lost:
    
        if (kotlinx.coroutines.n.l(r3, r14) == r0) goto L46;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        long j2;
        int i2;
        long j3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.f34151d;
        long jCeil = 250;
        r9 r9Var = this.f34153f;
        if (i3 != 0) {
            if (i3 == 1) {
                j2 = this.f34150c;
                j3 = this.b;
                i2 = this.f34149a;
                kotlin.l.b(obj);
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            androidx.compose.animation.core.x xVar = e9.f34866a;
            this.f34156i.setValue(Boolean.TRUE);
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        if (this.f34152e <= 0) {
            return Unit.f87273a;
        }
        if (r9Var instanceof q9) {
            q9 q9Var = (q9) r9Var;
            int i4 = q9Var.f35465c;
            MenuOfferProgressMilestone menuOfferProgressMilestone = q9Var.f35467e;
            boolean z = q9Var.f35475m;
            int i5 = (z && menuOfferProgressMilestone == MenuOfferProgressMilestone.Unlocked) ? i4 : q9Var.f35466d;
            long jCeil2 = (q9Var.f35468f == MenuOfferProgressMilestone.TwoCircle && menuOfferProgressMilestone == MenuOfferProgressMilestone.Unlocked && q9Var.f35474l) ? 250L : (long) Math.ceil((Math.abs(i4 - i5) / 100.0f) * 250.0f);
            j2 = z ? 250L : 0L;
            this.f34149a = i5;
            this.b = jCeil2;
            this.f34150c = j2;
            this.f34151d = 1;
            if (kotlinx.coroutines.n.l(j2 + jCeil2, this) != coroutineSingletons) {
                i2 = i5;
                j3 = jCeil2;
            }
            return coroutineSingletons;
        }
        ((androidx.compose.ui.hapticfeedback.c) this.f34155h).a(0);
        return Unit.f87273a;
        this.f34154g.performHapticFeedback(1);
        q9 q9Var2 = (q9) r9Var;
        if (!q9Var2.f35475m) {
            jCeil = q9Var2.f35468f == MenuOfferProgressMilestone.OneCircle ? 500 - ((long) Math.ceil(j3 * 0.2f)) : 1217L;
        }
        this.f34149a = i2;
        this.b = j3;
        this.f34150c = j2;
        this.f34151d = 2;
    }
}
