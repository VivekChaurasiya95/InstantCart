package in.swiggy.android.widget.grid.compose;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.grid.compose.DotIndicatorKt$DotIndicator$1$1", f = "DotIndicator.kt", l = {71}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DotIndicatorKt$DotIndicator$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f71443a;
    public final /* synthetic */ androidx.compose.runtime.h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f71444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f71445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.d0 f71446e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DotIndicatorKt$DotIndicator$1$1(androidx.compose.runtime.h1 h1Var, int i2, b bVar, androidx.compose.foundation.lazy.d0 d0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = h1Var;
        this.f71444c = i2;
        this.f71445d = bVar;
        this.f71446e = d0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DotIndicatorKt$DotIndicator$1$1(this.b, this.f71444c, this.f71445d, this.f71446e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DotIndicatorKt$DotIndicator$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i2;
        int i3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = this.f71443a;
        if (i4 == 0) {
            kotlin.l.b(obj);
            int i5 = this.f71444c;
            this.b.setValue(new Integer(i5));
            b bVar = this.f71445d;
            int i6 = bVar.f71488a;
            int i7 = bVar.b;
            if (i7 < 3 || i7 >= i6 || i5 <= (i3 = i7 / 2)) {
                i2 = 0;
            } else {
                i2 = i5 < i6 - i3 ? i5 - i3 : i6 - i7;
            }
            androidx.compose.foundation.lazy.d0 d0Var = this.f71446e;
            if (d0Var.f3759e.a() != i2 || d0Var.f3759e.b() != 0) {
                this.f71443a = 1;
                if (d0Var.f(i2, 0, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i4 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
