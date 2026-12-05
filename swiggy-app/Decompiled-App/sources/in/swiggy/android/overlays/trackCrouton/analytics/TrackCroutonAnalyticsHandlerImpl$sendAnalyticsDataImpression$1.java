package in.swiggy.android.overlays.trackCrouton.analytics;

import in.swiggy.android.analytics.gtm.c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class TrackCroutonAnalyticsHandlerImpl$sendAnalyticsDataImpression$1 extends FunctionReferenceImpl implements Function1<c, Unit> {
    public TrackCroutonAnalyticsHandlerImpl$sendAnalyticsDataImpression$1(Object obj) {
        super(1, obj, in.swiggy.android.analytics.interfaces.a.class, "handleImpressionEvent", "handleImpressionEvent(Lin/swiggy/android/analytics/gtm/GtmEventData;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((in.swiggy.android.analytics.interfaces.a) this.receiver).a((c) obj);
        return Unit.f87273a;
    }
}
