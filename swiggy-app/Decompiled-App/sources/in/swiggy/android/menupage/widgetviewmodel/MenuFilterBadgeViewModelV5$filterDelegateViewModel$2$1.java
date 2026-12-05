package in.swiggy.android.menupage.widgetviewmodel;

import in.swiggy.android.instamart_tooltip_kit.a0;
import in.swiggy.android.instamart_tooltip_kit.b0;
import in.swiggy.android.instamart_tooltip_kit.c0;
import in.swiggy.android.instamart_tooltip_kit.d0;
import in.swiggy.android.instamart_tooltip_kit.e0;
import in.swiggy.android.instamart_tooltip_kit.y0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MenuFilterBadgeViewModelV5$filterDelegateViewModel$2$1 extends FunctionReferenceImpl implements Function1<d0, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        d0 d0Var = (d0) obj;
        d0Var.getClass();
        k kVar = (k) this.receiver;
        if (d0Var instanceof a0) {
            in.swiggy.android.listingkit.handlers.c cVar = kVar.r;
            if (cVar != null) {
                cVar.I2(new in.swiggy.android.instamart_tooltip_kit.a(((a0) d0Var).f54316a), (e0) kVar.X.getF87262a());
            }
        } else if (d0Var instanceof c0) {
            in.swiggy.android.listingkit.handlers.c cVar2 = kVar.r;
            if (cVar2 != null) {
                cVar2.I2(new y0(((c0) d0Var).f54324a), (e0) kVar.X.getF87262a());
            }
        } else {
            kVar.getClass();
            if (!d0Var.equals(b0.f54321a)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            in.swiggy.android.listingkit.handlers.c cVar3 = kVar.r;
            if (cVar3 != null) {
                cVar3.I2(in.swiggy.android.instamart_tooltip_kit.e.f54330a, (e0) kVar.X.getF87262a());
            }
        }
        return Unit.f87273a;
    }
}
