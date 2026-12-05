package in.swiggy.android.tejas.feature.referral.repository;

import in.swiggy.android.tejas.feature.referral.api.IReferralApi;
import in.swiggy.android.tejas.r;
import kotlinx.coroutines.flow.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements e {

    @NotNull
    private final IReferralApi referralApi;

    public f(IReferralApi iReferralApi) {
        this.referralApi = iReferralApi;
    }

    public final n a(in.swiggy.android.tejas.feature.referral.model.d dVar) {
        dVar.getClass();
        return r.d(r.INSTANCE, this.referralApi.getReferralLandingScreenDataForContactSync(dVar.a(), dVar.b()), null, null, null, null, null, 126);
    }

    public final n b(in.swiggy.android.tejas.feature.referral.model.c cVar) {
        cVar.getClass();
        return r.d(r.INSTANCE, this.referralApi.postPhoneNoRequestForContactSync(cVar), null, null, null, null, null, 126);
    }
}
