package in.swiggy.android.tejas.feature.referral.repository;

import in.swiggy.android.tejas.feature.referral.api.IReferralApi;
import in.swiggy.android.tejas.r;
import kotlinx.coroutines.flow.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements g {

    @NotNull
    private final IReferralApi referralApi;

    public h(IReferralApi iReferralApi) {
        this.referralApi = iReferralApi;
    }

    public final n a(String str) {
        str.getClass();
        return r.d(r.INSTANCE, this.referralApi.renewExpiryCoupon(str), null, null, null, null, null, 126);
    }
}
