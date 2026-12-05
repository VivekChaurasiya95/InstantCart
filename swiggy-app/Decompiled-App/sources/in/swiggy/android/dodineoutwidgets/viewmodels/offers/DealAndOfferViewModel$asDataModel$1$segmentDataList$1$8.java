package in.swiggy.android.dodineoutwidgets.viewmodels.offers;

import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.DayWiseOfferInfo;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.OffersInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.widgets.model.NudgeData;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DealAndOfferViewModel$asDataModel$1$segmentDataList$1$8 extends FunctionReferenceImpl implements Function1<String, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        NudgeData nudge;
        String screenName;
        String clickObjectName;
        String value;
        String str = (String) obj;
        str.getClass();
        d dVar = (d) this.receiver;
        dVar.getClass();
        dVar.I1(null);
        dVar.z = true;
        k kVar = dVar.f46823i;
        if (kVar == null) {
            Intrinsics.l("clickActionDelegate");
            throw null;
        }
        k.v(kVar, "deeplink", str, null, 4);
        Iterator<T> it = dVar.f46816a.getData().getDayWiseOfferInfo().iterator();
        do {
            if (!it.hasNext()) {
                nudge = null;
                break;
            }
            DayWiseOfferInfo dayWiseOfferInfo = (DayWiseOfferInfo) it.next();
            OffersInfo addOnOffer = dayWiseOfferInfo.getAddOnOffer();
            if (addOnOffer == null || (nudge = addOnOffer.getNudge()) == null) {
                OffersInfo dineCashInfo = dayWiseOfferInfo.getDineCashInfo();
                nudge = dineCashInfo != null ? dineCashInfo.getNudge() : null;
            }
        } while (nudge == null);
        AnalyticsData analyticsData = nudge != null ? nudge.getAnalyticsData() : null;
        in.swiggy.android.analytics.interfaces.a aVarH = dVar.h();
        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
            screenName = dVar.b;
        }
        if (analyticsData == null || (clickObjectName = analyticsData.getClickObjectName()) == null) {
            clickObjectName = "offer_panel_dinecash_offer_callout_faq";
        }
        if (analyticsData == null || (value = analyticsData.getValue()) == null) {
            value = "dinecash_plus_callout";
        }
        dVar.h().d(aVarH.s(screenName, clickObjectName, value, 9999, analyticsData != null ? analyticsData.getContext() : null, analyticsData != null ? analyticsData.getExtraData() : null));
        return Unit.f87273a;
    }
}
