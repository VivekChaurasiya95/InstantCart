package in.swiggy.android.widget.rig.compose;

import androidx.compose.runtime.y2;
import com.google.mlkit.common.MlKitException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.rig.compose.RigOptimisedRendererKt$OptimisedDishRail$1$1", f = "RigOptimisedRenderer.kt", l = {MlKitException.CODE_SCANNER_PIPELINE_INFERENCE_ERROR}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class RigOptimisedRendererKt$OptimisedDishRail$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f77342a;
    public final /* synthetic */ androidx.compose.foundation.lazy.d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f77343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y2 f77344d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.rig.compose.kit.w f77345e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RigOptimisedRendererKt$OptimisedDishRail$1$1(androidx.compose.foundation.lazy.d0 d0Var, int i2, y2 y2Var, in.swiggy.android.widget.rig.compose.kit.w wVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = d0Var;
        this.f77343c = i2;
        this.f77344d = y2Var;
        this.f77345e = wVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new RigOptimisedRendererKt$OptimisedDishRail$1$1(this.b, this.f77343c, this.f77344d, this.f77345e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RigOptimisedRendererKt$OptimisedDishRail$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f77342a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            androidx.compose.foundation.lazy.d0 d0Var = this.b;
            int i3 = this.f77343c;
            y2 y2Var = this.f77344d;
            kotlinx.coroutines.flow.f0 f0VarY = androidx.compose.runtime.t.y(new k(d0Var, i3, y2Var, 1));
            l lVar = new l(ref$BooleanRef, y2Var, i3, this.f77345e, 1);
            this.f77342a = 1;
            if (f0VarY.collect(lVar, this) == coroutineSingletons) {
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
