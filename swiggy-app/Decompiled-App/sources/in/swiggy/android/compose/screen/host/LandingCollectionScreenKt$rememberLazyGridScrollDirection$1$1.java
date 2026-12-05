package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.LandingCollectionScreenKt$rememberLazyGridScrollDirection$1$1", f = "LandingCollectionScreen.kt", l = {607}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LandingCollectionScreenKt$rememberLazyGridScrollDirection$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34074a;
    public final /* synthetic */ androidx.compose.foundation.lazy.grid.y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f34075c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandingCollectionScreenKt$rememberLazyGridScrollDirection$1$1(androidx.compose.foundation.lazy.grid.y yVar, androidx.compose.runtime.h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = yVar;
        this.f34075c = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new LandingCollectionScreenKt$rememberLazyGridScrollDirection$1$1(this.b, this.f34075c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LandingCollectionScreenKt$rememberLazyGridScrollDirection$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f34074a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            Ref$IntRef ref$IntRef = new Ref$IntRef();
            androidx.compose.foundation.lazy.grid.y yVar = this.b;
            ref$IntRef.f87427a = yVar.f3882d.a();
            Ref$IntRef ref$IntRef2 = new Ref$IntRef();
            ref$IntRef2.f87427a = yVar.f3882d.b();
            kotlinx.coroutines.flow.f0 f0VarY = androidx.compose.runtime.t.y(new g7(yVar, 4));
            i7 i7Var = new i7(ref$IntRef, ref$IntRef2, this.f34075c, 0);
            this.f34074a = 1;
            if (f0VarY.collect(i7Var, this) == coroutineSingletons) {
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
