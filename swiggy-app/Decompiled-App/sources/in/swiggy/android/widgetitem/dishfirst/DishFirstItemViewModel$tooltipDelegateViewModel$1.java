package in.swiggy.android.widgetitem.dishfirst;

import in.swiggy.android.instamart_tooltip_kit.h1;
import in.swiggy.android.instamart_tooltip_kit.i1;
import in.swiggy.android.instamart_tooltip_kit.j1;
import in.swiggy.android.instamart_tooltip_kit.k1;
import in.swiggy.android.instamart_tooltip_kit.l1;
import in.swiggy.android.instamart_tooltip_kit.y0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DishFirstItemViewModel$tooltipDelegateViewModel$1 extends FunctionReferenceImpl implements Function1<k1, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        k1 k1Var = (k1) obj;
        k1Var.getClass();
        o oVar = (o) this.receiver;
        l1 l1Var = oVar.A0;
        in.swiggy.android.listingkit.handlers.c cVar = oVar.n;
        if (k1Var instanceof h1) {
            if (cVar != null) {
                cVar.I2(new in.swiggy.android.instamart_tooltip_kit.a(((h1) k1Var).f54359a), l1Var);
            }
        } else if (k1Var instanceof j1) {
            if (cVar != null) {
                cVar.I2(new y0(((j1) k1Var).f54364a), l1Var);
            }
        } else {
            if (!k1Var.equals(i1.f54362a)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            if (cVar != null) {
                cVar.I2(in.swiggy.android.instamart_tooltip_kit.e.f54330a, l1Var);
            }
        }
        return Unit.f87273a;
    }
}
