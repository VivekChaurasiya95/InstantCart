package in.swiggy.android.discovery.utils.cache;

import in.swiggy.android.commons.utils.w;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.utils.cache.HomeDiscoveryCacheManager$cacheHomeV2Response$1$2", f = "HomeDiscoveryCacheManager.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lretrofit2/Response;", "Lcom/swiggy/gandalf/widgets/v2/Response;", "", "error", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
final class HomeDiscoveryCacheManager$cacheHomeV2Response$1$2 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Throwable f43095a;
    public final /* synthetic */ i b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeDiscoveryCacheManager$cacheHomeV2Response$1$2(i iVar, kotlin.coroutines.d dVar) {
        super(3, dVar);
        this.b = iVar;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        HomeDiscoveryCacheManager$cacheHomeV2Response$1$2 homeDiscoveryCacheManager$cacheHomeV2Response$1$2 = new HomeDiscoveryCacheManager$cacheHomeV2Response$1$2(this.b, (kotlin.coroutines.d) obj3);
        homeDiscoveryCacheManager$cacheHomeV2Response$1$2.f43095a = (Throwable) obj2;
        return homeDiscoveryCacheManager$cacheHomeV2Response$1$2.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Throwable th = this.f43095a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        w.l("HomeDiscoverCacheManager", th);
        this.b.f43158h.c(false);
        return Unit.f87273a;
    }
}
