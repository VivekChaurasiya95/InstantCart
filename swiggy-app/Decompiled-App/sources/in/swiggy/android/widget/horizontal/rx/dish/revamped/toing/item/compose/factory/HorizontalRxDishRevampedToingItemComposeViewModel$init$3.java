package in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory;

import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.widget.rig.compose.factory.p0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class HorizontalRxDishRevampedToingItemComposeViewModel$init$3 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        p0 p0Var;
        f fVar = (f) this.receiver;
        if (!fVar.f73404l) {
            fVar.e();
            if (((Number) fVar.f73399g.getValue()).intValue() > 0 && (p0Var = fVar.f73394a.p.b) != null) {
                fVar.c();
                MenuItemV2Entity menuItemV2Entity = fVar.f73400h;
                menuItemV2Entity.getClass();
                p0Var.f77558a.Q0(menuItemV2Entity);
            }
        }
        return Unit.f87273a;
    }
}
