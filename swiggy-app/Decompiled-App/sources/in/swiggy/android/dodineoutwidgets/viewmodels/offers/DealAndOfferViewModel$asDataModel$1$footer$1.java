package in.swiggy.android.dodineoutwidgets.viewmodels.offers;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DealAndOfferViewModel$asDataModel$1$footer$1 extends FunctionReferenceImpl implements Function1<CTA, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String screenName;
        String clickObjectName;
        String value;
        CTA cta = (CTA) obj;
        cta.getClass();
        d dVar = (d) this.receiver;
        AnalyticsData analyticsData = dVar.f46816a.getData().getAnalyticsData();
        in.swiggy.android.analytics.interfaces.a aVarH = dVar.h();
        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
            screenName = dVar.b;
        }
        if (analyticsData == null || (clickObjectName = analyticsData.getClickObjectName()) == null) {
            clickObjectName = "offer-carousal-click";
        }
        if (analyticsData == null || (value = analyticsData.getValue()) == null) {
            value = "-";
        }
        dVar.h().d(aVarH.s(screenName, clickObjectName, value, 9999, dVar.d(analyticsData != null ? analyticsData.getContext() : null), analyticsData != null ? analyticsData.getExtraData() : null));
        String link = cta.getLink();
        if (link != null) {
            dVar.j(link);
        }
        return Unit.f87273a;
    }
}
