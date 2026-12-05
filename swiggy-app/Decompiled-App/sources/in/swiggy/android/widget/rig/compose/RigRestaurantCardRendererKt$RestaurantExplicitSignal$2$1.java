package in.swiggy.android.widget.rig.compose;

import android.view.View;
import in.swiggy.android.dls.haptics.Haptic;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.rig.compose.RigRestaurantCardRendererKt$RestaurantExplicitSignal$2$1", f = "RigRestaurantCardRenderer.kt", l = {805}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class RigRestaurantCardRendererKt$RestaurantExplicitSignal$2$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f77376a;
    public Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f77377c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.rig.compose.kit.k0 f77378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f77379e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function1 f77380f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RigRestaurantCardRendererKt$RestaurantExplicitSignal$2$1(in.swiggy.android.widget.rig.compose.kit.k0 k0Var, View view, Function1 function1, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f77378d = k0Var;
        this.f77379e = view;
        this.f77380f = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new RigRestaurantCardRendererKt$RestaurantExplicitSignal$2$1(this.f77378d, this.f77379e, this.f77380f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RigRestaurantCardRendererKt$RestaurantExplicitSignal$2$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function1 function1;
        View view;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f77377c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            in.swiggy.android.widget.rig.compose.kit.b1 b1Var = this.f77378d.f77740h;
            if (b1Var != null) {
                Haptic haptic = Haptic.Weak;
                View view2 = this.f77379e;
                in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic);
                Long l2 = b1Var.b;
                if (l2 != null) {
                    Long l3 = l2.longValue() > 0 ? l2 : null;
                    if (l3 != null) {
                        long jLongValue = l3.longValue();
                        this.f77376a = view2;
                        Function1 function2 = this.f77380f;
                        this.b = function2;
                        this.f77377c = 1;
                        if (kotlinx.coroutines.n.l(jLongValue, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        function1 = function2;
                        view = view2;
                    }
                }
            }
            return Unit.f87273a;
        }
        if (i2 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        function1 = this.b;
        view = this.f77376a;
        kotlin.l.b(obj);
        in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Weak);
        function1.invoke(in.swiggy.android.widget.rig.compose.kit.a1.f77637a);
        return Unit.f87273a;
    }
}
