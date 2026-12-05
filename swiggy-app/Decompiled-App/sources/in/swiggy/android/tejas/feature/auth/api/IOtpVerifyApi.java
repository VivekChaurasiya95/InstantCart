package in.swiggy.android.tejas.feature.auth.api;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.util.Constants;
import in.swiggy.android.tejas.commons.api.models.a;
import in.swiggy.android.tejas.feature.auth.models.c;
import in.swiggy.android.tejas.oldapi.network.responses.m0;
import kotlin.Metadata;
import kotlinx.coroutines.flow.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001JS\u0010\r\u001a\u001e\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\bj\b\u0012\u0004\u0012\u00020\u000b`\f2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0007\u001a\u00020\u0002H'¢\u0006\u0004\b\r\u0010\u000eJS\u0010\u000f\u001a\u001e\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\bj\b\u0012\u0004\u0012\u00020\u000b`\f2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0007\u001a\u00020\u0002H'¢\u0006\u0004\b\u000f\u0010\u000e¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/auth/api/IOtpVerifyApi;", "", "", AnalyticsAttribute.DEVICE_MANUFACTURER_ATTRIBUTE, "deviceModelName", "Lin/swiggy/android/tejas/feature/auth/models/c;", Constants.SessionReplay.OFFLINE_KEY_BODY, "otpSource", "Lkotlinx/coroutines/flow/g;", "Lretrofit2/Response;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/oldapi/network/responses/m0;", "Lin/swiggy/android/tejas/api/RetroResponseFlow;", "verifyOtp", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/feature/auth/models/c;Ljava/lang/String;)Lkotlinx/coroutines/flow/g;", "verifyOtpV3", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IOtpVerifyApi {
    @POST("api/v2/app/login/verify")
    @NotNull
    g<Response<a<m0>>> verifyOtp(@Header("manufacturer") @NotNull String deviceManufacturer, @Header("model-name") @NotNull String deviceModelName, @Body @NotNull c body, @NotNull @Query("otp_source") String otpSource);

    @POST("api/v3/app/login/verify")
    @NotNull
    g<Response<a<m0>>> verifyOtpV3(@Header("manufacturer") @NotNull String deviceManufacturer, @Header("model-name") @NotNull String deviceModelName, @Body @NotNull c body, @NotNull @Query("otp_source") String otpSource);
}
