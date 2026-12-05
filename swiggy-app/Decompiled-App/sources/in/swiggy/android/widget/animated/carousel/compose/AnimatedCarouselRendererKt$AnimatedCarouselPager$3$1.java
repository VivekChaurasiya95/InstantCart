package in.swiggy.android.widget.animated.carousel.compose;

import android.view.accessibility.AccessibilityManager;
import androidx.compose.animation.core.a0;
import androidx.compose.animation.core.w1;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.s2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.animated.carousel.compose.AnimatedCarouselRendererKt$AnimatedCarouselPager$3$1", f = "AnimatedCarouselRenderer.kt", l = {474, 475, 485, 486}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AnimatedCarouselRendererKt$AnimatedCarouselPager$3$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f68782a;
    public final /* synthetic */ in.swiggy.android.widget.animated.carousel.compose.kit.n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f68783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f68784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AccessibilityManager f68785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.pager.c f68786f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f68787g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h1 f68788h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ g1 f68789i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatedCarouselRendererKt$AnimatedCarouselPager$3$1(in.swiggy.android.widget.animated.carousel.compose.kit.n nVar, boolean z, boolean z2, AccessibilityManager accessibilityManager, androidx.compose.foundation.pager.c cVar, int i2, h1 h1Var, g1 g1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = nVar;
        this.f68783c = z;
        this.f68784d = z2;
        this.f68785e = accessibilityManager;
        this.f68786f = cVar;
        this.f68787g = i2;
        this.f68788h = h1Var;
        this.f68789i = g1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AnimatedCarouselRendererKt$AnimatedCarouselPager$3$1(this.b, this.f68783c, this.f68784d, this.f68785e, this.f68786f, this.f68787g, this.f68788h, this.f68789i, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AnimatedCarouselRendererKt$AnimatedCarouselPager$3$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x009d  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d5  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x008f, code lost:
    
        if (androidx.compose.foundation.pager.f0.g(r3, r2, r12, r16, 2) == r1) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c6, code lost:
    
        if (androidx.compose.foundation.pager.f0.g(r3, r2, r12, r16, 2) == r1) goto L47;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00c6 -> B:48:0x00c9). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        long j2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f68782a;
        androidx.compose.foundation.pager.c cVar = this.f68786f;
        in.swiggy.android.widget.animated.carousel.compose.kit.n nVar = this.b;
        g1 g1Var = this.f68789i;
        if (i2 == 0) {
            kotlin.l.b(obj);
            if (!nVar.s || !this.f68783c || ((Boolean) this.f68788h.getValue()).booleanValue() || !this.f68784d) {
                return Unit.f87273a;
            }
            AccessibilityManager accessibilityManager = this.f68785e;
            if (accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled()) {
                return Unit.f87273a;
            }
            if (((s2) g1Var).i() == 0) {
                long j3 = nVar.u;
                if (j3 > 0) {
                    this.f68782a = 1;
                    if (kotlinx.coroutines.n.l(j3, this) != coroutineSingletons) {
                    }
                } else {
                    if (((s2) g1Var).i() < this.f68787g) {
                        return Unit.f87273a;
                    }
                    j2 = nVar.t;
                    this.f68782a = 3;
                    if (kotlinx.coroutines.n.l(j2, this) != coroutineSingletons) {
                        int iD = cVar.f4370d.d() + 1;
                        w1 w1VarI = androidx.compose.animation.core.c.i(150, 0, a0.b, 2);
                        this.f68782a = 4;
                    }
                }
            } else {
                if (((s2) g1Var).i() < this.f68787g) {
                    return Unit.f87273a;
                }
                j2 = nVar.t;
                this.f68782a = 3;
                if (kotlinx.coroutines.n.l(j2, this) != coroutineSingletons) {
                    int iD2 = cVar.f4370d.d() + 1;
                    w1 w1VarI2 = androidx.compose.animation.core.c.i(150, 0, a0.b, 2);
                    this.f68782a = 4;
                }
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
        } else {
            if (i2 == 2) {
                kotlin.l.b(obj);
                s2 s2Var = (s2) g1Var;
                s2Var.j(s2Var.i() + 1);
                if (((s2) g1Var).i() < this.f68787g) {
                    return Unit.f87273a;
                }
                j2 = nVar.t;
                this.f68782a = 3;
                if (kotlinx.coroutines.n.l(j2, this) != coroutineSingletons) {
                    int iD3 = cVar.f4370d.d() + 1;
                    w1 w1VarI3 = androidx.compose.animation.core.c.i(150, 0, a0.b, 2);
                    this.f68782a = 4;
                }
                return coroutineSingletons;
            }
            if (i2 == 3) {
                kotlin.l.b(obj);
                int iD4 = cVar.f4370d.d() + 1;
                w1 w1VarI4 = androidx.compose.animation.core.c.i(150, 0, a0.b, 2);
                this.f68782a = 4;
            } else {
                if (i2 != 4) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
        }
        s2 s2Var2 = (s2) g1Var;
        s2Var2.j(s2Var2.i() + 1);
        if (((s2) g1Var).i() < this.f68787g) {
            return Unit.f87273a;
        }
        j2 = nVar.t;
        this.f68782a = 3;
        if (kotlinx.coroutines.n.l(j2, this) != coroutineSingletons) {
            int iD5 = cVar.f4370d.d() + 1;
            w1 w1VarI5 = androidx.compose.animation.core.c.i(150, 0, a0.b, 2);
            this.f68782a = 4;
        }
        return coroutineSingletons;
        int iD6 = cVar.f4370d.d() + 1;
        w1 w1VarI6 = androidx.compose.animation.core.c.i(150, 0, a0.b, 2);
        this.f68782a = 2;
    }
}
