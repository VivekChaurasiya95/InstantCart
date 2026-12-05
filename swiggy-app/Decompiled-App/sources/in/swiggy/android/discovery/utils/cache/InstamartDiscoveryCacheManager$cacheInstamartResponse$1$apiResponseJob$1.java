package in.swiggy.android.discovery.utils.cache;

import com.swiggy.instamartgateway.discovery.v1.EvaluatePageResponse;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.utils.cache.InstamartDiscoveryCacheManager$cacheInstamartResponse$1$apiResponseJob$1", f = "InstamartDiscoveryCacheManager.kt", l = {67, 68}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Lretrofit2/Response;", "Lcom/swiggy/instamartgateway/discovery/v1/EvaluatePageResponse;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lretrofit2/Response;"}, k = 3, mv = {2, 2, 0})
final class InstamartDiscoveryCacheManager$cacheInstamartResponse$1$apiResponseJob$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Response<EvaluatePageResponse>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f43102a;
    public final /* synthetic */ j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.instamart.models.f f43103c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartDiscoveryCacheManager$cacheInstamartResponse$1$apiResponseJob$1(j jVar, in.swiggy.android.instamart.models.f fVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = jVar;
        this.f43103c = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartDiscoveryCacheManager$cacheInstamartResponse$1$apiResponseJob$1(this.b, this.f43103c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartDiscoveryCacheManager$cacheInstamartResponse$1$apiResponseJob$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f43102a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            in.swiggy.android.instamart.store.d dVar = this.b.f43166i;
            if (dVar == null) {
                Intrinsics.l("instamartDiscoveryStoreManager");
                throw null;
            }
            this.f43102a = 1;
            obj = dVar.a(this.f43103c, this);
            if (obj != coroutineSingletons) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                kotlin.l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        this.f43102a = 2;
        Object objM = kotlinx.coroutines.flow.i.m((kotlinx.coroutines.flow.g) obj, this);
        return objM == coroutineSingletons ? coroutineSingletons : objM;
    }
}
