package in.swiggy.android.instamart.store;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.store.InstamartSearchStoreManager$getAPIResponseWithCacheHit$terminalResponse$1", f = "InstamartSearchStoreManager.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u00062\"\u0010\u0005\u001a\u001e\u0012\u001a\u0012\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0003`\u00040\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lorg/mobilenativefoundation/store/store5/m;", "Lkotlinx/coroutines/flow/g;", "Lretrofit2/Response;", "Lcom/swiggy/instamartgateway/discovery/v1/EvaluatePageResponse;", "Lin/swiggy/android/tejas/api/ProtoResponseFlow;", "it", "", "<anonymous>", "(Lorg/mobilenativefoundation/store/store5/m;)Z"}, k = 3, mv = {2, 2, 0})
final class InstamartSearchStoreManager$getAPIResponseWithCacheHit$terminalResponse$1 extends SuspendLambda implements Function2<org.mobilenativefoundation.store.store5.m, kotlin.coroutines.d<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f54122a;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        InstamartSearchStoreManager$getAPIResponseWithCacheHit$terminalResponse$1 instamartSearchStoreManager$getAPIResponseWithCacheHit$terminalResponse$1 = new InstamartSearchStoreManager$getAPIResponseWithCacheHit$terminalResponse$1(2, dVar);
        instamartSearchStoreManager$getAPIResponseWithCacheHit$terminalResponse$1.f54122a = obj;
        return instamartSearchStoreManager$getAPIResponseWithCacheHit$terminalResponse$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartSearchStoreManager$getAPIResponseWithCacheHit$terminalResponse$1) create((org.mobilenativefoundation.store.store5.m) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        org.mobilenativefoundation.store.store5.m mVar = (org.mobilenativefoundation.store.store5.m) this.f54122a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        return Boolean.valueOf((mVar instanceof org.mobilenativefoundation.store.store5.i) || (mVar instanceof org.mobilenativefoundation.store.store5.j));
    }
}
