package in.swiggy.android.instamart.repository;

import com.squareup.wire.ProtoAdapter;
import com.swiggy.instamartgateway.discovery.v1.EvaluatePageResponse;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import okio.ByteString;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.repository.InstamartMndRepository$buildCachedResponseForEvaluatePage$response$1", f = "InstamartMndRepository.kt", l = {280}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*,\u0012(\u0012&\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002 \u0003*\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lretrofit2/Response;", "Lcom/swiggy/instamartgateway/discovery/v1/EvaluatePageResponse;", "kotlin.jvm.PlatformType", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartMndRepository$buildCachedResponseForEvaluatePage$response$1 extends SuspendLambda implements Function2<kotlinx.coroutines.flow.h, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f54053a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ byte[] f54054c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartMndRepository$buildCachedResponseForEvaluatePage$response$1(byte[] bArr, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f54054c = bArr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        InstamartMndRepository$buildCachedResponseForEvaluatePage$response$1 instamartMndRepository$buildCachedResponseForEvaluatePage$response$1 = new InstamartMndRepository$buildCachedResponseForEvaluatePage$response$1(this.f54054c, dVar);
        instamartMndRepository$buildCachedResponseForEvaluatePage$response$1.b = obj;
        return instamartMndRepository$buildCachedResponseForEvaluatePage$response$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartMndRepository$buildCachedResponseForEvaluatePage$response$1) create((kotlinx.coroutines.flow.h) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.flow.h hVar = (kotlinx.coroutines.flow.h) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f54053a;
        if (i2 == 0) {
            l.b(obj);
            ProtoAdapter<EvaluatePageResponse> protoAdapter = EvaluatePageResponse.ADAPTER;
            ByteString byteString = ByteString.f88811d;
            byte[] bArr = this.f54054c;
            Response responseSuccess = Response.success(protoAdapter.decode(com.moengage.core.internal.repository.e.h(0, bArr, bArr.length)));
            this.b = null;
            this.f54053a = 1;
            if (hVar.emit(responseSuccess, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
