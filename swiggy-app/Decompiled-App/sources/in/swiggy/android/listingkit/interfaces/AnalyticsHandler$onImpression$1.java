package in.swiggy.android.listingkit.interfaces;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class AnalyticsHandler$onImpression$1 extends FunctionReferenceImpl implements Function1<in.swiggy.android.analytics.gtm.c, Unit> {
    public AnalyticsHandler$onImpression$1(in.swiggy.android.analytics.interfaces.a aVar) {
        super(1, aVar, in.swiggy.android.analytics.interfaces.a.class, "handleImpressionEvent", "handleImpressionEvent(Lin/swiggy/android/analytics/gtm/GtmEventData;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((in.swiggy.android.analytics.interfaces.a) this.receiver).a((in.swiggy.android.analytics.gtm.c) obj);
        return Unit.f87273a;
    }
}
