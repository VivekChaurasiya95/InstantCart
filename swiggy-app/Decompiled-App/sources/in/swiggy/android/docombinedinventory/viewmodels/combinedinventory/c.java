package in.swiggy.android.docombinedinventory.viewmodels.combinedinventory;

import com.google.firebase.analytics.FirebaseAnalytics;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.DealDateInfoInternal;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.CombinedInventoryDisplayType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.b0;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.adapter.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45762a;
    public final /* synthetic */ a b;

    public /* synthetic */ c(a aVar, int i2) {
        this.f45762a = i2;
        this.b = aVar;
    }

    @Override // in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.adapter.e
    public final void a(boolean z) {
        Integer position;
        switch (this.f45762a) {
            case 0:
                d dVar = (d) this.b;
                if (!z) {
                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a aVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.b;
                    String strC = in.swiggy.android.tejas.commons.utils.a.a().c(p0.e(new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, dVar.f45764e), new Pair("defaultSelection", p0.e(new Pair("invStatus", aVar != null ? Integer.valueOf(aVar.f82514d) : null), new Pair("date", aVar != null ? aVar.b : null), new Pair(FirebaseAnalytics.Param.DISCOUNT, aVar != null ? aVar.f82513c : null)))));
                    strC.getClass();
                    AnalyticsData analyticsData = dVar.f45766g;
                    a.K0(dVar, strC, (analyticsData == null || (position = analyticsData.getPosition()) == null) ? 9999 : position.intValue(), "when-visiting-dropdown-click", null, 8);
                } else {
                    a.K0(dVar, d.M0(dVar), 0, "guest-counter-dropdown-click", null, 10);
                }
                break;
        }
    }

    @Override // in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.adapter.e
    public final void b(int i2) {
        int i3 = this.f45762a;
        a aVar = this.b;
        switch (i3) {
            case 0:
                d dVar = (d) aVar;
                List<DealDateInfoInternal> dates = dVar.f45763d.getData().getDealTimingInfo().getData().getDates();
                ArrayList arrayList = new ArrayList(b0.q(dates, 10));
                for (DealDateInfoInternal dealDateInfoInternal : dates) {
                    arrayList.add(p0.e(new Pair("invStatus", Integer.valueOf(dealDateInfoInternal.getAvailableInventoryCount())), new Pair("date", dealDateInfoInternal.getDate()), new Pair(FirebaseAnalytics.Param.DISCOUNT, dealDateInfoInternal.getSubtext()), new Pair("soldOutFlag", Boolean.valueOf(dealDateInfoInternal.getAvailableInventoryCount() <= 0))));
                }
                String strC = in.swiggy.android.tejas.commons.utils.a.a().c(p0.e(new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, dVar.f45764e), new Pair("Source", dVar.f45765f), new Pair("slotDate", arrayList)));
                strC.getClass();
                a.I0(dVar, strC, i2, "when-visiting-dropdown-item-view", null, 8);
                break;
            default:
                f fVar = (f) aVar;
                if (fVar.f45783m != CombinedInventoryDisplayType.DISPLAY_TYPE_DROPDOWN) {
                    String strC2 = in.swiggy.android.tejas.commons.utils.a.a().c(p0.e(new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, fVar.f45776f)));
                    strC2.getClass();
                    a.I0(fVar, strC2, i2, "when-visiting-scroll", null, 8);
                }
                break;
        }
    }

    private final void c(boolean z) {
    }
}
