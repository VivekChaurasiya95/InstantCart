package in.swiggy.android.tejas.feature.order.history;

import in.swiggy.android.deeplinks.processor.DynamicWidgetProcessor;
import in.swiggy.android.tejas.network.utils.l;
import io.reactivex.t;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004H'¢\u0006\u0004\b\t\u0010\nJ;\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\b\b\u0001\u0010\u000b\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u0004H'¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/order/history/IOrderHistoryJsonAPI;", "", "", "size", "", "lastOrderId", "Lio/reactivex/t;", "Lretrofit2/Response;", "Lcom/swiggy/gandalf/widgets/v2/Response;", "getOrderHistory", "(ILjava/lang/String;)Lio/reactivex/t;", "orderType", "lastOrderTimestamp", "getGiftingOrderHistory", "(Ljava/lang/String;ILjava/lang/String;)Lio/reactivex/t;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IOrderHistoryJsonAPI {
    @GET("api/v1/json/account/orders")
    @l
    @NotNull
    t<Response<com.swiggy.gandalf.widgets.v2.Response>> getGiftingOrderHistory(@NotNull @Query(DynamicWidgetProcessor.QUERY_PARAM_ORDER_TYPE) String orderType, @Query("order_count") int size, @Query("last_order_timestamp") String lastOrderTimestamp);

    @GET("api/v1/json/account/orders")
    @l
    @NotNull
    t<Response<com.swiggy.gandalf.widgets.v2.Response>> getOrderHistory(@Query("order_count") int size, @Query("order_id") String lastOrderId);
}
