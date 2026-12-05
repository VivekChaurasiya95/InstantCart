package in.swiggy.android.instamart.store;

import com.payu.threeDS2.constants.PayU3DS2Constants;
import com.swiggy.instamartgateway.discovery.v1.EvaluatePageResponse;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.store.InstamartDiscoveryStoreManager$getStoreWithoutSourceOfTruth$1", f = "InstamartDiscoveryStoreManager.kt", l = {127}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0004`\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lin/swiggy/android/instamart/models/f;", PayU3DS2Constants.KEY, "Lkotlinx/coroutines/flow/g;", "Lretrofit2/Response;", "Lcom/swiggy/instamartgateway/discovery/v1/EvaluatePageResponse;", "Lin/swiggy/android/tejas/api/ProtoResponseFlow;", "<anonymous>", "(Lin/swiggy/android/instamart/models/f;)Lkotlinx/coroutines/flow/g;"}, k = 3, mv = {2, 2, 0})
final class InstamartDiscoveryStoreManager$getStoreWithoutSourceOfTruth$1 extends SuspendLambda implements Function2<in.swiggy.android.instamart.models.f, kotlin.coroutines.d<? super kotlinx.coroutines.flow.g<? extends Response<EvaluatePageResponse>>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f54106a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f54107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.instamart.api.b f54108d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartDiscoveryStoreManager$getStoreWithoutSourceOfTruth$1(d dVar, in.swiggy.android.instamart.api.b bVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.f54107c = dVar;
        this.f54108d = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        InstamartDiscoveryStoreManager$getStoreWithoutSourceOfTruth$1 instamartDiscoveryStoreManager$getStoreWithoutSourceOfTruth$1 = new InstamartDiscoveryStoreManager$getStoreWithoutSourceOfTruth$1(this.f54107c, this.f54108d, dVar);
        instamartDiscoveryStoreManager$getStoreWithoutSourceOfTruth$1.b = obj;
        return instamartDiscoveryStoreManager$getStoreWithoutSourceOfTruth$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartDiscoveryStoreManager$getStoreWithoutSourceOfTruth$1) create((in.swiggy.android.instamart.models.f) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.instamart.models.f fVar = (in.swiggy.android.instamart.models.f) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f54106a;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        this.b = null;
        this.f54106a = 1;
        kotlinx.coroutines.flow.g gVarB = this.f54107c.b(this.f54108d, fVar);
        return gVarB == coroutineSingletons ? coroutineSingletons : gVarB;
    }
}
