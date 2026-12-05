package in.swiggy.android.tejas.feature.otpverification;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements b {

    @NotNull
    private final IOtpVerificationApi otpVerificationApi;

    public c(IOtpVerificationApi iOtpVerificationApi) {
        this.otpVerificationApi = iOtpVerificationApi;
    }

    @Override // in.swiggy.android.tejas.feature.otpverification.b
    public final Object getCallVerificationStatus(kotlin.coroutines.d dVar) {
        return this.otpVerificationApi.getCallVerificationStatus(dVar);
    }

    @Override // in.swiggy.android.tejas.feature.otpverification.b
    public final Object initiateCallVerification(a aVar, kotlin.coroutines.d dVar) {
        return this.otpVerificationApi.initiateCallVerification(aVar, dVar);
    }

    @Override // in.swiggy.android.tejas.feature.otpverification.b
    public final Object requestWhatsappOtp(a aVar, kotlin.coroutines.d dVar) {
        return this.otpVerificationApi.requestWhatsappOtp(aVar, dVar);
    }
}
