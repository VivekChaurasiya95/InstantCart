package in.swiggy.android.tejas.feature.referral.repository;

import in.swiggy.android.tejas.feature.referral.api.IReferralApi;
import in.swiggy.android.tejas.r;
import kotlinx.coroutines.flow.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements d {

    @NotNull
    private final IReferralApi iReferralApi;

    public c(IReferralApi iReferralApi) {
        this.iReferralApi = iReferralApi;
    }

    public final n a() {
        return r.d(r.INSTANCE, this.iReferralApi.checkReferralEligibility(), null, null, null, null, null, 126);
    }
}
