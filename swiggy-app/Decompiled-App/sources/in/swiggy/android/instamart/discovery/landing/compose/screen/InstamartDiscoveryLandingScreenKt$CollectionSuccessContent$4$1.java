package in.swiggy.android.instamart.discovery.landing.compose.screen;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.discovery.landing.compose.screen.InstamartDiscoveryLandingScreenKt$CollectionSuccessContent$4$1", f = "InstamartDiscoveryLandingScreen.kt", l = {390}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartDiscoveryLandingScreenKt$CollectionSuccessContent$4$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53593a;
    public final /* synthetic */ kotlinx.coroutines.flow.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.grid.y f53594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f53595d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f53596e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartDiscoveryLandingScreenKt$CollectionSuccessContent$4$1(kotlinx.coroutines.flow.g gVar, androidx.compose.foundation.lazy.grid.y yVar, c0 c0Var, androidx.compose.runtime.h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = gVar;
        this.f53594c = yVar;
        this.f53595d = c0Var;
        this.f53596e = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartDiscoveryLandingScreenKt$CollectionSuccessContent$4$1(this.b, this.f53594c, this.f53595d, this.f53596e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartDiscoveryLandingScreenKt$CollectionSuccessContent$4$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f53593a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            c1 c1Var = new c1(1, this.f53594c, this.f53595d, this.f53596e);
            this.f53593a = 1;
            if (this.b.collect(c1Var, this) == coroutineSingletons) {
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
