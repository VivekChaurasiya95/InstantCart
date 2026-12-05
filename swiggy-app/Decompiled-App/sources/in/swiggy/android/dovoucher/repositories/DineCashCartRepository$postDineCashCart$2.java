package in.swiggy.android.dovoucher.repositories;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import defpackage.e;
import in.swiggy.android.repositories.saveablecontexts.f;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.DinersCartPayLoad;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.DinersOrderPayload;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.PaymentInfo;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.k;
import kotlin.l;
import kotlinx.coroutines.d0;
import org.bouncycastle.crypto.params.SkeinParameters;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.dovoucher.repositories.DineCashCartRepository$postDineCashCart$2", f = "DineCashCartRepository.kt", l = {SkeinParameters.PARAM_TYPE_MESSAGE, 62}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Lkotlin/Result;", "Lcom/google/gson/JsonObject;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lkotlin/Result;"}, k = 3, mv = {2, 2, 0})
final class DineCashCartRepository$postDineCashCart$2 extends SuspendLambda implements Function2<d0, d<? super Result<? extends JsonObject>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47393a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DinersCartPayLoad f47394c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineCashCartRepository$postDineCashCart$2(a aVar, DinersCartPayLoad dinersCartPayLoad, d dVar) {
        super(2, dVar);
        this.b = aVar;
        this.f47394c = dinersCartPayLoad;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new DineCashCartRepository$postDineCashCart$2(this.b, this.f47394c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DineCashCartRepository$postDineCashCart$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0092, code lost:
    
        if (r9 == r2) goto L28;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        JsonElement jsonElement;
        JsonElement jsonElement2;
        a aVar = this.b;
        in.swiggy.android.dineout.api.c cVar = aVar.f47395a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f47393a;
        if (i2 == 0) {
            l.b(obj);
            this.f47393a = 1;
            obj = cVar.a(this.f47394c, this);
            if (obj != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            l.b(obj);
        } else {
            if (i2 != 2) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        Response response = (Response) obj;
        if (!response.isSuccessful()) {
            k kVar = Result.b;
            return new Result(new Result.Failure(new IllegalStateException(androidx.camera.camera2.internal.l.i(response.code(), "Dinecash order post failed with code "))));
        }
        JsonObject jsonObject = (JsonObject) response.body();
        if (jsonObject != null && (jsonElement2 = jsonObject.get("data")) != null && !jsonElement2.isJsonNull() && jsonElement2.isJsonObject()) {
            return new Result(jsonObject);
        }
        k kVar2 = Result.b;
        return new Result(new Result.Failure(new IllegalStateException("Dinecash order response missing data")));
        Response response2 = (Response) obj;
        if (!response2.isSuccessful()) {
            k kVar3 = Result.b;
            return new Result(new Result.Failure(new IllegalStateException(androidx.camera.camera2.internal.l.i(response2.code(), "Dinecash cart post failed with code "))));
        }
        JsonObject jsonObject2 = (JsonObject) response2.body();
        if (jsonObject2 == null || (jsonElement = jsonObject2.get("data")) == null || jsonElement.isJsonNull() || !jsonElement.isJsonObject()) {
            k kVar4 = Result.b;
            return new Result(new Result.Failure(new IllegalStateException("Dinecash cart response missing data")));
        }
        DinersOrderPayload dinersOrderPayload = new DinersOrderPayload("PRE_PAYMENT", "Swiggy", new PaymentInfo(((f) aVar.f47396c).t(), "DINE_CASH_PAYMENT", "ORDER"));
        this.f47393a = 2;
        obj = cVar.b("DEAL_TICKET_PURCHASE", dinersOrderPayload, this);
    }
}
