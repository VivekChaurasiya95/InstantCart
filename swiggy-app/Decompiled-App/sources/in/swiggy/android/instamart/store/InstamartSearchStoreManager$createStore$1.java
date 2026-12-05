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
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.store.InstamartSearchStoreManager$createStore$1", f = "InstamartSearchStoreManager.kt", l = {178, 179}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lin/swiggy/android/instamart/models/i;", PayU3DS2Constants.KEY, "Lkotlinx/coroutines/flow/g;", "Lretrofit2/Response;", "Lcom/swiggy/instamartgateway/discovery/v1/EvaluatePageResponse;", "<anonymous>", "(Lin/swiggy/android/instamart/models/i;)Lkotlinx/coroutines/flow/g;"}, k = 3, mv = {2, 2, 0})
final class InstamartSearchStoreManager$createStore$1 extends SuspendLambda implements Function2<in.swiggy.android.instamart.models.i, kotlin.coroutines.d<? super kotlinx.coroutines.flow.g<? extends Response<EvaluatePageResponse>>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f54109a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f54110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.instamart.api.b f54111d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartSearchStoreManager$createStore$1(j jVar, in.swiggy.android.instamart.api.b bVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f54110c = jVar;
        this.f54111d = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        InstamartSearchStoreManager$createStore$1 instamartSearchStoreManager$createStore$1 = new InstamartSearchStoreManager$createStore$1(this.f54110c, this.f54111d, dVar);
        instamartSearchStoreManager$createStore$1.b = obj;
        return instamartSearchStoreManager$createStore$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartSearchStoreManager$createStore$1) create((in.swiggy.android.instamart.models.i) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
    
        if (r7 == r1) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Exception {
        in.swiggy.android.instamart.models.i iVar = (in.swiggy.android.instamart.models.i) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f54109a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.b = null;
            this.f54109a = 1;
            obj = this.f54110c.e(this.f54111d, iVar, this);
            if (obj != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        Response response = (Response) obj;
        if (response.isSuccessful()) {
            return new kotlinx.coroutines.flow.j(response, 1);
        }
        throw new Exception(androidx.camera.camera2.internal.l.i(response.code(), "Pre-search cache: non-successful response "));
        this.b = null;
        this.f54109a = 2;
        obj = kotlinx.coroutines.flow.i.k((kotlinx.coroutines.flow.g) obj, this);
    }
}
