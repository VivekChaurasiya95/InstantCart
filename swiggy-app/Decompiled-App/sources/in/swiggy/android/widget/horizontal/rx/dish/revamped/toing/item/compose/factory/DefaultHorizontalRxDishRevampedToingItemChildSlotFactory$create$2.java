package in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DefaultHorizontalRxDishRevampedToingItemChildSlotFactory$create$2 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Integer position;
        f fVar = (f) this.receiver;
        AnalyticsData analyticsData = fVar.f73398f;
        if (!fVar.f73404l) {
            in.swiggy.android.analytics.interfaces.a aVar = fVar.f73397e;
            String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
            String str = fVar.f73394a.f73409d.adTrackingID;
            String str2 = (str == null || StringsKt.T(str)) ? "impression_mux_widget_item" : "impression_mux_widget_item-ad";
            String value = analyticsData != null ? analyticsData.getValue() : null;
            if (value == null) {
                value = "";
            }
            aVar.a(aVar.s(screenName, str2, value, (analyticsData == null || (position = analyticsData.getPosition()) == null) ? 0 : position.intValue(), fVar.b(), analyticsData != null ? analyticsData.getExtraData() : null));
        }
        return Unit.f87273a;
    }
}
