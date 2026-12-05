package in.swiggy.android.tejas.feature.order.refund.api;

import in.swiggy.android.tejas.commons.api.models.b;
import io.reactivex.t;
import java.util.Map;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.PATCH;
import retrofit2.http.Path;
import retrofit2.http.QueryMap;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J+\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\b\u0010\tJ1\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00050\u00042\u0014\b\u0001\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\nH'¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/order/refund/api/IRefundDetailsApi;", "", "", "orderId", "Lio/reactivex/t;", "Lretrofit2/Response;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/feature/order/refund/a;", "getRefundDetails", "(Ljava/lang/String;)Lio/reactivex/t;", "", "request", "Lin/swiggy/android/tejas/commons/api/models/b;", "updateRefundFeedback", "(Ljava/util/Map;)Lio/reactivex/t;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IRefundDetailsApi {
    @GET("checkout-service/external/order/{orderId}/refundStatus")
    @NotNull
    t<Response<in.swiggy.android.tejas.commons.api.models.a<in.swiggy.android.tejas.feature.order.refund.a>>> getRefundDetails(@Path("orderId") @NotNull String orderId);

    @PATCH("user/v1/transactions/refunds/ack")
    @NotNull
    t<Response<b>> updateRefundFeedback(@QueryMap @NotNull Map<String, String> request);
}
