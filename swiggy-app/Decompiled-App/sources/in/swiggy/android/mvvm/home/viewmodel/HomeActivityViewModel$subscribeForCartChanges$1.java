package in.swiggy.android.mvvm.home.viewmodel;

import in.swiggy.android.repositories.cart.services.ICartOperationsService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.viewmodel.HomeActivityViewModel$subscribeForCartChanges$1", f = "HomeActivityViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HomeActivityViewModel$subscribeForCartChanges$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f57800a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivityViewModel$subscribeForCartChanges$1(w wVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f57800a = wVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new HomeActivityViewModel$subscribeForCartChanges$1(this.f57800a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivityViewModel$subscribeForCartChanges$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        w wVar = this.f57800a;
        io.reactivex.disposables.a aVar = wVar.V3;
        dagger.a aVar2 = wVar.G4;
        if (aVar2 == null) {
            Intrinsics.l("cartServiceProvider");
            throw null;
        }
        aVar.b(((ICartServiceProvider) aVar2.get()).subscribeAllActiveCartEntries().i(io.reactivex.android.schedulers.b.a()).l(new f(11, new e(wVar, 6)), new f(12, new in.swiggy.android.analytics.newrelic.h(29))));
        aVar.b(((ICartOperationsService) wVar.A4().get()).subscribeFoodCartFlushes().i(io.reactivex.android.schedulers.b.a()).l(new f(13, new e(wVar, 7)), new f(14, new t(0))));
        return Unit.f87273a;
    }
}
