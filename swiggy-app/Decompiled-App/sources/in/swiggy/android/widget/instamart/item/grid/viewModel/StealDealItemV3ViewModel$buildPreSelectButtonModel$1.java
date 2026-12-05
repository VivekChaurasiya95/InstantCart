package in.swiggy.android.widget.instamart.item.grid.viewModel;

import in.swiggy.android.instamart_base.product.Variation;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class StealDealItemV3ViewModel$buildPreSelectButtonModel$1 extends FunctionReferenceImpl implements Function0<Unit> {
    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m343invoke() {
        String spinId;
        h2 h2Var = (h2) this.receiver;
        Variation variation = h2Var.s;
        if (variation == null || (spinId = variation.getSpinId()) == null) {
            Variation variation2 = (Variation) CollectionsKt.firstOrNull(h2Var.d2.getVariations());
            if (variation2 == null) {
                return;
            } else {
                spinId = variation2.getSpinId();
            }
        }
        Set set = (Set) h2Var.h2.c().getValue();
        boolean zContains = set.contains(spinId);
        h2Var.p2 = !zContains;
        ((in.swiggy.android.widget.instamart.item.kit.helpers.l) h2Var.z2.get()).a(spinId, set, h2Var.f74179e, new c2(h2Var, set, spinId));
        if (h2Var.x2) {
            return;
        }
        h2Var.x2 = true;
        h2Var.J2(StealDealItemV3ViewModel$ReXPreselectTooltipKind.INTERACTION, Integer.valueOf(zContains ? set.size() - 1 : set.size() + 1));
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        m343invoke();
        return Unit.f87273a;
    }
}
