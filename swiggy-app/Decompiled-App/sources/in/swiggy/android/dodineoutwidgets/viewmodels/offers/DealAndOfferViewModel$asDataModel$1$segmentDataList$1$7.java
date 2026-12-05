package in.swiggy.android.dodineoutwidgets.viewmodels.offers;

import in.swiggy.android.tejas.commons.feature.dineout.offers.model.DayWiseOfferInfo;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.DineoutOffer;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.OffersInfo;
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
final /* synthetic */ class DealAndOfferViewModel$asDataModel$1$segmentDataList$1$7 extends FunctionReferenceImpl implements Function2<String, String, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        DineoutOffer dineoutOffer;
        Object next;
        OffersInfo dineCashInfo;
        List<DineoutOffer> offers;
        Object obj3;
        String str = (String) obj;
        String str2 = (String) obj2;
        str.getClass();
        str2.getClass();
        d dVar = (d) this.receiver;
        if (dVar.y) {
            Iterator<T> it = dVar.f46816a.getData().getDayWiseOfferInfo().iterator();
            do {
                dineoutOffer = null;
                obj3 = null;
                dineoutOffer = null;
                dineoutOffer = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.e(((DayWiseOfferInfo) next).getSegment().getId(), str));
            DayWiseOfferInfo dayWiseOfferInfo = (DayWiseOfferInfo) next;
            if (dayWiseOfferInfo != null && (dineCashInfo = dayWiseOfferInfo.getDineCashInfo()) != null && (offers = dineCashInfo.getOffers()) != null) {
                for (Object obj4 : offers) {
                    if (Intrinsics.e(((DineoutOffer) obj4).getId(), str2)) {
                        obj3 = obj4;
                        break;
                    }
                }
                dineoutOffer = (DineoutOffer) obj3;
            }
            if (dineoutOffer != null) {
                dVar.c().a(dineoutOffer);
            }
        }
        return Unit.f87273a;
    }
}
