package in.swiggy.android.widget.restaurant.collection.header.compose.factory;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class RestaurantCollectionHeaderComposeWidgetFactory$createItemSlot$2 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        a aVar = (a) this.receiver;
        AnalyticsData analyticsData = aVar.f77161a;
        aVar.a(analyticsData != null ? analyticsData.getImpressionObjectName() : null, true);
        return Unit.f87273a;
    }
}
