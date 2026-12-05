package in.swiggy.android.menupage.widgetviewmodel;

import in.swiggy.android.instamart_tooltip_kit.h0;
import in.swiggy.android.instamart_tooltip_kit.i0;
import in.swiggy.android.instamart_tooltip_kit.j0;
import in.swiggy.android.instamart_tooltip_kit.k0;
import in.swiggy.android.instamart_tooltip_kit.l0;
import in.swiggy.android.instamart_tooltip_kit.y0;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MenuFilterBadgeViewModelV5$menuSearchTooltipDelegate$2$1 extends FunctionReferenceImpl implements Function1<k0, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        k0 k0Var = (k0) obj;
        k0Var.getClass();
        k kVar = (k) this.receiver;
        if (k0Var instanceof h0) {
            in.swiggy.android.listingkit.handlers.c cVar = kVar.r;
            if (cVar != null) {
                cVar.I2(new in.swiggy.android.instamart_tooltip_kit.a(((h0) k0Var).f54358a), (l0) kVar.W.getF87262a());
            }
        } else if (k0Var instanceof j0) {
            in.swiggy.android.listingkit.handlers.c cVar2 = kVar.r;
            if (cVar2 != null) {
                cVar2.I2(new y0(((j0) k0Var).f54363a), (l0) kVar.W.getF87262a());
            }
            in.swiggy.android.analytics.interfaces.a aVar = kVar.f57039m;
            if (aVar == null) {
                Intrinsics.l("eventHandler");
                throw null;
            }
            Restaurant restaurant = kVar.f57032f;
            String str = restaurant != null ? restaurant.mId : null;
            if (str == null) {
                str = "";
            }
            in.swiggy.android.analytics.gtm.c cVarF = aVar.f(9999, "menu", "impression-load-menu-search", str, "-");
            in.swiggy.android.analytics.interfaces.a aVar2 = kVar.f57039m;
            if (aVar2 == null) {
                Intrinsics.l("eventHandler");
                throw null;
            }
            aVar2.a(cVarF);
        } else {
            kVar.getClass();
            if (!k0Var.equals(i0.f54361a)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            in.swiggy.android.listingkit.handlers.c cVar3 = kVar.r;
            if (cVar3 != null) {
                cVar3.I2(in.swiggy.android.instamart_tooltip_kit.e.f54330a, (l0) kVar.W.getF87262a());
            }
        }
        return Unit.f87273a;
    }
}
