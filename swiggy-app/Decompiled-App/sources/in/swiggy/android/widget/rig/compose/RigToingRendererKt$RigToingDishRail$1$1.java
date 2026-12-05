package in.swiggy.android.widget.rig.compose;

import androidx.compose.runtime.y2;
import in.swiggy.android.widget.restaurant.card.compose.r1;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.rig.compose.RigToingRendererKt$RigToingDishRail$1$1", f = "RigToingRenderer.kt", l = {570}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class RigToingRendererKt$RigToingDishRail$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f77409a;
    public final /* synthetic */ y2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.d0 f77410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f77411d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a1 f77412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Map f77413f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RigToingRendererKt$RigToingDishRail$1$1(y2 y2Var, androidx.compose.foundation.lazy.d0 d0Var, List list, a1 a1Var, Map map, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = y2Var;
        this.f77410c = d0Var;
        this.f77411d = list;
        this.f77412e = a1Var;
        this.f77413f = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new RigToingRendererKt$RigToingDishRail$1$1(this.b, this.f77410c, this.f77411d, this.f77412e, this.f77413f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RigToingRendererKt$RigToingDishRail$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f77409a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            ref$BooleanRef.f87424a = true;
            y2 y2Var = this.b;
            kotlinx.coroutines.flow.f0 f0VarY = androidx.compose.runtime.t.y(new r1(1, y2Var, this.f77410c, this.f77411d));
            androidx.compose.foundation.l0 l0Var = new androidx.compose.foundation.l0(y2Var, this.f77412e, ref$BooleanRef, this.f77413f, 5);
            this.f77409a = 1;
            if (f0VarY.collect(l0Var, this) == coroutineSingletons) {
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
