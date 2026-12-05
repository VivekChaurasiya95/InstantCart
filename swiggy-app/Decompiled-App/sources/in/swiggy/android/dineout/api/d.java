package in.swiggy.android.dineout.api;

import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import com.swiggy.presentation.dinersone.v1.GetBillResponse;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.tejas.network.utils.k;
import in.swiggy.android.tejas.network.utils.l;
import kotlin.Metadata;
import kotlinx.coroutines.flow.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001Jq\u0010\u000f\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000bj\b\u0012\u0004\u0012\u00020\r`\u000e2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\n\u001a\u00020\tH'¢\u0006\u0004\b\u000f\u0010\u0010Jq\u0010\u0011\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000bj\b\u0012\u0004\u0012\u00020\r`\u000e2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\n\u001a\u00020\tH'¢\u0006\u0004\b\u0011\u0010\u0010J9\u0010\u0017\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\f0\u000bj\b\u0012\u0004\u0012\u00020\u0016`\u000e2\b\b\u0001\u0010\u0013\u001a\u00020\u00122\b\b\u0001\u0010\u0015\u001a\u00020\u0014H'¢\u0006\u0004\b\u0017\u0010\u0018J9\u0010\u0019\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\f0\u000bj\b\u0012\u0004\u0012\u00020\u0016`\u000e2\b\b\u0001\u0010\u0013\u001a\u00020\u00122\b\b\u0001\u0010\u0015\u001a\u00020\u0014H'¢\u0006\u0004\b\u0019\u0010\u0018¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/dineout/api/d;", "", "", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "subPage", "source", DineoutDigitalMenuDeeplinkProcessor.EXTRA_TABLE_ID, "parentOrderId", "scenesOrderId", "Lin/swiggy/android/tejas/feature/common/a;", in.swiggy.android.tejas.feature.landing.d.COMMON_HEADERS_KEY, "Lkotlinx/coroutines/flow/g;", "Lretrofit2/Response;", "Lcom/swiggy/gandalf/widgets/v2/Response;", "Lin/swiggy/android/tejas/api/ProtoResponseFlow;", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/feature/common/a;)Lkotlinx/coroutines/flow/g;", "b", "", "isNewRequest", "Lin/swiggy/android/dineout/api/a;", "requestBody", "Lcom/swiggy/presentation/dinersone/v1/GetBillResponse;", "a", "(ZLin/swiggy/android/dineout/api/a;)Lkotlinx/coroutines/flow/g;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "dineout-api"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface d {
    @k
    @POST("/api/v2/view/getBill/proto")
    @NotNull
    g<Response<GetBillResponse>> a(@Query("isNewRequest") boolean isNewRequest, @Body @NotNull a requestBody);

    @POST("/api/v1/dinersone-restaurant/json")
    @l
    @NotNull
    g<Response<com.swiggy.gandalf.widgets.v2.Response>> b(@NotNull @Query(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID) String restaurantId, @NotNull @Query("subPage") String subPage, @NotNull @Query("source") String source, @Query(DineoutDigitalMenuDeeplinkProcessor.EXTRA_TABLE_ID) String tableId, @Query("parentOrderId") String parentOrderId, @Query("scenesOrderId") String scenesOrderId, @Header(in.swiggy.android.tejas.feature.landing.d.COMMON_HEADERS_KEY) @NotNull in.swiggy.android.tejas.feature.common.a commonHeaders);

    @k
    @POST("/api/v1/dinersone-restaurant")
    @NotNull
    g<Response<com.swiggy.gandalf.widgets.v2.Response>> c(@NotNull @Query(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID) String restaurantId, @NotNull @Query("subPage") String subPage, @NotNull @Query("source") String source, @Query(DineoutDigitalMenuDeeplinkProcessor.EXTRA_TABLE_ID) String tableId, @Query("parentOrderId") String parentOrderId, @Query("scenesOrderId") String scenesOrderId, @Header(in.swiggy.android.tejas.feature.landing.d.COMMON_HEADERS_KEY) @NotNull in.swiggy.android.tejas.feature.common.a commonHeaders);

    @POST("/api/v2/view/getBill/json")
    @l
    @NotNull
    g<Response<GetBillResponse>> d(@Query("isNewRequest") boolean isNewRequest, @Body @NotNull a requestBody);
}
