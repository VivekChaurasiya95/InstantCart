package in.swiggy.android.referral;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class p implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62643a;
    public final /* synthetic */ ReferralSearchActivity b;

    public /* synthetic */ p(ReferralSearchActivity referralSearchActivity, int i2) {
        this.f62643a = i2;
        this.b = referralSearchActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.analytics.gtm.c cVarT;
        in.swiggy.android.analytics.interfaces.a aVar;
        in.swiggy.android.analytics.gtm.c cVarG;
        in.swiggy.android.analytics.interfaces.a aVar2;
        int i2 = this.f62643a;
        ReferralSearchActivity referralSearchActivity = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.commons.utils.contextservice.c cVar = referralSearchActivity.f62525k;
                if (cVar != null) {
                    return ((in.swiggy.android.commons.utils.contextservice.b) cVar).u().z();
                }
                Intrinsics.l("contextService");
                throw null;
            case 1:
                int i3 = ReferralSearchActivity.A;
                in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar = referralSearchActivity.C0().f62588a;
                in.swiggy.android.analytics.interfaces.a aVar3 = bVar.f39164a;
                if (aVar3 != null && (cVarT = aVar3.t("search-referral-landing", "click-search-bar", "", 9999)) != null && (aVar = bVar.f39164a) != null) {
                    aVar.d(cVarT);
                }
                return Unit.f87273a;
            case 2:
                int i4 = ReferralSearchActivity.A;
                referralSearchActivity.finish();
                return Unit.f87273a;
            default:
                int i5 = ReferralSearchActivity.A;
                in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar2 = referralSearchActivity.C0().f62588a;
                in.swiggy.android.analytics.interfaces.a aVar4 = bVar2.f39164a;
                if (aVar4 != null && (cVarG = aVar4.g("search-referral-landing", "impression-search-bar", "-", "-")) != null && (aVar2 = bVar2.f39164a) != null) {
                    aVar2.a(cVarG);
                }
                return Unit.f87273a;
        }
    }
}
