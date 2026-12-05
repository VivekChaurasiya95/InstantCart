package in.swiggy.android.tejas.feature.otpverification;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements b {

    @NotNull
    private final IOtpVerificationApi otpVerificationApi;

    public d(IOtpVerificationApi iOtpVerificationApi) {
        this.otpVerificationApi = iOtpVerificationApi;
    }

    @Override // in.swiggy.android.tejas.feature.otpverification.b
    public final Object getCallVerificationStatus(kotlin.coroutines.d dVar) {
        return this.otpVerificationApi.getCallVerificationStatusV3(dVar);
    }

    @Override // in.swiggy.android.tejas.feature.otpverification.b
    public final Object initiateCallVerification(a aVar, kotlin.coroutines.d dVar) {
        return this.otpVerificationApi.initiateCallVerificationV3(aVar, dVar);
    }

    @Override // in.swiggy.android.tejas.feature.otpverification.b
    public final Object requestWhatsappOtp(a aVar, kotlin.coroutines.d dVar) {
        return this.otpVerificationApi.requestWhatsappOtpV3(aVar, dVar);
    }
}
