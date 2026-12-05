package in.swiggy.android.widgetitem.dishfirst;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DishFirstCompactItemViewModel$getDataModelOfCompact$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        h hVar = (h) this.receiver;
        hVar.getClass();
        HashMap mapE = p0.e(new Pair("cartSource", "Accessibility"), new Pair("cartEntry", "Accessibility"));
        AnalyticsData analyticsData = hVar.f79451c;
        if (analyticsData != null) {
            hVar.k().d(hVar.k().t(analyticsData.getScreenName(), "click-a11y-go-to-cart", String.valueOf(((in.swiggy.android.commons.utils.contextservice.b) hVar.M0()).H()), 9999));
            hVar.k().d(hVar.k().f(9999, analyticsData.getScreenName(), "click-cart-button", hVar.b.mId, "item_list"));
        }
        in.swiggy.android.listingkit.interfaces.k.v(hVar.f79456h, "web_cart", null, mapE, 2);
        return Unit.f87273a;
    }
}
