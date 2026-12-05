package in.swiggy.android.mvvm.home.viewmodel;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.viewmodel.HomeActivityViewModel$handleOrderStatusPnForceRefreshOnHome$2", f = "HomeActivityViewModel.kt", l = {3076}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Lkotlin/Result;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lkotlin/Result;"}, k = 3, mv = {2, 2, 0})
final class HomeActivityViewModel$handleOrderStatusPnForceRefreshOnHome$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Result<? extends Unit>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f57731a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ w f57732c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivityViewModel$handleOrderStatusPnForceRefreshOnHome$2(w wVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f57732c = wVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        HomeActivityViewModel$handleOrderStatusPnForceRefreshOnHome$2 homeActivityViewModel$handleOrderStatusPnForceRefreshOnHome$2 = new HomeActivityViewModel$handleOrderStatusPnForceRefreshOnHome$2(this.f57732c, dVar);
        homeActivityViewModel$handleOrderStatusPnForceRefreshOnHome$2.b = obj;
        return homeActivityViewModel$handleOrderStatusPnForceRefreshOnHome$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivityViewModel$handleOrderStatusPnForceRefreshOnHome$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object failure;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f57731a;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                w wVar = this.f57732c;
                kotlin.k kVar = Result.b;
                in.swiggy.android.overlays.trackCrouton.store.b bVar = (in.swiggy.android.overlays.trackCrouton.store.b) wVar.f57863i.get();
                this.b = null;
                this.f57731a = 1;
                if (bVar.a(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            failure = Unit.f87273a;
            kotlin.k kVar2 = Result.b;
        } catch (Throwable th) {
            kotlin.k kVar3 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            in.swiggy.android.commons.utils.w.l("HomeActivityViewModel", thA);
        }
        return new Result(failure);
    }
}
