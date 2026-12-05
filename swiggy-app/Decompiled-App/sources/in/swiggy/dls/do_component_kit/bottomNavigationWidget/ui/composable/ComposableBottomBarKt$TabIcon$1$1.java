package in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.composable;

import android.view.View;
import androidx.compose.runtime.h1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.composable.ComposableBottomBarKt$TabIcon$1$1", f = "ComposableBottomBar.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ComposableBottomBarKt$TabIcon$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Integer f82427a;
    public final /* synthetic */ h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f82428c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposableBottomBarKt$TabIcon$1$1(Integer num, h1 h1Var, View view, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f82427a = num;
        this.b = h1Var;
        this.f82428c = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ComposableBottomBarKt$TabIcon$1$1(this.f82427a, this.b, this.f82428c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ComposableBottomBarKt$TabIcon$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        h1 h1Var = this.b;
        Integer num = this.f82427a;
        if (num != null && num.intValue() > ((Number) h1Var.getValue()).intValue() && num.intValue() > 0) {
            this.f82428c.performHapticFeedback(4);
        }
        h1Var.setValue(new Integer(num != null ? num.intValue() : 0));
        return Unit.f87273a;
    }
}
