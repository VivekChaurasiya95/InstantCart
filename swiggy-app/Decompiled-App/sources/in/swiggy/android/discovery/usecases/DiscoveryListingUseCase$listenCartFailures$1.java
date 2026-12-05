package in.swiggy.android.discovery.usecases;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.usecases.DiscoveryListingUseCase$listenCartFailures$1", f = "DiscoveryListingUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/imCart/l;", "it", "", "<anonymous>", "(Lin/swiggy/android/imCart/l;)V"}, k = 3, mv = {2, 2, 0})
final class DiscoveryListingUseCase$listenCartFailures$1 extends SuspendLambda implements Function2<in.swiggy.android.imCart.l, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0 f42659a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryListingUseCase$listenCartFailures$1(o0 o0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f42659a = o0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DiscoveryListingUseCase$listenCartFailures$1(this.f42659a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryListingUseCase$listenCartFailures$1) create((in.swiggy.android.imCart.l) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        o0.u5(this.f42659a);
        return Unit.f87273a;
    }
}
