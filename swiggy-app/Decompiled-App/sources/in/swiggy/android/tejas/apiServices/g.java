package in.swiggy.android.tejas.apiServices;

import in.swiggy.android.tejas.oldapi.models.help.k;
import in.swiggy.android.tejas.oldapi.network.requests.l;
import in.swiggy.android.tejas.oldapi.network.responses.n;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes7.dex */
public interface g {
    @GET("api/v2/help/conversations")
    io.reactivex.d<n<in.swiggy.android.tejas.oldapi.models.help.d>> a(@Query("offset") int i2, @Query("limit") int i3, @Query("status") String str);

    @GET("api/v2/help/issues/order")
    io.reactivex.d<n<k>> b(@Query("orderId") String str);

    @GET("api/v3/help/conversations")
    io.reactivex.d<in.swiggy.android.tejas.commons.api.models.a<in.swiggy.android.tejas.feature.chathead.models.b>> c(@Query("conversationStatus") String str);

    @POST("api/v2/ratings/create")
    io.reactivex.d<in.swiggy.android.tejas.commons.api.models.b> d(@Body l lVar);
}
