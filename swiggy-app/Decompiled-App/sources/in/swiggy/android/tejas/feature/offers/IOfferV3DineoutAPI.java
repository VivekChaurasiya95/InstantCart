package in.swiggy.android.tejas.feature.offers;

import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.tejas.network.utils.k;
import in.swiggy.android.tejas.network.utils.l;
import kotlin.Metadata;
import kotlin.coroutines.d;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001JR\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0007\u001a\u00020\u00052\b\b\u0001\u0010\b\u001a\u00020\u00022\b\b\u0001\u0010\t\u001a\u00020\u0005H§@¢\u0006\u0004\b\f\u0010\rJR\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0007\u001a\u00020\u00052\b\b\u0001\u0010\b\u001a\u00020\u00022\b\b\u0001\u0010\t\u001a\u00020\u0005H§@¢\u0006\u0004\b\u000e\u0010\r¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/offers/IOfferV3DineoutAPI;", "", "", "lat", "lng", "", "sourcePage", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "cartValue", "dealCategory", "Lretrofit2/Response;", "Lcom/swiggy/gandalf/widgets/v2/Response;", "getV3DineoutCouponList", "(DDLjava/lang/String;Ljava/lang/String;DLjava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "getV3DineoutCouponListJSON", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IOfferV3DineoutAPI {
    @k
    @GET("/api/v3/BUSINESS_LINE_DINEOUT/offer")
    Object getV3DineoutCouponList(@Query("lat") double d2, @Query("lng") double d3, @NotNull @Query("source_page") String str, @NotNull @Query(CollectionLinkProcessor.QUERY_PARAM_REST_ID) String str2, @Query("cart_value") double d4, @NotNull @Query("dealCategory") String str3, @NotNull d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    @GET("/api/v3/BUSINESS_LINE_DINEOUT/offer/json")
    @l
    Object getV3DineoutCouponListJSON(@Query("lat") double d2, @Query("lng") double d3, @NotNull @Query("source_page") String str, @NotNull @Query(CollectionLinkProcessor.QUERY_PARAM_REST_ID) String str2, @Query("cart_value") double d4, @NotNull @Query("dealCategory") String str3, @NotNull d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);
}
