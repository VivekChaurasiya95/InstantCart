package in.swiggy.android.widget.rig.compose;

import androidx.compose.runtime.y2;
import in.swiggy.android.widget.rig.compose.kit.z1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.rig.compose.RigToingRendererKt$RigToingDishRail$2$1", f = "RigToingRenderer.kt", l = {614}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class RigToingRendererKt$RigToingDishRail$2$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f77414a;
    public final /* synthetic */ y2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.d0 f77415c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f77416d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z1 f77417e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RigToingRendererKt$RigToingDishRail$2$1(y2 y2Var, androidx.compose.foundation.lazy.d0 d0Var, int i2, z1 z1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = y2Var;
        this.f77415c = d0Var;
        this.f77416d = i2;
        this.f77417e = z1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new RigToingRendererKt$RigToingDishRail$2$1(this.b, this.f77415c, this.f77416d, this.f77417e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RigToingRendererKt$RigToingDishRail$2$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f77414a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            y2 y2Var = this.b;
            androidx.compose.foundation.lazy.d0 d0Var = this.f77415c;
            int i3 = this.f77416d;
            kotlinx.coroutines.flow.g gVarI = kotlinx.coroutines.flow.i.i(androidx.compose.runtime.t.y(new k(y2Var, d0Var, i3)));
            androidx.compose.animation.n nVar = new androidx.compose.animation.n(8, y2Var, ref$BooleanRef, this.f77417e);
            this.f77414a = 1;
            Object objCollect = gVarI.collect(new g1(nVar, i3, ref$BooleanRef), this);
            if (objCollect != coroutineSingletons) {
                objCollect = Unit.f87273a;
            }
            if (objCollect == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
