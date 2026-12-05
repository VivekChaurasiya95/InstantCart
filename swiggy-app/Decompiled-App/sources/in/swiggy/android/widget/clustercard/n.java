package in.swiggy.android.widget.clustercard;

import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.widget.instamart.item.kit.actionHandling.InstamartCtaType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class n implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f69469a;
    public final /* synthetic */ q b;

    public /* synthetic */ n(q qVar, int i2) {
        this.f69469a = i2;
        this.b = qVar;
    }

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        Map<String, String> mapC;
        int i2 = this.f69469a;
        q qVar = this.b;
        switch (i2) {
            case 0:
                String str = (String) obj;
                str.getClass();
                qVar.f69474d.h(str, (String) obj2, (ArrayList) obj4, (HashMap) obj3);
                break;
            default:
                IMProductWithAnalytics iMProductWithAnalytics = (IMProductWithAnalytics) obj;
                ArrayList arrayList = (ArrayList) obj2;
                Integer num = (Integer) obj4;
                num.getClass();
                iMProductWithAnalytics.getClass();
                ((List) obj3).getClass();
                InstamartCtaType instamartCtaType = InstamartCtaType.IM_PDP_V2;
                in.swiggy.android.listingkit.interfaces.k kVar = qVar.f69474d;
                String strName = instamartCtaType.name();
                Pair pair = new Pair("INSTAMART_PRODUCT", iMProductWithAnalytics);
                Pair pair2 = new Pair("INSTAMART_PRODUCT_POSITION", num);
                AnalyticsData analyticsData = qVar.f69479i;
                if (analyticsData == null || (mapC = analyticsData.getExtraData()) == null) {
                    mapC = p0.c();
                }
                kVar.h(strName, null, arrayList, p0.e(pair, pair2, new Pair("INSTAMART_EXTRA_ANALYTICS_DATA", mapC), new Pair("INSTAMART_PRODUCT_ID", iMProductWithAnalytics.getItem().getProductId()), new Pair("OPEN_IN_FULL_SCREEN", Boolean.TRUE)));
                break;
        }
        return Unit.f87273a;
    }
}
