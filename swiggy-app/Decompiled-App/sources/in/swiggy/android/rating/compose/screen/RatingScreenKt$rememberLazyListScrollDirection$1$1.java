package in.swiggy.android.rating.compose.screen;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.t;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.rating.compose.screen.RatingScreenKt$rememberLazyListScrollDirection$1$1", f = "RatingScreen.kt", l = {192}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class RatingScreenKt$rememberLazyListScrollDirection$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f62368a;
    public final /* synthetic */ androidx.compose.foundation.lazy.d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f62369c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RatingScreenKt$rememberLazyListScrollDirection$1$1(androidx.compose.foundation.lazy.d0 d0Var, h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = d0Var;
        this.f62369c = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new RatingScreenKt$rememberLazyListScrollDirection$1$1(this.b, this.f62369c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RatingScreenKt$rememberLazyListScrollDirection$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f62368a;
        int i3 = 1;
        if (i2 == 0) {
            kotlin.l.b(obj);
            Ref$IntRef ref$IntRef = new Ref$IntRef();
            androidx.compose.foundation.lazy.d0 d0Var = this.b;
            ref$IntRef.f87427a = d0Var.f3759e.a();
            Ref$IntRef ref$IntRef2 = new Ref$IntRef();
            ref$IntRef2.f87427a = d0Var.f3759e.b();
            f0 f0VarY = t.y(new androidx.compose.foundation.lazy.e(d0Var, 17));
            in.swiggy.android.compose.search.screen.j jVar = new in.swiggy.android.compose.search.screen.j(ref$IntRef, ref$IntRef2, this.f62369c, i3);
            this.f62368a = 1;
            if (f0VarY.collect(jVar, this) == coroutineSingletons) {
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
