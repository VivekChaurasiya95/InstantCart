package in.swiggy.android.tejas.feature.otprequest.repository;

import in.swiggy.android.tejas.feature.otprequest.api.IRequestOtpApi;
import in.swiggy.android.tejas.r;
import kotlinx.coroutines.flow.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b implements a {

    @NotNull
    private final IRequestOtpApi requestOtpApi;

    public b(IRequestOtpApi iRequestOtpApi) {
        this.requestOtpApi = iRequestOtpApi;
    }

    public final n a() {
        return r.d(r.INSTANCE, this.requestOtpApi.fetchCallVerificationStatus(), null, null, null, null, null, 126);
    }

    public final n b(in.swiggy.android.tejas.feature.otprequest.models.a aVar) {
        aVar.getClass();
        return r.d(r.INSTANCE, this.requestOtpApi.requestCallVerification(aVar), null, null, null, null, null, 126);
    }

    public final n c(in.swiggy.android.tejas.feature.otprequest.models.a aVar) {
        aVar.getClass();
        return r.d(r.INSTANCE, this.requestOtpApi.requestSmsOtp(aVar.getMobile()), null, null, null, null, null, 126);
    }

    public final n d(in.swiggy.android.tejas.feature.otprequest.models.a aVar) {
        aVar.getClass();
        return r.d(r.INSTANCE, this.requestOtpApi.requestWhatsappOtp(aVar), null, null, null, null, null, 126);
    }
}
