package in.swiggy.android.dodineoutwidgets.viewmodels.offers;

import in.swiggy.android.tejas.commons.feature.dineout.offers.model.DayWiseOfferInfo;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.SegmentInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DealAndOfferViewModel$asDataModel$1$segmentDataList$1$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object next;
        in.swiggy.android.analytics.gtm.c cVarB;
        String str = (String) obj;
        str.getClass();
        d dVar = (d) this.receiver;
        dVar.getClass();
        Iterator<T> it = dVar.f46816a.getData().getDayWiseOfferInfo().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((DayWiseOfferInfo) next).getSegment().getId(), str));
        DayWiseOfferInfo dayWiseOfferInfo = (DayWiseOfferInfo) next;
        if (dayWiseOfferInfo != null) {
            SegmentInfo segment = dayWiseOfferInfo.getSegment();
            a aVarC = dVar.c();
            segment.getClass();
            AnalyticsData analytics = segment.getAnalytics();
            if (analytics != null && (cVarB = aVarC.b.b(analytics)) != null) {
                aVarC.f46813a.a(cVarB);
            }
        }
        return Unit.f87273a;
    }
}
