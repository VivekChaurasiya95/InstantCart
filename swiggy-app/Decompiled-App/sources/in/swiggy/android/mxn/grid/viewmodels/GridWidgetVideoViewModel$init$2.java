package in.swiggy.android.mxn.grid.viewmodels;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class GridWidgetVideoViewModel$init$2 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        w wVar = (w) this.receiver;
        in.swiggy.android.analytics.interfaces.a aVar = wVar.f59728k;
        String str = wVar.f59730m;
        String str2 = wVar.K;
        int i2 = wVar.f59723f + 1;
        String str3 = wVar.n;
        AnalyticsData analyticsData = wVar.f59727j;
        wVar.f59728k.a(aVar.s(str, "impression-image-card-item", str2, i2, str3, analyticsData != null ? analyticsData.getExtraData() : null));
        return Unit.f87273a;
    }
}
