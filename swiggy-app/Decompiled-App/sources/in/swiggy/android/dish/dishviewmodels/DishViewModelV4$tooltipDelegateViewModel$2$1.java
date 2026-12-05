package in.swiggy.android.dish.dishviewmodels;

import in.swiggy.android.instamart_tooltip_kit.h1;
import in.swiggy.android.instamart_tooltip_kit.i1;
import in.swiggy.android.instamart_tooltip_kit.j1;
import in.swiggy.android.instamart_tooltip_kit.k1;
import in.swiggy.android.instamart_tooltip_kit.l1;
import in.swiggy.android.instamart_tooltip_kit.y0;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DishViewModelV4$tooltipDelegateViewModel$2$1 extends FunctionReferenceImpl implements Function1<k1, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        k1 k1Var = (k1) obj;
        k1Var.getClass();
        c0 c0Var = (c0) this.receiver;
        d0 d0Var = c0Var.M;
        Lazy lazy = c0Var.n3;
        if (k1Var instanceof h1) {
            in.swiggy.android.listingkit.handlers.c cVar = d0Var.f43525e;
            if (cVar != null) {
                cVar.I2(new in.swiggy.android.instamart_tooltip_kit.a(((h1) k1Var).f54359a), (l1) lazy.getF87262a());
            }
        } else if (k1Var instanceof j1) {
            in.swiggy.android.listingkit.handlers.c cVar2 = d0Var.f43525e;
            if (cVar2 != null) {
                cVar2.I2(new y0(((j1) k1Var).f54364a), (l1) lazy.getF87262a());
            }
        } else {
            if (!k1Var.equals(i1.f54362a)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            in.swiggy.android.listingkit.handlers.c cVar3 = d0Var.f43525e;
            if (cVar3 != null) {
                cVar3.I2(in.swiggy.android.instamart_tooltip_kit.e.f54330a, (l1) lazy.getF87262a());
            }
        }
        return Unit.f87273a;
    }
}
