package in.swiggy.android.compose.instamart.giftcard.orders.data;

import com.swiggy.gandalf.widgets.v2.FailureResponse;
import com.swiggy.instamartgateway.discovery.v1.EvaluatePageResponse;
import java.io.IOException;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.a0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import kotlin.text.StringsKt;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends in.swiggy.android.tejas.coroutineUtils.g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final List f33380c = a0.j(404, 210);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f33381a;
    public final e b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(f fVar, e eVar) {
        super(0);
        fVar.getClass();
        this.f33381a = fVar;
        this.b = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // in.swiggy.android.tejas.coroutineUtils.g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Serializable a(a aVar, ContinuationImpl continuationImpl) throws IOException, GetGiftCardOrdersUseCase$NoOrdersException {
        GetGiftCardOrdersUseCase$execute$1 getGiftCardOrdersUseCase$execute$1;
        if (continuationImpl instanceof GetGiftCardOrdersUseCase$execute$1) {
            getGiftCardOrdersUseCase$execute$1 = (GetGiftCardOrdersUseCase$execute$1) continuationImpl;
            int i2 = getGiftCardOrdersUseCase$execute$1.f33378c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                getGiftCardOrdersUseCase$execute$1.f33378c = i2 - Integer.MIN_VALUE;
            } else {
                getGiftCardOrdersUseCase$execute$1 = new GetGiftCardOrdersUseCase$execute$1(this, continuationImpl);
            }
        } else {
            getGiftCardOrdersUseCase$execute$1 = new GetGiftCardOrdersUseCase$execute$1(this, continuationImpl);
        }
        Object objA = getGiftCardOrdersUseCase$execute$1.f33377a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = getGiftCardOrdersUseCase$execute$1.f33378c;
        if (i3 == 0) {
            l.b(objA);
            String str = aVar.f33379a;
            if (StringsKt.T(str)) {
                str = null;
            }
            String str2 = aVar.b;
            getGiftCardOrdersUseCase$execute$1.f33378c = 1;
            objA = this.f33381a.a(str, str2, getGiftCardOrdersUseCase$execute$1);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objA);
        }
        Response response = (Response) objA;
        if (response.code() == 404) {
            throw new GetGiftCardOrdersUseCase$NoOrdersException();
        }
        ResponseBody responseBody = (ResponseBody) response.body();
        if (!response.isSuccessful() || responseBody == null) {
            defpackage.e.f("Failed to load gift card orders");
            return null;
        }
        String strString = responseBody.string();
        e eVar = this.b;
        eVar.getClass();
        strString.getClass();
        EvaluatePageResponse evaluatePageResponse = (EvaluatePageResponse) eVar.f33390a.getAdapter(EvaluatePageResponse.class).fromJson(strString);
        if (evaluatePageResponse == null) {
            evaluatePageResponse = new EvaluatePageResponse(null, null, null, null, null, null, null, null, 255, null);
        }
        FailureResponse failure = evaluatePageResponse.getFailure();
        if (failure == null || failure.getError_code() != 210) {
            return evaluatePageResponse;
        }
        throw new GetGiftCardOrdersUseCase$NoOrdersException();
    }
}
