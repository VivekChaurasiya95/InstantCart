package in.swiggy.android.tejas.apiServices;

import in.swiggy.android.tejas.oldapi.network.responses.h0;
import java.util.Map;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.HeaderMap;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes.dex */
public interface a {
    @GET("user/v1/transactions/refunds/active/count")
    io.reactivex.d<in.swiggy.android.tejas.commons.api.models.a<in.swiggy.android.tejas.oldapi.models.refund.a>> a();

    @GET(in.swiggy.android.tejas.utils.c.GET_SINGLE_ORDER_API)
    kotlinx.coroutines.flow.g<in.swiggy.android.tejas.commons.api.models.a<h0>> b(@Query("order_id") String str);

    @DELETE("api/v2/cart/client/flush")
    io.reactivex.d<in.swiggy.android.tejas.commons.api.models.b> c(@HeaderMap Map<String, String> map);
}
