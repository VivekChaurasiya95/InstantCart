package in.swiggy.android.header_widget.ui;

import androidx.compose.runtime.h1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.header_widget.ui.GlobalPMMHeaderViewKt$SurgeAnimatedAddressContent$4$1$1", f = "GlobalPMMHeaderView.kt", l = {573, 575, 577, 579}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GlobalPMMHeaderViewKt$SurgeAnimatedAddressContent$4$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51833a;
    public final /* synthetic */ in.swiggy.android.header_widget.data.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f51834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f51835d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GlobalPMMHeaderViewKt$SurgeAnimatedAddressContent$4$1$1(in.swiggy.android.header_widget.data.c cVar, Function0 function0, h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = cVar;
        this.f51834c = function0;
        this.f51835d = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new GlobalPMMHeaderViewKt$SurgeAnimatedAddressContent$4$1$1(this.b, this.f51834c, this.f51835d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GlobalPMMHeaderViewKt$SurgeAnimatedAddressContent$4$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0074  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0081, code lost:
    
        if (kotlinx.coroutines.n.l(900, r11) == r0) goto L29;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f51833a;
        h1 h1Var = this.f51835d;
        if (i2 == 0) {
            kotlin.l.b(obj);
            if (this.b.f51811d) {
                SurgePhase surgePhase = SurgePhase.DOCKED;
                androidx.compose.animation.core.s sVar = q.f51906a;
                h1Var.setValue(surgePhase);
                return Unit.f87273a;
            }
            SurgePhase surgePhase2 = SurgePhase.IDLE;
            androidx.compose.animation.core.s sVar2 = q.f51906a;
            h1Var.setValue(surgePhase2);
            this.f51833a = 1;
            if (kotlinx.coroutines.n.l(500L, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
        } else {
            if (i2 == 2) {
                kotlin.l.b(obj);
                SurgePhase surgePhase3 = SurgePhase.HOLDING;
                androidx.compose.animation.core.s sVar3 = q.f51906a;
                h1Var.setValue(surgePhase3);
                this.f51833a = 3;
                if (kotlinx.coroutines.n.l(2500L, this) != coroutineSingletons) {
                    SurgePhase surgePhase4 = SurgePhase.SLIDING_OUT;
                    androidx.compose.animation.core.s sVar4 = q.f51906a;
                    h1Var.setValue(surgePhase4);
                    this.f51833a = 4;
                }
                return coroutineSingletons;
            }
            if (i2 == 3) {
                kotlin.l.b(obj);
                SurgePhase surgePhase5 = SurgePhase.SLIDING_OUT;
                androidx.compose.animation.core.s sVar5 = q.f51906a;
                h1Var.setValue(surgePhase5);
                this.f51833a = 4;
            } else {
                if (i2 != 4) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
        }
        SurgePhase surgePhase6 = SurgePhase.DOCKED;
        androidx.compose.animation.core.s sVar6 = q.f51906a;
        h1Var.setValue(surgePhase6);
        this.f51834c.invoke();
        return Unit.f87273a;
        SurgePhase surgePhase7 = SurgePhase.SLIDING_IN;
        androidx.compose.animation.core.s sVar7 = q.f51906a;
        h1Var.setValue(surgePhase7);
        this.f51833a = 2;
        if (kotlinx.coroutines.n.l(900L, this) != coroutineSingletons) {
            SurgePhase surgePhase8 = SurgePhase.HOLDING;
            androidx.compose.animation.core.s sVar8 = q.f51906a;
            h1Var.setValue(surgePhase8);
            this.f51833a = 3;
            if (kotlinx.coroutines.n.l(2500L, this) != coroutineSingletons) {
                SurgePhase surgePhase9 = SurgePhase.SLIDING_OUT;
                androidx.compose.animation.core.s sVar9 = q.f51906a;
                h1Var.setValue(surgePhase9);
                this.f51833a = 4;
            }
        }
        return coroutineSingletons;
    }
}
