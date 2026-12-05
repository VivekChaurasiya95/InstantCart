package in.swiggy.android.tejas.apiServices;

import in.swiggy.android.deeplinks.processor.DynamicWidgetProcessor;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes7.dex */
public interface c {
    @GET("api/v1/dash/oms/order/history")
    io.reactivex.d<in.swiggy.android.tejas.commons.api.models.a<in.swiggy.android.tejas.oldapi.network.responses.orderhistory.e>> a(@Query(DynamicWidgetProcessor.QUERY_PARAM_ORDER_TYPE) String str, @Query("count") int i2, @Query("from_time") long j2);
}
