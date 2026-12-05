package in.swiggy.android.tejas.payment;

import in.swiggy.android.tejas.commons.api.models.b;
import in.swiggy.android.tejas.payment.model.createorder.e;
import in.swiggy.android.tejas.payment.model.placeorder.f;
import io.reactivex.d;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00050\u00042\b\b\u0001\u0010\n\u001a\u00020\tH'¢\u0006\u0004\b\f\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/payment/IDashPaymentApi;", "", "", "id", "Lio/reactivex/d;", "Lretrofit2/Response;", "Lin/swiggy/android/tejas/payment/model/createorder/e;", "getOrderByJobId", "(Ljava/lang/String;)Lio/reactivex/d;", "Lin/swiggy/android/tejas/payment/model/placeorder/f;", "postableObject", "Lin/swiggy/android/tejas/commons/api/models/b;", "makeConfirmPayment", "(Lin/swiggy/android/tejas/payment/model/placeorder/f;)Lio/reactivex/d;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IDashPaymentApi {
    @GET("/api/v1/dash/oms/order/{orderJobId}/context/ORDER_JOB")
    @NotNull
    d<Response<e>> getOrderByJobId(@Path("orderJobId") @NotNull String id);

    @POST("/api/v1/payment/presentation/client/callback/confirmTransaction")
    @NotNull
    d<Response<b>> makeConfirmPayment(@Body @NotNull f postableObject);
}
