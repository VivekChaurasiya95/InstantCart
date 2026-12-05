package in.swiggy.android.dodineoutwidgets.viewmodels.offers;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.DineoutOffer;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DealAndOfferViewModel$asDataModel$1$segmentDataList$1$6 extends FunctionReferenceImpl implements Function2<String, String, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        in.swiggy.android.analytics.gtm.c cVarA;
        String str = (String) obj;
        String str2 = (String) obj2;
        str.getClass();
        str2.getClass();
        d dVar = (d) this.receiver;
        DineoutOffer dineoutOfferB = dVar.b(str, str2);
        if (dineoutOfferB != null) {
            in.swiggy.android.discovery.services.d dVar2 = dVar.f46822h;
            if (dVar2 == null) {
                Intrinsics.l("dineoutRestaurantDetailNavigatorService");
                throw null;
            }
            String str3 = dVar.b;
            BusinessLine businessLine = dVar.f46817c;
            str3.getClass();
            businessLine.getClass();
            dVar2.f42389c = true;
            in.swiggy.android.dorestaurantdetail.ui.b bVar = dVar2.f42390d;
            if (bVar != null) {
                bVar.invoke();
            }
            dVar2.f42388a.setValue(new l(new in.swiggy.android.mndutils.interfaces.l(dineoutOfferB, str3, businessLine)));
            a aVarC = dVar.c();
            AnalyticsData analytics = dineoutOfferB.getAnalytics();
            if (analytics != null && (cVarA = aVarC.b.a(analytics)) != null) {
                aVarC.f46813a.d(cVarA);
            }
        }
        return Unit.f87273a;
    }
}
