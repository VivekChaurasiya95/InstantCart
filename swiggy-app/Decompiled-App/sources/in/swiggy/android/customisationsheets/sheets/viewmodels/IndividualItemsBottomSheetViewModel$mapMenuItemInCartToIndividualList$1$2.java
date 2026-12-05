package in.swiggy.android.customisationsheets.sheets.viewmodels;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class IndividualItemsBottomSheetViewModel$mapMenuItemInCartToIndividualList$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        k kVar = (k) this.receiver;
        in.swiggy.android.analytics.gtm.c cVarQ = kVar.Q3().q(Intrinsics.e(kVar.f39264l, "MenuFragmentV4") ? "menu" : kVar.f39264l, "click-customization-previously-ordered-half-card-item", "edit-customization", "", kVar.K3());
        if (kVar.s) {
            kVar.Q3().d(cVarQ);
        }
        return Unit.f87273a;
    }
}
