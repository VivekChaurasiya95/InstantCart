package in.swiggy.android.widget.rig.compose;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.rig.compose.RigRestaurantCardRendererKt$RestaurantCardMedia$2$1", f = "RigRestaurantCardRenderer.kt", l = {293}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class RigRestaurantCardRendererKt$RestaurantCardMedia$2$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f77352a;
    public final /* synthetic */ in.swiggy.android.widget.rig.compose.kit.c1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f77353c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RigRestaurantCardRendererKt$RestaurantCardMedia$2$1(in.swiggy.android.widget.rig.compose.kit.c1 c1Var, androidx.compose.runtime.h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = c1Var;
        this.f77353c = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new RigRestaurantCardRendererKt$RestaurantCardMedia$2$1(this.b, this.f77353c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RigRestaurantCardRendererKt$RestaurantCardMedia$2$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f77352a;
        androidx.compose.runtime.h1 h1Var = this.f77353c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            h1Var.setValue(null);
            if (!this.b.f77660d.f77701h.f77841a) {
                h1Var.setValue(Boolean.FALSE);
                return Unit.f87273a;
            }
            p0 p0Var = new p0(2);
            this.f77352a = 1;
            if (androidx.compose.runtime.j.m(getContext()).v(p0Var, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        if (((Boolean) h1Var.getValue()) == null) {
            h1Var.setValue(Boolean.FALSE);
        }
        return Unit.f87273a;
    }
}
