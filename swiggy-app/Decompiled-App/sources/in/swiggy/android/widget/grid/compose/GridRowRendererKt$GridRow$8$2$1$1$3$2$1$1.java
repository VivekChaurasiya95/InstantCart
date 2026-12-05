package in.swiggy.android.widget.grid.compose;

import androidx.compose.runtime.y2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.grid.compose.GridRowRendererKt$GridRow$8$2$1$1$3$2$1$1", f = "GridRowRenderer.kt", l = {310}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GridRowRendererKt$GridRow$8$2$1$1$3$2$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f71473a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f71474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.d0 f71475d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y2 f71476e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GridRowRendererKt$GridRow$8$2$1$1$3$2$1$1(boolean z, int i2, androidx.compose.foundation.lazy.d0 d0Var, y2 y2Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = z;
        this.f71474c = i2;
        this.f71475d = d0Var;
        this.f71476e = y2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new GridRowRendererKt$GridRow$8$2$1$1$3$2$1$1(this.b, this.f71474c, this.f71475d, this.f71476e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GridRowRendererKt$GridRow$8$2$1$1$3$2$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f71473a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            int iIntValue = ((Number) this.f71476e.getValue()).intValue() + 3;
            if (this.b || iIntValue < this.f71474c) {
                this.f71473a = 1;
                androidx.work.impl.model.e eVar = androidx.compose.foundation.lazy.d0.y;
                if (this.f71475d.f(iIntValue, 0, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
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
