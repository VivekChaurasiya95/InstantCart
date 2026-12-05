package in.swiggy.android.dodineoutwidgets.databinding;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46547a;
    public in.swiggy.android.dodineoutwidgets.viewmodels.offers.details.c b;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f46547a) {
            case 0:
                in.swiggy.android.dodineoutwidgets.viewmodels.offers.details.c cVar = this.b;
                if (cVar.R3().f46831e != null) {
                    in.swiggy.android.listingkit.interfaces.k.v(cVar.f46841f, "deeplink", cVar.R3().f46831e, null, 4);
                }
                cVar.f46844i.setValue(Boolean.TRUE);
                break;
            case 1:
                in.swiggy.android.dodineoutwidgets.viewmodels.offers.details.c cVar2 = this.b;
                AnalyticsData analyticsData = cVar2.R3().f46836j;
                if (analyticsData != null) {
                    in.swiggy.android.dodineoutwidgets.viewmodels.offers.a aVar = cVar2.f46842g;
                    aVar.getClass();
                    in.swiggy.android.analytics.gtm.c cVarA = aVar.b.a(AnalyticsData.copy$default(analyticsData, null, null, null, null, "offer_halfcard_cross", null, null, null, 239, null));
                    if (cVarA != null) {
                        aVar.f46813a.d(cVarA);
                    }
                }
                cVar2.f46844i.setValue(Boolean.TRUE);
                break;
            default:
                this.b.f46844i.setValue(Boolean.TRUE);
                break;
        }
        return null;
    }
}
