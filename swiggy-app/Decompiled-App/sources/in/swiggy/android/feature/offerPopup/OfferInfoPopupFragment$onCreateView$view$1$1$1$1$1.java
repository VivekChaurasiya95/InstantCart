package in.swiggy.android.feature.offerPopup;

import in.swiggy.android.commons.utils.l;
import in.swiggy.android.feature.menuv2.viewmodel.g;
import in.swiggy.android.feature.menuv2.viewmodel.h;
import in.swiggy.android.feature.menuv2.viewmodel.i;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class OfferInfoPopupFragment$onCreateView$view$1$1$1$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OfferInfoPopupFragment offerInfoPopupFragment = (OfferInfoPopupFragment) this.receiver;
        CTA ctaK3 = offerInfoPopupFragment.v1().K3();
        if (ctaK3 != null) {
            ((i) offerInfoPopupFragment.Q.getF87262a()).f49597a.setValue(new l(new h(ctaK3)));
            g gVarV1 = offerInfoPopupFragment.v1();
            gVarV1.f49591c.d(gVarV1.J3("click-half-card"));
            offerInfoPopupFragment.dismissAllowingStateLoss();
        }
        return Unit.f87273a;
    }
}
