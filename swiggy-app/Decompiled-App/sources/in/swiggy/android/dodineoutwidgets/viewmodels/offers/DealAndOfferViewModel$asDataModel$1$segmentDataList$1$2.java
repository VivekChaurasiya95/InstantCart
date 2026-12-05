package in.swiggy.android.dodineoutwidgets.viewmodels.offers;

import in.swiggy.android.tejas.commons.feature.dineout.offers.model.DayWiseOfferInfo;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.OffersTab;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.SegmentInfo;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.TabsOfferInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DealAndOfferViewModel$asDataModel$1$segmentDataList$1$2 extends FunctionReferenceImpl implements Function2<String, String, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        Object next;
        TabsOfferInfo tabsOfferInfo;
        List<OffersTab> offersTab;
        in.swiggy.android.analytics.gtm.c cVarA;
        String str = (String) obj;
        String str2 = (String) obj2;
        str.getClass();
        str2.getClass();
        d dVar = (d) this.receiver;
        dVar.getClass();
        dVar.A = str2;
        Iterator<T> it = dVar.f46816a.getData().getDayWiseOfferInfo().iterator();
        do {
            obj3 = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((DayWiseOfferInfo) next).getSegment().getId(), str));
        DayWiseOfferInfo dayWiseOfferInfo = (DayWiseOfferInfo) next;
        if (dayWiseOfferInfo != null && (tabsOfferInfo = dayWiseOfferInfo.getTabsOfferInfo()) != null && (offersTab = tabsOfferInfo.getOffersTab()) != null) {
            for (Object obj4 : offersTab) {
                if (Intrinsics.e(((OffersTab) obj4).getTabInfo().getId(), str2)) {
                    obj3 = obj4;
                    break;
                }
            }
            OffersTab offersTab2 = (OffersTab) obj3;
            if (offersTab2 != null) {
                SegmentInfo tabInfo = offersTab2.getTabInfo();
                a aVarC = dVar.c();
                tabInfo.getClass();
                AnalyticsData analytics = tabInfo.getAnalytics();
                if (analytics != null && (cVarA = aVarC.b.a(analytics)) != null) {
                    aVarC.f46813a.d(cVarA);
                }
            }
        }
        return Unit.f87273a;
    }
}
