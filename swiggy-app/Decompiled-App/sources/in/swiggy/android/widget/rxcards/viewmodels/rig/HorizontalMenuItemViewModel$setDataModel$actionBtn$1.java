package in.swiggy.android.widget.rxcards.viewmodels.rig;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class HorizontalMenuItemViewModel$setDataModel$actionBtn$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        i iVar = (i) this.receiver;
        in.swiggy.android.analytics.interfaces.a aVar = iVar.q;
        HashMap map = new HashMap();
        AnalyticsData analyticsData = iVar.f78062c;
        in.swiggy.android.analytics.gtm.c cVarV = iVar.q.v(9999, analyticsData.getScreenName(), "click-a11y-go-to-cart", String.valueOf(((in.swiggy.android.commons.utils.contextservice.b) iVar.s).H()), analyticsData.getExtraData());
        map.put("cartSource", "Accessibility");
        map.put("cartEntry", "Accessibility");
        aVar.d(cVarV);
        aVar.d(iVar.q.s(analyticsData.getScreenName(), "click-cart-button", iVar.b.mId, 9999, "item_list", analyticsData.getExtraData()));
        in.swiggy.android.listingkit.interfaces.k.v(iVar.f78068i, "web_cart", null, map, 2);
        return Unit.f87273a;
    }
}
