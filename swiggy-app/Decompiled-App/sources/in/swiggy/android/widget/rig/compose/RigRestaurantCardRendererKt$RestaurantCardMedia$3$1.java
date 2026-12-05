package in.swiggy.android.widget.rig.compose;

import androidx.compose.runtime.y2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.rig.compose.RigRestaurantCardRendererKt$RestaurantCardMedia$3$1", f = "RigRestaurantCardRenderer.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class RigRestaurantCardRendererKt$RestaurantCardMedia$3$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y2 f77354a;
    public final /* synthetic */ in.swiggy.android.widget.rig.compose.kit.c1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f77355c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f77356d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f77357e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RigRestaurantCardRendererKt$RestaurantCardMedia$3$1(y2 y2Var, in.swiggy.android.widget.rig.compose.kit.c1 c1Var, androidx.compose.runtime.h1 h1Var, androidx.compose.runtime.h1 h1Var2, androidx.compose.runtime.h1 h1Var3, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f77354a = y2Var;
        this.b = c1Var;
        this.f77355c = h1Var;
        this.f77356d = h1Var2;
        this.f77357e = h1Var3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new RigRestaurantCardRendererKt$RestaurantCardMedia$3$1(this.f77354a, this.b, this.f77355c, this.f77356d, this.f77357e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RigRestaurantCardRendererKt$RestaurantCardMedia$3$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        if (!((Boolean) this.f77354a.getValue()).booleanValue()) {
            return Unit.f87273a;
        }
        e eVar = (e) this.f77355c.getValue();
        if (eVar == null) {
            return Unit.f87273a;
        }
        Boolean bool = (Boolean) this.f77356d.getValue();
        if (bool == null) {
            return Unit.f87273a;
        }
        in.swiggy.android.widget.rig.compose.kit.t0 t0Var = new in.swiggy.android.widget.rig.compose.kit.t0(eVar.f77439a, eVar.b, bool.booleanValue());
        androidx.compose.runtime.h1 h1Var = this.f77357e;
        if (!t0Var.equals((in.swiggy.android.widget.rig.compose.kit.t0) h1Var.getValue())) {
            h1Var.setValue(t0Var);
            this.b.f77668l.invoke(t0Var);
        }
        return Unit.f87273a;
    }
}
