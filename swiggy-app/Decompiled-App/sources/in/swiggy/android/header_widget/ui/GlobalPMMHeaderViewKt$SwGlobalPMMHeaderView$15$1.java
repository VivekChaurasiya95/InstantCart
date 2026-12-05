package in.swiggy.android.header_widget.ui;

import androidx.compose.runtime.y2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.header_widget.ui.GlobalPMMHeaderViewKt$SwGlobalPMMHeaderView$15$1", f = "GlobalPMMHeaderView.kt", l = {208}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GlobalPMMHeaderViewKt$SwGlobalPMMHeaderView$15$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51839a;
    public final /* synthetic */ y2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f51840c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GlobalPMMHeaderViewKt$SwGlobalPMMHeaderView$15$1(y2 y2Var, Function1 function1, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = y2Var;
        this.f51840c = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new GlobalPMMHeaderViewKt$SwGlobalPMMHeaderView$15$1(this.b, this.f51840c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GlobalPMMHeaderViewKt$SwGlobalPMMHeaderView$15$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f51839a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            f0 f0VarY = androidx.compose.runtime.t.y(new o(this.b, 0));
            in.swiggy.android.accounts.components.ui.screen.o oVar = new in.swiggy.android.accounts.components.ui.screen.o(3, this.f51840c);
            this.f51839a = 1;
            if (f0VarY.collect(oVar, this) == coroutineSingletons) {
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
