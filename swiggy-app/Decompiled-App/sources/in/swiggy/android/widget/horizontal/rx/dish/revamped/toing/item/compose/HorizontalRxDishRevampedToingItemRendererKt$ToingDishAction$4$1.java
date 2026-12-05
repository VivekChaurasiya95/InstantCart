package in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose;

import androidx.compose.animation.core.w1;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.s2;
import androidx.compose.runtime.y2;
import androidx.compose.ui.focus.r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.HorizontalRxDishRevampedToingItemRendererKt$ToingDishAction$4$1", f = "HorizontalRxDishRevampedToingItemRenderer.kt", l = {518, 519, 526}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HorizontalRxDishRevampedToingItemRendererKt$ToingDishAction$4$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f73365a;
    public final /* synthetic */ r b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f73366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f73367d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y2 f73368e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g1 f73369f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalRxDishRevampedToingItemRendererKt$ToingDishAction$4$1(r rVar, r rVar2, androidx.compose.animation.core.b bVar, y2 y2Var, g1 g1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = rVar;
        this.f73366c = rVar2;
        this.f73367d = bVar;
        this.f73368e = y2Var;
        this.f73369f = g1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new HorizontalRxDishRevampedToingItemRendererKt$ToingDishAction$4$1(this.b, this.f73366c, this.f73367d, this.f73368e, this.f73369f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HorizontalRxDishRevampedToingItemRendererKt$ToingDishAction$4$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a1, code lost:
    
        if (androidx.compose.animation.core.b.c(r14.f73367d, r1, r2, null, null, r14, 12) == r7) goto L26;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f73365a;
        g1 g1Var = this.f73369f;
        y2 y2Var = this.f73368e;
        if (i2 == 0) {
            l.b(obj);
            if (((Number) y2Var.getValue()).intValue() != ((s2) g1Var).i()) {
                if (((Number) y2Var.getValue()).intValue() == 0) {
                    r.a(this.b);
                } else {
                    r.a(this.f73366c);
                }
                Float f2 = new Float(1.0f);
                this.f73365a = 1;
                if (this.f73367d.f(f2, this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            return Unit.f87273a;
        }
        if (i2 == 1) {
            l.b(obj);
        } else if (i2 == 2) {
            l.b(obj);
            Float f3 = new Float(1.0f);
            w1 w1VarI = androidx.compose.animation.core.c.i(150, 0, g.b, 2);
            this.f73365a = 3;
        } else {
            if (i2 != 3) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        ((s2) g1Var).j(((Number) y2Var.getValue()).intValue());
        return Unit.f87273a;
        Float f4 = new Float(0.9f);
        w1 w1VarI2 = androidx.compose.animation.core.c.i(85, 0, g.f73419a, 2);
        this.f73365a = 2;
        if (androidx.compose.animation.core.b.c(this.f73367d, f4, w1VarI2, null, null, this, 12) != coroutineSingletons) {
            Float f5 = new Float(1.0f);
            w1 w1VarI3 = androidx.compose.animation.core.c.i(150, 0, g.b, 2);
            this.f73365a = 3;
        }
        return coroutineSingletons;
    }
}
