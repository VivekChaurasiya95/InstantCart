package in.swiggy.android.widget.rxcards.viewmodels.rig;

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
final /* synthetic */ class HorizontalRxDishRevampedToingItemViewModel$createDataModel$actionBtn$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        m mVar = (m) this.receiver;
        in.swiggy.android.analytics.interfaces.a aVar = mVar.s;
        HashMap mapE = p0.e(new Pair("cartSource", "Accessibility"), new Pair("cartEntry", "Accessibility"));
        AnalyticsData analyticsData = mVar.f78075c;
        aVar.d(aVar.t(analyticsData.getScreenName(), "click-a11y-go-to-cart", String.valueOf(((in.swiggy.android.commons.utils.contextservice.b) mVar.u).H()), 9999));
        aVar.d(mVar.s.f(9999, analyticsData.getScreenName(), "click-cart-button", mVar.b.mId, "item_list"));
        in.swiggy.android.listingkit.interfaces.k.v(mVar.f78079g, "web_cart", null, mapE, 2);
        return Unit.f87273a;
    }
}
