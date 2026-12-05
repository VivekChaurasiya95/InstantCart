package in.swiggy.android.tejas.payment;

import com.newrelic.agent.android.util.Constants;
import com.payu.threedsbase.constants.APIConstants;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.tejas.api.models.c;
import in.swiggy.android.tejas.commons.api.models.a;
import in.swiggy.android.tejas.commons.api.models.b;
import in.swiggy.android.tejas.payment.model.createorder.e;
import in.swiggy.android.tejas.payment.model.juspaywallet.JuspayAuthTokenV2Response;
import io.reactivex.d;
import java.util.Map;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.HTTP;
import retrofit2.http.Header;
import retrofit2.http.HeaderMap;
import retrofit2.http.POST;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;
import retrofit2.http.Url;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J9\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00040\u00030\u00022\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\bH'¢\u0006\u0004\b\f\u0010\rJ{\u0010\u0014\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00040\u00130\u00030\u00022\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0016\b\u0001\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f2\u0016\b\u0001\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f2\u0016\b\u0001\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u000fH'¢\u0006\u0004\b\u0014\u0010\u0015J\u0081\u0001\u0010\u0017\u001a \u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0004\u0012\u0004\u0012\u00020\u000b0\u00160\u00030\u00022\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0016\b\u0001\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f2\u0016\b\u0001\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f2\u0016\b\u0001\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u000fH'¢\u0006\u0004\b\u0017\u0010\u0015J{\u0010\u0018\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00040\u00130\u00030\u00022\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0016\b\u0001\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f2\u0016\b\u0001\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f2\u0016\b\u0001\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u000fH'¢\u0006\u0004\b\u0018\u0010\u0015J\u0081\u0001\u0010\u0019\u001a \u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0004\u0012\u0004\u0012\u00020\u000b0\u00160\u00030\u00022\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0016\b\u0001\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f2\u0016\b\u0001\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f2\u0016\b\u0001\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u000fH'¢\u0006\u0004\b\u0019\u0010\u0015J%\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00030\u00022\b\b\u0001\u0010\u001b\u001a\u00020\u001aH'¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00030\u00022\n\b\u0001\u0010\u001f\u001a\u0004\u0018\u00010\bH'¢\u0006\u0004\b \u0010!J!\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u00040\u00030\u0002H'¢\u0006\u0004\b#\u0010\u0007J%\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u00030\u00022\b\b\u0001\u0010\t\u001a\u00020\bH'¢\u0006\u0004\b%\u0010!J+\u0010(\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u00040\u00030\u00022\b\b\u0001\u0010&\u001a\u00020\bH'¢\u0006\u0004\b(\u0010!J!\u0010*\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0\u00040\u00030\u0002H'¢\u0006\u0004\b*\u0010\u0007¨\u0006+À\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/payment/IPaymentApi;", "", "Lio/reactivex/d;", "Lretrofit2/Response;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/payment/model/paytm/a;", "checkPaytmBalance", "()Lio/reactivex/d;", "", "orderId", "retryAttempt", "Lin/swiggy/android/tejas/payment/model/placeorder/d;", "confirmOrder", "(Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/d;", PaymentConstants.URL, "", "queryParams", "headers", Constants.SessionReplay.OFFLINE_KEY_BODY, "Lin/swiggy/android/tejas/api/models/b;", "postOrderConfirmation", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)Lio/reactivex/d;", "Lin/swiggy/android/tejas/api/models/c;", "postOrderConfirmationV2", "getOrderConfirmation", "getOrderConfirmationV2", "Lin/swiggy/android/tejas/payment/model/juspay/a;", "card", "Lin/swiggy/android/tejas/commons/api/models/b;", "deleteCard", "(Lin/swiggy/android/tejas/payment/model/juspay/a;)Lio/reactivex/d;", "vpa", "deleteSavedVpa", "(Ljava/lang/String;)Lio/reactivex/d;", "Lin/swiggy/android/tejas/payment/model/paytm/b;", "paytmSSOToken", "Lin/swiggy/android/tejas/payment/model/createorder/e;", "getOrderByJobIdDaily", "tenant", "Lin/swiggy/android/tejas/payment/model/juspaywallet/JuspayAuthTokenV2Response;", "getAuthTokenForJuspayV2", "Lin/swiggy/android/tejas/payment/model/paytm/c;", "isPaytmPostPaidLinked", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IPaymentApi {
    @GET("api/v1/user/paytmwallet/check_balance")
    @NotNull
    d<Response<a<in.swiggy.android.tejas.payment.model.paytm.a>>> checkPaytmBalance();

    @POST("api/v2/order/confirm")
    @NotNull
    d<Response<a<in.swiggy.android.tejas.payment.model.placeorder.d>>> confirmOrder(@Query("order_id") String orderId, @Query("retry_attempt") String retryAttempt);

    @POST("api/v1/cards/juspay")
    @NotNull
    d<Response<b>> deleteCard(@Body @NotNull in.swiggy.android.tejas.payment.model.juspay.a card);

    @DELETE("payment/presentation/api/v1/upi/delete")
    @NotNull
    d<Response<b>> deleteSavedVpa(@Query("vpa") String vpa);

    @GET("/payment/presentation/api/juspaywallets/v2/getCustomerAuthToken")
    @NotNull
    d<Response<a<JuspayAuthTokenV2Response>>> getAuthTokenForJuspayV2(@Header("tenant") @NotNull String tenant);

    @GET("/daily/orderpl/v1/get")
    @NotNull
    d<Response<e>> getOrderByJobIdDaily(@NotNull @Query("orderId") String orderId);

    @NotNull
    @HTTP(hasBody = true, method = APIConstants.HTTP_REQUEST_TYPE_GET)
    d<Response<in.swiggy.android.tejas.api.models.b<a<in.swiggy.android.tejas.payment.model.placeorder.d>>>> getOrderConfirmation(@Url String url, @QueryMap Map<String, String> queryParams, @HeaderMap Map<String, String> headers, @Body Map<String, String> body);

    @NotNull
    @HTTP(hasBody = true, method = APIConstants.HTTP_REQUEST_TYPE_GET)
    d<Response<c<a<in.swiggy.android.tejas.payment.model.placeorder.d>, in.swiggy.android.tejas.payment.model.placeorder.d>>> getOrderConfirmationV2(@Url String url, @QueryMap Map<String, String> queryParams, @HeaderMap Map<String, String> headers, @Body Map<String, String> body);

    @GET("api/paylater/paytm/v1/isLinked")
    @NotNull
    d<Response<a<in.swiggy.android.tejas.payment.model.paytm.c>>> isPaytmPostPaidLinked();

    @GET("api/v1/user/paytmwallet/sso_token")
    @NotNull
    d<Response<a<in.swiggy.android.tejas.payment.model.paytm.b>>> paytmSSOToken();

    @NotNull
    @HTTP(hasBody = true, method = APIConstants.HTTP_REQUEST_TYPE_POST)
    d<Response<in.swiggy.android.tejas.api.models.b<a<in.swiggy.android.tejas.payment.model.placeorder.d>>>> postOrderConfirmation(@Url String url, @QueryMap Map<String, String> queryParams, @HeaderMap Map<String, String> headers, @Body Map<String, String> body);

    @NotNull
    @HTTP(hasBody = true, method = APIConstants.HTTP_REQUEST_TYPE_POST)
    d<Response<c<a<in.swiggy.android.tejas.payment.model.placeorder.d>, in.swiggy.android.tejas.payment.model.placeorder.d>>> postOrderConfirmationV2(@Url String url, @QueryMap Map<String, String> queryParams, @HeaderMap Map<String, String> headers, @Body Map<String, String> body);
}
