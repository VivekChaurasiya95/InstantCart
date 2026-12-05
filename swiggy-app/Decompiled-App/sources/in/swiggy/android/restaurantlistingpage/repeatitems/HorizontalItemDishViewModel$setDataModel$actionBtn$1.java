package in.swiggy.android.restaurantlistingpage.repeatitems;

import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class HorizontalItemDishViewModel$setDataModel$actionBtn$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        g gVar = (g) this.receiver;
        gVar.getClass();
        HashMap mapE = p0.e(new Pair("cartSource", "Accessibility"), new Pair("cartEntry", "Accessibility"));
        AnalyticsData analyticsData = gVar.b;
        if (analyticsData != null) {
            gVar.k().d(gVar.k().t(analyticsData.getScreenName(), "click-a11y-go-to-cart", String.valueOf(((in.swiggy.android.commons.utils.contextservice.b) gVar.c()).H()), 9999));
            gVar.k().d(gVar.k().f(9999, analyticsData.getScreenName(), "click-cart-button", gVar.C.mId, "item_list"));
        }
        k.v(gVar.I(), "web_cart", null, mapE, 2);
        return Unit.f87273a;
    }
}
