package in.swiggy.android.dodineoutwidgets.viewmodels.offers;

import in.swiggy.android.tejas.commons.feature.dineout.offers.model.DineoutOffer;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DealAndOfferViewModel$asDataModel$1$segmentDataList$1$4 extends FunctionReferenceImpl implements kotlin.jvm.functions.c {
    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        in.swiggy.android.analytics.gtm.c cVarA;
        String link;
        String str = (String) obj;
        String str2 = (String) obj2;
        String str3 = (String) obj3;
        androidx.compose.ui.unit.a.u(str, str2, str3);
        d dVar = (d) this.receiver;
        dVar.getClass();
        DineoutOffer dineoutOfferF = dVar.f(str, str2, str3);
        if (dineoutOfferF != null) {
            CTA cta = dineoutOfferF.getCta();
            if (cta != null && (link = cta.getLink()) != null) {
                dVar.j(link);
            }
            a aVarC = dVar.c();
            AnalyticsData analytics = dineoutOfferF.getAnalytics();
            if (analytics != null && (cVarA = aVarC.b.a(analytics)) != null) {
                aVarC.f46813a.d(cVarA);
            }
        }
        return Unit.f87273a;
    }
}
