package in.swiggy.android.mxn.feature.dineout.viewModels.remindernudge;

import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.c;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class ReminderWidgetV2ViewModel$asDataModel$2$2 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String type;
        CTA ctaF;
        CTA ctaF2;
        b bVar = (b) this.receiver;
        bVar.K0(true);
        k kVar = bVar.f58673d;
        f fVar = bVar.f58671a;
        c cVarF = fVar.f();
        if (cVarF == null || (ctaF2 = cVarF.f()) == null || (type = ctaF2.getType()) == null) {
            type = "";
        }
        c cVarF2 = fVar.f();
        k.v(kVar, type, (cVarF2 == null || (ctaF = cVarF2.f()) == null) ? null : ctaF.getLink(), null, 4);
        return Unit.f87273a;
    }
}
