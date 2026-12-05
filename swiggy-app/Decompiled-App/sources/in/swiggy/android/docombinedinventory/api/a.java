package in.swiggy.android.docombinedinventory.api;

import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b;
import in.swiggy.android.tejas.network.utils.k;
import in.swiggy.android.tejas.network.utils.l;
import kotlin.Metadata;
import kotlinx.coroutines.flow.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0083\u0001\u0010\u0010\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fj\b\u0012\u0004\u0012\u00020\u000e`\u000f2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u00022\b\b\u0001\u0010\b\u001a\u00020\u00022\b\b\u0001\u0010\t\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\u00022\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\u0010\u0010\u0011J\u0083\u0001\u0010\u0012\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fj\b\u0012\u0004\u0012\u00020\u000e`\u000f2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u00022\b\b\u0001\u0010\b\u001a\u00020\u00022\b\b\u0001\u0010\t\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\u00022\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\u0012\u0010\u0011¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lin/swiggy/android/docombinedinventory/api/a;", "", "", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "date", "subPage", "datesCount", b.LATITUDE, b.LONGITUDE, "referrerId", "referrer", "dineInStartTime", "Lkotlinx/coroutines/flow/g;", "Lretrofit2/Response;", "Lcom/swiggy/gandalf/widgets/v2/Response;", "Lin/swiggy/android/tejas/api/ProtoResponseFlow;", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlinx/coroutines/flow/g;", "a", "do-combined-inventory"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface a {
    @GET("/api/v1/restaurant/{restaurantId}/deal-detail/json")
    @l
    @NotNull
    g<Response<com.swiggy.gandalf.widgets.v2.Response>> a(@Path(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID) @NotNull String restaurantId, @NotNull @Query("date") String date, @NotNull @Query("subPage") String subPage, @Query("datesCount") String datesCount, @NotNull @Query("lat") String latitude, @NotNull @Query("lng") String longitude, @NotNull @Query("referrerId") String referrerId, @NotNull @Query("referrer") String referrer, @Query("dineIn-st") String dineInStartTime);

    @k
    @GET("/api/v1/restaurant/{restaurantId}/deal-detail")
    @NotNull
    g<Response<com.swiggy.gandalf.widgets.v2.Response>> b(@Path(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID) @NotNull String restaurantId, @NotNull @Query("date") String date, @NotNull @Query("subPage") String subPage, @Query("datesCount") String datesCount, @NotNull @Query("lat") String latitude, @NotNull @Query("lng") String longitude, @NotNull @Query("referrerId") String referrerId, @NotNull @Query("referrer") String referrer, @Query("dineIn-st") String dineInStartTime);
}
