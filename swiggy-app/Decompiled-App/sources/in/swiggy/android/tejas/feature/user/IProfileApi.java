package in.swiggy.android.tejas.feature.user;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.swiggy.android.tejas.oldapi.network.responses.m0;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001JS\u0010\r\u001a\u001e\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\bj\b\u0012\u0004\u0012\u00020\u000b`\f2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0007\u001a\u00020\u0002H'¢\u0006\u0004\b\r\u0010\u000eJS\u0010\u000f\u001a\u001e\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\bj\b\u0012\u0004\u0012\u00020\u000b`\f2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0007\u001a\u00020\u0002H'¢\u0006\u0004\b\u000f\u0010\u000eJ5\u0010\u0013\u001a\u001e\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\n0\t0\bj\b\u0012\u0004\u0012\u00020\u0012`\f2\b\b\u0001\u0010\u0011\u001a\u00020\u0010H'¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0016\u001a\u001e\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\n0\t0\bj\b\u0012\u0004\u0012\u00020\u0015`\fH'¢\u0006\u0004\b\u0016\u0010\u0017J5\u0010\u001a\u001a\u001e\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\n0\t0\bj\b\u0012\u0004\u0012\u00020\u0015`\f2\b\b\u0001\u0010\u0019\u001a\u00020\u0018H'¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/user/IProfileApi;", "", "", AnalyticsAttribute.DEVICE_MANUFACTURER_ATTRIBUTE, "deviceModelName", "", "silentSession", "isSuper", "Lkotlinx/coroutines/flow/g;", "Lretrofit2/Response;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/oldapi/network/responses/m0;", "Lin/swiggy/android/tejas/api/RetroResponseFlow;", "refreshProfileV4", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)Lkotlinx/coroutines/flow/g;", "refreshProfile", "Lin/swiggy/android/tejas/feature/user/f;", "manageConsentRequest", "Lin/swiggy/android/tejas/feature/user/g;", "manageConsent", "(Lin/swiggy/android/tejas/feature/user/f;)Lkotlinx/coroutines/flow/g;", "Lin/swiggy/android/tejas/commons/api/models/b;", "deleteUserCheck", "()Lkotlinx/coroutines/flow/g;", "Lin/swiggy/android/tejas/feature/user/i;", "otpVerifyRequest", "deleteUser", "(Lin/swiggy/android/tejas/feature/user/i;)Lkotlinx/coroutines/flow/g;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IProfileApi {
    @POST("/api/v1/delete/user")
    @NotNull
    kotlinx.coroutines.flow.g<Response<in.swiggy.android.tejas.commons.api.models.a<in.swiggy.android.tejas.commons.api.models.b>>> deleteUser(@Body @NotNull i otpVerifyRequest);

    @GET("/api/v1/delete/user_check")
    @NotNull
    kotlinx.coroutines.flow.g<Response<in.swiggy.android.tejas.commons.api.models.a<in.swiggy.android.tejas.commons.api.models.b>>> deleteUserCheck();

    @POST("/api/v1/user/manage_consent")
    @NotNull
    kotlinx.coroutines.flow.g<Response<in.swiggy.android.tejas.commons.api.models.a<g>>> manageConsent(@Body @NotNull f manageConsentRequest);

    @GET("api/v3/user/profile")
    @NotNull
    kotlinx.coroutines.flow.g<Response<in.swiggy.android.tejas.commons.api.models.a<m0>>> refreshProfile(@Header("manufacturer") @NotNull String deviceManufacturer, @Header("model-name") @NotNull String deviceModelName, @Query("silentSession") boolean silentSession, @NotNull @Query("optionalKeys") String isSuper);

    @GET("api/v4/user/profile")
    @NotNull
    kotlinx.coroutines.flow.g<Response<in.swiggy.android.tejas.commons.api.models.a<m0>>> refreshProfileV4(@Header("manufacturer") @NotNull String deviceManufacturer, @Header("model-name") @NotNull String deviceModelName, @Query("silentSession") boolean silentSession, @NotNull @Query("optionalKeys") String isSuper);
}
