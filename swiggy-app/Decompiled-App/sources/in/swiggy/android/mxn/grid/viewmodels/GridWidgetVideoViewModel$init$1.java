package in.swiggy.android.mxn.grid.viewmodels;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.o0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class GridWidgetVideoViewModel$init$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Map<String, String> extraData;
        w wVar = (w) this.receiver;
        AnalyticsData analyticsData = wVar.f59727j;
        LinkedHashMap linkedHashMap = (analyticsData == null || (extraData = analyticsData.getExtraData()) == null) ? null : new LinkedHashMap(extraData);
        String str = wVar.r;
        if (str != null && linkedHashMap != null) {
            linkedHashMap.putAll(o0.b(new Pair("order_id", str)));
        }
        if (!Intrinsics.e(wVar.f59730m, "") && !Intrinsics.e(wVar.n, "")) {
            wVar.f59728k.d(wVar.f59728k.s(wVar.f59730m, "click-image-card-item", wVar.K, wVar.f59723f + 1, wVar.n, linkedHashMap));
        }
        return Unit.f87273a;
    }
}
