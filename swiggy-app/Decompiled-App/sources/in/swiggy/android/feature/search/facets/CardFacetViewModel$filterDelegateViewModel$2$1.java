package in.swiggy.android.feature.search.facets;

import in.swiggy.android.instamart_tooltip_kit.t0;
import in.swiggy.android.instamart_tooltip_kit.u0;
import in.swiggy.android.instamart_tooltip_kit.v0;
import in.swiggy.android.instamart_tooltip_kit.w0;
import in.swiggy.android.instamart_tooltip_kit.x0;
import in.swiggy.android.instamart_tooltip_kit.y0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class CardFacetViewModel$filterDelegateViewModel$2$1 extends FunctionReferenceImpl implements Function1<w0, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        w0 w0Var = (w0) obj;
        w0Var.getClass();
        f fVar = (f) this.receiver;
        if (w0Var instanceof t0) {
            in.swiggy.android.listingkit.handlers.c cVarF1 = fVar.f1();
            if (cVarF1 != null) {
                cVarF1.I2(new in.swiggy.android.instamart_tooltip_kit.a(((t0) w0Var).f54433a), (x0) fVar.S.getF87262a());
            }
        } else if (w0Var instanceof v0) {
            in.swiggy.android.listingkit.handlers.c cVarF2 = fVar.f1();
            if (cVarF2 != null) {
                cVarF2.I2(new y0(((v0) w0Var).f54456a), (x0) fVar.S.getF87262a());
            }
        } else {
            if (!(w0Var instanceof u0)) {
                fVar.getClass();
                androidx.work.impl.model.p.j();
                return null;
            }
            in.swiggy.android.listingkit.handlers.c cVarF3 = fVar.f1();
            if (cVarF3 != null) {
                cVarF3.I2(in.swiggy.android.instamart_tooltip_kit.e.f54330a, (x0) fVar.S.getF87262a());
            }
        }
        return Unit.f87273a;
    }
}
