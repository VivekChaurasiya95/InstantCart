package in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.composable;

import androidx.compose.animation.core.w1;
import androidx.compose.animation.core.x0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.composable.ComposableBottomBarKt$TabIconBadge$1$1", f = "ComposableBottomBar.kt", l = {299, 303}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ComposableBottomBarKt$TabIconBadge$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f82429a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f82430c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposableBottomBarKt$TabIconBadge$1$1(int i2, androidx.compose.animation.core.b bVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = i2;
        this.f82430c = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ComposableBottomBarKt$TabIconBadge$1$1(this.b, this.f82430c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ComposableBottomBarKt$TabIconBadge$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0060, code lost:
    
        if (androidx.compose.animation.core.b.c(r10.f82430c, r6, r7, null, null, r10, 12) == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ComposableBottomBarKt$TabIconBadge$1$1 composableBottomBarKt$TabIconBadge$1$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f82429a;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
                composableBottomBarKt$TabIconBadge$1$1 = this;
                Float f2 = new Float(1.0f);
                x0 x0VarH = androidx.compose.animation.core.c.h(0.5f, 1500.0f, null, 4);
                composableBottomBarKt$TabIconBadge$1$1.f82429a = 2;
            } else {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
        l.b(obj);
        if (this.b > 0) {
            Float f3 = new Float(1.15f);
            w1 w1VarI = androidx.compose.animation.core.c.i(150, 0, null, 6);
            this.f82429a = 1;
            composableBottomBarKt$TabIconBadge$1$1 = this;
            if (androidx.compose.animation.core.b.c(this.f82430c, f3, w1VarI, null, null, composableBottomBarKt$TabIconBadge$1$1, 12) != coroutineSingletons) {
                Float f4 = new Float(1.0f);
                x0 x0VarH2 = androidx.compose.animation.core.c.h(0.5f, 1500.0f, null, 4);
                composableBottomBarKt$TabIconBadge$1$1.f82429a = 2;
            }
            return coroutineSingletons;
        }
        return Unit.f87273a;
    }
}
