package in.swiggy.android.widget.text.info.widget.compose.factory;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class TextInfoWidgetComposeViewModel$onAction$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        a aVar = (a) this.receiver;
        in.swiggy.android.analytics.interfaces.a aVar2 = aVar.f78821c;
        AnalyticsData analyticsData = aVar.f78822d;
        String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
        if (screenName != null && !StringsKt.T(screenName)) {
            String clickObjectName = analyticsData.getClickObjectName();
            String value = analyticsData.getValue();
            Integer position = analyticsData.getPosition();
            aVar2.d(aVar2.t(screenName, clickObjectName, value, position != null ? position.intValue() : -1));
        }
        return Unit.f87273a;
    }
}
