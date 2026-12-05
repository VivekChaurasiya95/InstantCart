package in.swiggy.android.referral;

import androidx.appcompat.app.AppCompatActivity;
import com.amazon.identity.auth.device.authorization.AuthorizationResponseParser;
import in.swiggy.android.tejas.commons.feature.referral.model.CompactTrackerItems;
import in.swiggy.android.tejas.commons.feature.referral.model.ErrorContactSyncWidget;
import in.swiggy.android.tejas.commons.feature.referral.model.Items;
import in.swiggy.android.tejas.commons.feature.referral.model.ReferralCompactTracker;
import in.swiggy.android.tejas.commons.feature.referral.model.ReferralListModel;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class k implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62614a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f62615c;

    public /* synthetic */ k(int i2, Object obj, Object obj2) {
        this.f62614a = i2;
        this.b = obj;
        this.f62615c = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.analytics.gtm.c cVarF;
        in.swiggy.android.analytics.interfaces.a aVar;
        String title;
        in.swiggy.android.analytics.gtm.c cVarG;
        in.swiggy.android.analytics.interfaces.a aVar2;
        String title2;
        int i2 = this.f62614a;
        String str = "";
        Object obj = this.f62615c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                l lVar = (l) obj2;
                lVar.getClass();
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                kotlinx.coroutines.n.w(kotlinx.coroutines.n.a(kotlinx.coroutines.scheduling.d.f88225a), null, null, new ReferralContactPermissionHandlerImpl$readPhoneContacts$1((AppCompatActivity) obj, lVar, null), 3);
                break;
            case 1:
                a0 a0Var = (a0) obj2;
                ErrorContactSyncWidget errorContactSyncWidget = (ErrorContactSyncWidget) obj;
                String title3 = errorContactSyncWidget.getTitle();
                String subtitle = errorContactSyncWidget.getSubtitle();
                String strT3 = a0Var.T3();
                in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar = a0Var.f62568a;
                bVar.getClass();
                if (title3 == null) {
                    title3 = "";
                }
                String strB = in.swiggy.android.searchutils.c.b("{}", "error_title", title3);
                if (subtitle == null) {
                    subtitle = "";
                }
                String strD = in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(strB, AuthorizationResponseParser.ERROR_DESCRIPTION, subtitle), "flow_type", strT3 != null ? strT3 : "");
                in.swiggy.android.analytics.interfaces.a aVar3 = bVar.f39164a;
                if (aVar3 != null && (cVarF = aVar3.f(9999, "referral-landing", "impression-error-card", "", strD)) != null && (aVar = bVar.f39164a) != null) {
                    aVar.a(cVarF);
                }
                break;
            case 2:
                a0 a0Var2 = (a0) obj2;
                String title4 = ((Items) obj).getTitle();
                a0Var2.f62568a.f(title4 != null ? title4 : "", a0Var2.T3());
                break;
            case 3:
                a0 a0Var3 = (a0) obj2;
                ReferralListModel referralListModel = (ReferralListModel) obj;
                String ctaText = referralListModel.getCtaText();
                if (ctaText == null) {
                    ctaText = "";
                }
                String title5 = referralListModel.getTitle();
                a0Var3.f62568a.d(ctaText, title5 != null ? title5 : "", a0Var3.T3());
                break;
            case 4:
                l0 l0Var = (l0) obj2;
                String title6 = ((Items) obj).getTitle();
                l0Var.f62568a.f(title6 != null ? title6 : "", l0Var.T3());
                break;
            default:
                ReferralCompactTracker referralCompactTracker = (ReferralCompactTracker) obj2;
                l0 l0Var2 = (l0) obj;
                CompactTrackerItems compactTrackerItems = (CompactTrackerItems) CollectionsKt.W(0, referralCompactTracker.getItems());
                if (compactTrackerItems == null || (title = compactTrackerItems.getTitle()) == null) {
                    title = "";
                }
                CompactTrackerItems compactTrackerItems2 = (CompactTrackerItems) CollectionsKt.W(1, referralCompactTracker.getItems());
                if (compactTrackerItems2 != null && (title2 = compactTrackerItems2.getTitle()) != null) {
                    str = title2;
                }
                in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar2 = l0Var2.f62568a;
                bVar2.getClass();
                String strD2 = in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.b("{}", "active-earn", title), "lifetime-earn", str);
                in.swiggy.android.analytics.interfaces.a aVar4 = bVar2.f39164a;
                if (aVar4 != null && (cVarG = aVar4.g("referral-landing", "impression-referral-scorecard", strD2, "-")) != null && (aVar2 = bVar2.f39164a) != null) {
                    aVar2.a(cVarG);
                }
                break;
        }
        return Unit.f87273a;
    }
}
