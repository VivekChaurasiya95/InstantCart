package in.swiggy.android.tejas.feature.otprequest.api;

import com.newrelic.agent.android.util.Constants;
import in.swiggy.android.tejas.commons.api.models.a;
import in.swiggy.android.tejas.commons.api.models.b;
import in.swiggy.android.tejas.oldapi.network.responses.m0;
import kotlin.Metadata;
import kotlinx.coroutines.flow.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0001\u0010\n\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0001\u0010\r\u001a\u00020\tH'¢\u0006\u0004\b\u000e\u0010\fJ+\u0010\u0012\u001a\u001e\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0010`\u0011H'¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/otprequest/api/IRequestOtpApi;", "", "", Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE, "Lkotlinx/coroutines/flow/g;", "Lretrofit2/Response;", "Lin/swiggy/android/tejas/commons/api/models/b;", "requestSmsOtp", "(Ljava/lang/String;)Lkotlinx/coroutines/flow/g;", "Lin/swiggy/android/tejas/feature/otprequest/models/a;", "requestWhatsappOtpData", "requestWhatsappOtp", "(Lin/swiggy/android/tejas/feature/otprequest/models/a;)Lkotlinx/coroutines/flow/g;", "requestCallVerificationRequestData", "requestCallVerification", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/oldapi/network/responses/m0;", "Lin/swiggy/android/tejas/api/RetroResponseFlow;", "fetchCallVerificationStatus", "()Lkotlinx/coroutines/flow/g;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IRequestOtpApi {
    @POST("api/v3/app/login/call_verification_status")
    @NotNull
    g<Response<a<m0>>> fetchCallVerificationStatus();

    @POST("api/v3/app/request_call_verification")
    @NotNull
    g<Response<b>> requestCallVerification(@Body @NotNull in.swiggy.android.tejas.feature.otprequest.models.a requestCallVerificationRequestData);

    @GET("api/v3/app/sms_otp")
    @NotNull
    g<Response<b>> requestSmsOtp(@NotNull @Query(Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE) String mobile);

    @POST("api/v3/app/whatsapp_otp")
    @NotNull
    g<Response<b>> requestWhatsappOtp(@Body @NotNull in.swiggy.android.tejas.feature.otprequest.models.a requestWhatsappOtpData);
}
