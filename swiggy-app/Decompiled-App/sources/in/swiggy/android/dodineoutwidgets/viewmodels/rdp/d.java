package in.swiggy.android.dodineoutwidgets.viewmodels.rdp;

import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.TextInfoWidgetData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46874a;
    public final /* synthetic */ e b;

    public /* synthetic */ d(e eVar, int i2) {
        this.f46874a = i2;
        this.b = eVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String type;
        Integer position;
        int i2 = this.f46874a;
        e eVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.analytics.interfaces.a aVarK0 = eVar.K0();
                AnalyticsData analyticsData = eVar.b;
                eVar.K0().a(aVarK0.f(eVar.f46876c, analyticsData != null ? analyticsData.getScreenName() : null, "location_details_see_more", analyticsData != null ? analyticsData.getValue() : null, ""));
                return Unit.f87273a;
            default:
                TextInfoWidgetData textInfoWidgetData = eVar.f46875a;
                AnalyticsData analyticsData2 = eVar.b;
                k kVar = eVar.f46882i;
                if (kVar == null) {
                    Intrinsics.l("clickActionDelegate");
                    throw null;
                }
                CTA cta = textInfoWidgetData.getCta();
                if (cta == null || (type = cta.getType()) == null) {
                    type = CTAData.TYPE_MAPS_DIRECTION;
                }
                CTA cta2 = textInfoWidgetData.getCta();
                k.v(kVar, type, cta2 != null ? cta2.getLink() : null, null, 4);
                eVar.K0().d(eVar.K0().t(analyticsData2 != null ? analyticsData2.getScreenName() : null, analyticsData2 != null ? analyticsData2.getClickObjectName() : null, analyticsData2 != null ? analyticsData2.getValue() : null, (analyticsData2 == null || (position = analyticsData2.getPosition()) == null) ? -1 : position.intValue()));
                return Unit.f87273a;
        }
    }
}
