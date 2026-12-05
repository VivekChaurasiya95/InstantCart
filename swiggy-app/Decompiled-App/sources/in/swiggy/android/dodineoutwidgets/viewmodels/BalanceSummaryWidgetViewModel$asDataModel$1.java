package in.swiggy.android.dodineoutwidgets.viewmodels;

import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.ContentBlockV2;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class BalanceSummaryWidgetViewModel$asDataModel$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CTA cta;
        a aVar = (a) this.receiver;
        ContentBlockV2 contentBlockV2 = aVar.f46682i;
        if (contentBlockV2 != null && (cta = contentBlockV2.getCta()) != null) {
            k kVar = aVar.f46678e;
            if (kVar == null) {
                Intrinsics.l("clickActionDelegate");
                throw null;
            }
            String type = cta.getType();
            if (type == null) {
                type = "deeplink";
            }
            k.v(kVar, type, cta.getLink(), null, 4);
            aVar.M0();
        }
        return Unit.f87273a;
    }
}
