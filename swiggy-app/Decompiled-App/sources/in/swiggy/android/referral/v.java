package in.swiggy.android.referral;

import in.swiggy.android.tejas.commons.feature.referral.model.Cta;
import in.swiggy.android.tejas.commons.feature.referral.model.SwiggyMoneyContactSynWidget;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class v implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62672a;
    public final /* synthetic */ a0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SwiggyMoneyContactSynWidget f62673c;

    public /* synthetic */ v(a0 a0Var, SwiggyMoneyContactSynWidget swiggyMoneyContactSynWidget, int i2) {
        this.f62672a = i2;
        this.b = a0Var;
        this.f62673c = swiggyMoneyContactSynWidget;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String title;
        in.swiggy.android.analytics.gtm.c cVarF;
        in.swiggy.android.analytics.interfaces.a aVar;
        String title2;
        in.swiggy.android.analytics.gtm.c cVarF2;
        in.swiggy.android.analytics.interfaces.a aVar2;
        int i2 = this.f62672a;
        SwiggyMoneyContactSynWidget swiggyMoneyContactSynWidget = this.f62673c;
        a0 a0Var = this.b;
        switch (i2) {
            case 0:
                int successfulReferrals = swiggyMoneyContactSynWidget.getSuccessfulReferrals();
                int totalReferrals = swiggyMoneyContactSynWidget.getTotalReferrals();
                String balance = swiggyMoneyContactSynWidget.getBalance();
                if (balance == null) {
                    balance = "";
                }
                Cta cta = swiggyMoneyContactSynWidget.getCta();
                if (cta == null || (title = cta.getTitle()) == null) {
                    title = "";
                }
                String strT3 = a0Var.T3();
                in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar = a0Var.f62568a;
                bVar.getClass();
                String strD = in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.b(in.swiggy.android.searchutils.c.c(totalReferrals, in.swiggy.android.searchutils.c.c(successfulReferrals, in.swiggy.android.searchutils.c.b("{}", "total_rewards", balance), "successful_referrals"), "total_referrals"), "click_type", title), "flow_type", strT3 != null ? strT3 : "");
                in.swiggy.android.analytics.interfaces.a aVar3 = bVar.f39164a;
                if (aVar3 != null && (cVarF = aVar3.f(9999, "referral-landing", "click-link-referral-card", "-", strD)) != null && (aVar = bVar.f39164a) != null) {
                    aVar.d(cVarF);
                }
                break;
            default:
                int successfulReferrals2 = swiggyMoneyContactSynWidget.getSuccessfulReferrals();
                int totalReferrals2 = swiggyMoneyContactSynWidget.getTotalReferrals();
                String balance2 = swiggyMoneyContactSynWidget.getBalance();
                if (balance2 == null) {
                    balance2 = "";
                }
                Cta cta2 = swiggyMoneyContactSynWidget.getCta();
                if (cta2 == null || (title2 = cta2.getTitle()) == null) {
                    title2 = "";
                }
                String strT4 = a0Var.T3();
                in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar2 = a0Var.f62568a;
                bVar2.getClass();
                String strD2 = in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.b(in.swiggy.android.searchutils.c.c(totalReferrals2, in.swiggy.android.searchutils.c.c(successfulReferrals2, in.swiggy.android.searchutils.c.b("{}", "total_rewards", balance2), "successful_referrals"), "total_referrals"), "cta", title2), "flow_type", strT4 != null ? strT4 : "");
                in.swiggy.android.analytics.interfaces.a aVar4 = bVar2.f39164a;
                if (aVar4 != null && (cVarF2 = aVar4.f(9999, "referral-landing", "impression-referral-card", "-", strD2)) != null && (aVar2 = bVar2.f39164a) != null) {
                    aVar2.a(cVarF2);
                }
                break;
        }
        return Unit.f87273a;
    }
}
