package in.swiggy.android.instamart_widgets.pdp.offerpanel;

import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpWidgetCrossButtonPosition;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class OfferPanelItemViewModel$dataModel$2$1$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        str.getClass();
        e eVar = (e) this.receiver;
        eVar.getClass();
        in.swiggy.android.listingkit.interfaces.k kVar = eVar.f54804k;
        if (kVar == null) {
            Intrinsics.l("clickActionDelegate");
            throw null;
        }
        kVar.c(p0.e(new Pair("SEND_GENERIC_DYNAMIC_WIDGET_EVENTS", Boolean.FALSE), new Pair("CROSS_BUTTON_POSITION", PopUpWidgetCrossButtonPosition.TOP_RIGHT), new Pair("IS_DYNAMIC_HEIGHT", Boolean.TRUE)), "OPEN_WEB_VIEW_HALF_CARD", str);
        eVar.a(EventType.CLICK);
        return Unit.f87273a;
    }
}
