package in.swiggy.android.dodigitalmenu.api;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import com.swiggy.presentation.dinersone.v1.ResponseWithCta;
import com.swiggy.presentation.dinersone.v1.VerifyPinResponse;
import com.swiggy.presentation.dinersone.v2.DigitalMenuConfigResponse;
import com.swiggy.presentation.dinersone.v2.DigitalMenuUserSessionConfigResponse;
import com.swiggy.presentation.dinersone.v2.UpdateDigitalMenuUserConsentResponse;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.dodigitalmenu.model.request.CrossSellRequestBody;
import in.swiggy.android.dodigitalmenu.model.request.QrScanRequestBody;
import in.swiggy.android.dodigitalmenu.model.request.QuickActionRequestBody;
import in.swiggy.android.dodigitalmenu.model.request.TablePinRequestBody;
import in.swiggy.android.dodigitalmenu.model.request.UpdateUserConsentRequestBody;
import in.swiggy.android.dodigitalmenu.model.request.UserSessionConfigClaimRequestBody;
import in.swiggy.android.dodigitalmenu.model.request.VerifyPinRequestBody;
import in.swiggy.android.tejas.network.utils.k;
import in.swiggy.android.tejas.network.utils.l;
import kotlin.Metadata;
import kotlinx.coroutines.flow.g;
import okhttp3.ResponseBody;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001JI\u0010\u000b\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007j\b\u0012\u0004\u0012\u00020\t`\n2\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005H'¢\u0006\u0004\b\u000b\u0010\fJI\u0010\r\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007j\b\u0012\u0004\u0012\u00020\t`\n2\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005H'¢\u0006\u0004\b\r\u0010\fJQ\u0010\u000f\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007j\b\u0012\u0004\u0012\u00020\t`\n2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u000e\u001a\u00020\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005H'¢\u0006\u0004\b\u000f\u0010\u0010JQ\u0010\u0011\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007j\b\u0012\u0004\u0012\u00020\t`\n2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u000e\u001a\u00020\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005H'¢\u0006\u0004\b\u0011\u0010\u0010J1\u0010\u0013\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\b0\u0007j\b\u0012\u0004\u0012\u00020\u0012`\n2\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u0015\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\b0\u0007j\b\u0012\u0004\u0012\u00020\u0012`\n2\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\u0015\u0010\u0014JC\u0010\u001a\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\b0\u0007j\b\u0012\u0004\u0012\u00020\u0019`\n2\b\b\u0001\u0010\u0016\u001a\u00020\u00022\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0018\u001a\u00020\u0017H'¢\u0006\u0004\b\u001a\u0010\u001bJC\u0010\u001c\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\b0\u0007j\b\u0012\u0004\u0012\u00020\u0019`\n2\b\b\u0001\u0010\u0016\u001a\u00020\u00022\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0018\u001a\u00020\u0017H'¢\u0006\u0004\b\u001c\u0010\u001bJC\u0010\u001f\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\b0\u0007j\b\u0012\u0004\u0012\u00020\u001e`\n2\b\b\u0001\u0010\u0016\u001a\u00020\u00022\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0018\u001a\u00020\u001dH'¢\u0006\u0004\b\u001f\u0010 JC\u0010!\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\b0\u0007j\b\u0012\u0004\u0012\u00020\u001e`\n2\b\b\u0001\u0010\u0016\u001a\u00020\u00022\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0018\u001a\u00020\u001dH'¢\u0006\u0004\b!\u0010 J/\u0010$\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\b0\u0007j\b\u0012\u0004\u0012\u00020#`\n2\b\b\u0001\u0010\u0018\u001a\u00020\"H'¢\u0006\u0004\b$\u0010%J/\u0010&\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\b0\u0007j\b\u0012\u0004\u0012\u00020#`\n2\b\b\u0001\u0010\u0018\u001a\u00020\"H'¢\u0006\u0004\b&\u0010%J/\u0010)\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\b0\u0007j\b\u0012\u0004\u0012\u00020(`\n2\b\b\u0001\u0010\u0018\u001a\u00020'H'¢\u0006\u0004\b)\u0010*J/\u0010+\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\b0\u0007j\b\u0012\u0004\u0012\u00020(`\n2\b\b\u0001\u0010\u0018\u001a\u00020'H'¢\u0006\u0004\b+\u0010*J/\u0010-\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\b0\u0007j\b\u0012\u0004\u0012\u00020(`\n2\b\b\u0001\u0010\u0018\u001a\u00020,H'¢\u0006\u0004\b-\u0010.J/\u0010/\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\b0\u0007j\b\u0012\u0004\u0012\u00020(`\n2\b\b\u0001\u0010\u0018\u001a\u00020,H'¢\u0006\u0004\b/\u0010.J/\u00102\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u0002010\b0\u0007j\b\u0012\u0004\u0012\u000201`\n2\b\b\u0001\u0010\u0018\u001a\u000200H'¢\u0006\u0004\b2\u00103J/\u00104\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u0002010\b0\u0007j\b\u0012\u0004\u0012\u000201`\n2\b\b\u0001\u0010\u0018\u001a\u000200H'¢\u0006\u0004\b4\u00103JC\u00108\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007j\b\u0012\u0004\u0012\u00020\t`\n2\b\b\u0001\u00105\u001a\u00020\u00022\b\b\u0001\u00106\u001a\u00020\u00022\b\b\u0001\u0010\u0018\u001a\u000207H'¢\u0006\u0004\b8\u00109JC\u0010:\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007j\b\u0012\u0004\u0012\u00020\t`\n2\b\b\u0001\u00105\u001a\u00020\u00022\b\b\u0001\u00106\u001a\u00020\u00022\b\b\u0001\u0010\u0018\u001a\u000207H'¢\u0006\u0004\b:\u00109¨\u0006;À\u0006\u0003"}, d2 = {"Lin/swiggy/android/dodigitalmenu/api/b;", "", "", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, DineoutDigitalMenuDeeplinkProcessor.EXTRA_TABLE_ID, "", "consentLDA", "Lkotlinx/coroutines/flow/g;", "Lretrofit2/Response;", "Lcom/swiggy/gandalf/widgets/v2/Response;", "Lin/swiggy/android/tejas/api/ProtoResponseFlow;", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lkotlinx/coroutines/flow/g;", "f", "restaurantId1", "l", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lkotlinx/coroutines/flow/g;", "c", "Lcom/swiggy/presentation/dinersone/v2/DigitalMenuConfigResponse;", "h", "(Ljava/lang/String;)Lkotlinx/coroutines/flow/g;", "e", AnalyticsAttribute.USER_ID_ATTRIBUTE, "Lin/swiggy/android/dodigitalmenu/model/request/UserSessionConfigClaimRequestBody;", "requestBody", "Lcom/swiggy/presentation/dinersone/v2/DigitalMenuUserSessionConfigResponse;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/dodigitalmenu/model/request/UserSessionConfigClaimRequestBody;)Lkotlinx/coroutines/flow/g;", "a", "Lin/swiggy/android/dodigitalmenu/model/request/UpdateUserConsentRequestBody;", "Lcom/swiggy/presentation/dinersone/v2/UpdateDigitalMenuUserConsentResponse;", "o", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/dodigitalmenu/model/request/UpdateUserConsentRequestBody;)Lkotlinx/coroutines/flow/g;", "t", "Lin/swiggy/android/dodigitalmenu/model/request/QrScanRequestBody;", "Lokhttp3/ResponseBody;", "n", "(Lin/swiggy/android/dodigitalmenu/model/request/QrScanRequestBody;)Lkotlinx/coroutines/flow/g;", "p", "Lin/swiggy/android/dodigitalmenu/model/request/QuickActionRequestBody;", "Lcom/swiggy/presentation/dinersone/v1/ResponseWithCta;", "q", "(Lin/swiggy/android/dodigitalmenu/model/request/QuickActionRequestBody;)Lkotlinx/coroutines/flow/g;", "k", "Lin/swiggy/android/dodigitalmenu/model/request/TablePinRequestBody;", "i", "(Lin/swiggy/android/dodigitalmenu/model/request/TablePinRequestBody;)Lkotlinx/coroutines/flow/g;", "r", "Lin/swiggy/android/dodigitalmenu/model/request/VerifyPinRequestBody;", "Lcom/swiggy/presentation/dinersone/v1/VerifyPinResponse;", "s", "(Lin/swiggy/android/dodigitalmenu/model/request/VerifyPinRequestBody;)Lkotlinx/coroutines/flow/g;", "m", "lat", "lng", "Lin/swiggy/android/dodigitalmenu/model/request/CrossSellRequestBody;", "g", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/dodigitalmenu/model/request/CrossSellRequestBody;)Lkotlinx/coroutines/flow/g;", "j", "do-digital-menu"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface b {
    @POST("/api/v1/digital-menu/user-session-configs/claim/json")
    @l
    @NotNull
    g<Response<DigitalMenuUserSessionConfigResponse>> a(@Header(AnalyticsAttribute.USER_ID_ATTRIBUTE) @NotNull String userId, @NotNull @Query(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID) String restaurantId, @Body @NotNull UserSessionConfigClaimRequestBody requestBody);

    @k
    @GET("/api/dinersone/useronboarding")
    @NotNull
    g<Response<com.swiggy.gandalf.widgets.v2.Response>> b(@Query(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID) String restaurantId, @Query(DineoutDigitalMenuDeeplinkProcessor.EXTRA_TABLE_ID) String tableId, @Query("consentLDA") Boolean consentLDA);

    @GET("/api/v1/entity/ENTITY_DINEOUT_MENU/{restaurantId}/json")
    @l
    @NotNull
    g<Response<com.swiggy.gandalf.widgets.v2.Response>> c(@Path(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID) @NotNull String restaurantId, @NotNull @Query(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID) String restaurantId1, @Query(DineoutDigitalMenuDeeplinkProcessor.EXTRA_TABLE_ID) String tableId, @Query("consentLDA") Boolean consentLDA);

    @k
    @POST("/api/v1/digital-menu/user-session-configs/claim")
    @NotNull
    g<Response<DigitalMenuUserSessionConfigResponse>> d(@Header(AnalyticsAttribute.USER_ID_ATTRIBUTE) @NotNull String userId, @NotNull @Query(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID) String restaurantId, @Body @NotNull UserSessionConfigClaimRequestBody requestBody);

    @GET("/api/v1/digital-menu/config/json")
    @l
    @NotNull
    g<Response<DigitalMenuConfigResponse>> e(@Query(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID) String restaurantId);

    @GET("/api/dinersone/useronboarding/json")
    @l
    @NotNull
    g<Response<com.swiggy.gandalf.widgets.v2.Response>> f(@Query(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID) String restaurantId, @Query(DineoutDigitalMenuDeeplinkProcessor.EXTRA_TABLE_ID) String tableId, @Query("consentLDA") Boolean consentLDA);

    @k
    @POST("/api/v1/layout-section/CROSS_SELL_DINEOUT")
    @NotNull
    g<Response<com.swiggy.gandalf.widgets.v2.Response>> g(@NotNull @Query("lat") String lat, @NotNull @Query("lng") String lng, @Body @NotNull CrossSellRequestBody requestBody);

    @k
    @GET("/api/v1/digital-menu/config")
    @NotNull
    g<Response<DigitalMenuConfigResponse>> h(@Query(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID) String restaurantId);

    @k
    @POST("/api/v2/view/pin/proto")
    @NotNull
    g<Response<ResponseWithCta>> i(@Body @NotNull TablePinRequestBody requestBody);

    @POST("/api/v1/json/layout-section/CROSS_SELL_DINEOUT")
    @l
    @NotNull
    g<Response<com.swiggy.gandalf.widgets.v2.Response>> j(@NotNull @Query("lat") String lat, @NotNull @Query("lng") String lng, @Body @NotNull CrossSellRequestBody requestBody);

    @POST("/api/v1/quickActions/submit/json")
    @l
    @NotNull
    g<Response<ResponseWithCta>> k(@Body @NotNull QuickActionRequestBody requestBody);

    @k
    @GET("/api/v1/entity/ENTITY_DINEOUT_MENU/{restaurantId}")
    @NotNull
    g<Response<com.swiggy.gandalf.widgets.v2.Response>> l(@Path(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID) @NotNull String restaurantId, @NotNull @Query(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID) String restaurantId1, @Query(DineoutDigitalMenuDeeplinkProcessor.EXTRA_TABLE_ID) String tableId, @Query("consentLDA") Boolean consentLDA);

    @POST("/api/v2/view/verify-pin/json")
    @l
    @NotNull
    g<Response<VerifyPinResponse>> m(@Body @NotNull VerifyPinRequestBody requestBody);

    @k
    @POST("/api/v1/digital-menu/qr-scan")
    @NotNull
    g<Response<ResponseBody>> n(@Body @NotNull QrScanRequestBody requestBody);

    @k
    @PUT("/api/v1/digital-menu/user-session-configs/consent")
    @NotNull
    g<Response<UpdateDigitalMenuUserConsentResponse>> o(@Header(AnalyticsAttribute.USER_ID_ATTRIBUTE) @NotNull String userId, @NotNull @Query(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID) String restaurantId, @Body @NotNull UpdateUserConsentRequestBody requestBody);

    @POST("/api/v1/digital-menu/qr-scan/json")
    @l
    @NotNull
    g<Response<ResponseBody>> p(@Body @NotNull QrScanRequestBody requestBody);

    @k
    @POST("/api/v1/quickActions/submit/proto")
    @NotNull
    g<Response<ResponseWithCta>> q(@Body @NotNull QuickActionRequestBody requestBody);

    @POST("/api/v2/view/pin/json")
    @l
    @NotNull
    g<Response<ResponseWithCta>> r(@Body @NotNull TablePinRequestBody requestBody);

    @k
    @POST("/api/v2/view/verify-pin/proto")
    @NotNull
    g<Response<VerifyPinResponse>> s(@Body @NotNull VerifyPinRequestBody requestBody);

    @PUT("/api/v1/digital-menu/user-session-configs/consent/json")
    @l
    @NotNull
    g<Response<UpdateDigitalMenuUserConsentResponse>> t(@Header(AnalyticsAttribute.USER_ID_ATTRIBUTE) @NotNull String userId, @NotNull @Query(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID) String restaurantId, @Body @NotNull UpdateUserConsentRequestBody requestBody);
}
