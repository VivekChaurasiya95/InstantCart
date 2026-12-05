package in.swiggy.android.widget.reminder.nudge.v2.compose;

import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.f;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.h1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class ReminderNudgeV2ComposeViewModel$asDataModel$2 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String type;
        CTA ctaF;
        CTA ctaF2;
        b bVar = (b) this.receiver;
        bVar.i(true);
        b2 b2Var = bVar.o;
        f fVar = bVar.f76712a;
        in.swiggy.android.tejas.commons.reminderWidgetV2.models.c cVarF = fVar.f();
        if (cVarF == null || (ctaF2 = cVarF.f()) == null || (type = ctaF2.getType()) == null) {
            type = "";
        }
        in.swiggy.android.tejas.commons.reminderWidgetV2.models.c cVarF2 = fVar.f();
        String link = (cVarF2 == null || (ctaF = cVarF2.f()) == null) ? null : ctaF.getLink();
        b2Var.f69854a.a(new h1(type, link != null ? link : "", null, null, null, null, null, null, 252));
        return Unit.f87273a;
    }
}
