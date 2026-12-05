package in.swiggy.android.dodineoutwidgets.viewmodels.offers;

import in.swiggy.android.tejas.commons.feature.dineout.offers.model.DineoutOffer;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f46813a;
    public final in.swiggy.android.doutils.e b;

    public a(in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.doutils.e eVar) {
        aVar.getClass();
        this.f46813a = aVar;
        this.b = eVar;
    }

    public final void a(DineoutOffer dineoutOffer) {
        in.swiggy.android.analytics.gtm.c cVarB;
        AnalyticsData analytics = dineoutOffer.getAnalytics();
        if (analytics == null || (cVarB = this.b.b(analytics)) == null) {
            return;
        }
        this.f46813a.a(cVarB);
    }
}
