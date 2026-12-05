package in.swiggy.android.discovery.utils.cache;

import com.swiggy.instamartgateway.discovery.v1.EvaluatePageResponse;
import in.swiggy.android.tejas.r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.utils.cache.InstamartSearchCacheManager$performPrefetchApiCall$4", f = "InstamartSearchCacheManager.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lretrofit2/Response;", "Lcom/swiggy/instamartgateway/discovery/v1/EvaluatePageResponse;"}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class InstamartSearchCacheManager$performPrefetchApiCall$4 extends SuspendLambda implements Function2<Response<EvaluatePageResponse>, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f43115a;
    public final /* synthetic */ l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.core.e f43116c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartSearchCacheManager$performPrefetchApiCall$4(l lVar, in.swiggy.koordinates.core.e eVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = lVar;
        this.f43116c = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        InstamartSearchCacheManager$performPrefetchApiCall$4 instamartSearchCacheManager$performPrefetchApiCall$4 = new InstamartSearchCacheManager$performPrefetchApiCall$4(this.b, this.f43116c, dVar);
        instamartSearchCacheManager$performPrefetchApiCall$4.f43115a = obj;
        return instamartSearchCacheManager$performPrefetchApiCall$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartSearchCacheManager$performPrefetchApiCall$4) create((Response) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.koordinates.core.e eVar;
        Response response = (Response) this.f43115a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        if (response.isSuccessful()) {
            in.swiggy.android.instamart.repository.e eVar2 = this.b.f43172i;
            if (eVar2 == null) {
                Intrinsics.l("instamartRepository");
                throw null;
            }
            boolean z = r.INSTANCE.b(response, eVar2.f54068c, eVar2.b, eVar2.f54069d) instanceof in.swiggy.android.tejas.h;
            in.swiggy.android.restaurantlistingpage.repeatitems.e.f62869a = false;
            in.swiggy.android.restaurantlistingpage.repeatitems.e.b = z;
            if (z && (eVar = this.f43116c) != null) {
                in.swiggy.android.restaurantlistingpage.repeatitems.e.f62870c = eVar;
                in.swiggy.android.restaurantlistingpage.repeatitems.e.f62871d = System.currentTimeMillis();
            }
        } else {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.f62869a = false;
            in.swiggy.android.restaurantlistingpage.repeatitems.e.b = false;
        }
        return Unit.f87273a;
    }
}
