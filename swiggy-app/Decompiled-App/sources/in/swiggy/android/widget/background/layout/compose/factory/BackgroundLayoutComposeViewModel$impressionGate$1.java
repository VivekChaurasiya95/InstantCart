package in.swiggy.android.widget.background.layout.compose.factory;

import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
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
final /* synthetic */ class BackgroundLayoutComposeViewModel$impressionGate$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        d dVar = (d) this.receiver;
        in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b bVar = dVar.f68986a;
        String str = dVar.n ? in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE_MASTHEAD : in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE_CLUSTERED;
        Pair pair = new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, bVar.a().t());
        Pair pair2 = new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE, str);
        RequestContextMetadata contextMetadata = bVar.getContextMetadata();
        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
        if (requestId == null) {
            requestId = "";
        }
        HashMap mapE = p0.e(pair, pair2, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, requestId));
        in.swiggy.android.analytics.interfaces.a aVar = dVar.f68993i;
        aVar.a(aVar.v(dVar.f68988d.f69877a, dVar.f68996l, "impression-compound-widget", bVar.a().t(), mapE));
        String strL = bVar.a().l();
        if (strL != null) {
            in.swiggy.android.cappingsdk.b bVar2 = dVar.f68994j;
            CappingMode cappingMode = CappingMode.VIEW;
            String strM = bVar.a().m();
            bVar2.c(cappingMode, new in.swiggy.android.cappingsdk.a(strL, strM != null ? strM : "", bVar.a().n(), false));
        }
        return Unit.f87273a;
    }
}
