package in.swiggy.android.widget.instamart.grid.viewModel.section;

import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.widget.instamart.item.kit.actionHandling.InstamartCtaType;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class TopPicksSectionViewModel$createChildViewModels$1$item$2 extends FunctionReferenceImpl implements kotlin.jvm.functions.d {
    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        InstamartCtaType instamartCtaType;
        IMProductWithAnalytics iMProductWithAnalytics = (IMProductWithAnalytics) obj;
        ArrayList arrayList = (ArrayList) obj2;
        List list = (List) obj3;
        int iIntValue = ((Number) obj4).intValue();
        iMProductWithAnalytics.getClass();
        list.getClass();
        m mVar = (m) this.receiver;
        mVar.getClass();
        ArrayList arrayList2 = new ArrayList();
        if (((Boolean) mVar.o.getF87262a()).booleanValue()) {
            arrayList2.addAll(list);
            instamartCtaType = InstamartCtaType.IM_PDP_V2;
        } else {
            instamartCtaType = InstamartCtaType.OPEN_PDP;
        }
        kotlin.jvm.functions.d dVar = mVar.f73717f;
        String strName = instamartCtaType.name();
        Pair pair = new Pair("INSTAMART_PRODUCT", iMProductWithAnalytics);
        Pair pair2 = new Pair("INSTAMART_PRODUCT_POSITION", Integer.valueOf(iIntValue));
        Map mapC = mVar.b;
        if (mapC == null) {
            mapC = p0.c();
        }
        dVar.invoke(strName, null, p0.e(pair, pair2, new Pair("INSTAMART_EXTRA_ANALYTICS_DATA", mapC), new Pair("QUICK_OVERLAY_SHARED_VIEWS", arrayList2), new Pair("INSTAMART_PRODUCT_ID", iMProductWithAnalytics.getItem().getProductId())), arrayList);
        return Unit.f87273a;
    }
}
