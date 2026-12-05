package in.swiggy.android.tejas.feature.otpverification;

import in.swiggy.android.tejas.oldapi.network.responses.m0;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\b\u001a\u00020\u0002H§@¢\u0006\u0004\b\t\u0010\u0007J\u001c\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u0004H§@¢\u0006\u0004\b\f\u0010\rJ \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u000e\u0010\u0007J \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\b\u001a\u00020\u0002H§@¢\u0006\u0004\b\u000f\u0010\u0007J\u001c\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u0004H§@¢\u0006\u0004\b\u0010\u0010\r¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/otpverification/IOtpVerificationApi;", "", "Lin/swiggy/android/tejas/feature/otpverification/a;", "whatsappOtpRequestData", "Lretrofit2/Response;", "Lin/swiggy/android/tejas/commons/api/models/b;", "requestWhatsappOtp", "(Lin/swiggy/android/tejas/feature/otpverification/a;Lkotlin/coroutines/d;)Ljava/lang/Object;", "callVerificationRequestData", "initiateCallVerification", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/oldapi/network/responses/m0;", "getCallVerificationStatus", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "requestWhatsappOtpV3", "initiateCallVerificationV3", "getCallVerificationStatusV3", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IOtpVerificationApi {
    @POST("api/v1/app/login/call_verification_status")
    Object getCallVerificationStatus(@NotNull kotlin.coroutines.d<? super Response<in.swiggy.android.tejas.commons.api.models.a<m0>>> dVar);

    @POST("api/v3/app/login/call_verification_status")
    Object getCallVerificationStatusV3(@NotNull kotlin.coroutines.d<? super Response<in.swiggy.android.tejas.commons.api.models.a<m0>>> dVar);

    @POST("api/v2/app/request_call_verification")
    Object initiateCallVerification(@Body @NotNull a aVar, @NotNull kotlin.coroutines.d<? super Response<in.swiggy.android.tejas.commons.api.models.b>> dVar);

    @POST("api/v3/app/request_call_verification")
    Object initiateCallVerificationV3(@Body @NotNull a aVar, @NotNull kotlin.coroutines.d<? super Response<in.swiggy.android.tejas.commons.api.models.b>> dVar);

    @POST("api/v2/app/whatsapp_otp")
    Object requestWhatsappOtp(@Body @NotNull a aVar, @NotNull kotlin.coroutines.d<? super Response<in.swiggy.android.tejas.commons.api.models.b>> dVar);

    @POST("api/v3/app/whatsapp_otp")
    Object requestWhatsappOtpV3(@Body @NotNull a aVar, @NotNull kotlin.coroutines.d<? super Response<in.swiggy.android.tejas.commons.api.models.b>> dVar);
}
