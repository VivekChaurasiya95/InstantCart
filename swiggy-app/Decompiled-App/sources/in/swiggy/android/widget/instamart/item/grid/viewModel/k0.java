package in.swiggy.android.widget.instamart.item.grid.viewModel;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class k0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74239a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ double f74240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Variation f74241d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q1 f74242e;

    public /* synthetic */ k0(q1 q1Var, String str, double d2, Variation variation, int i2) {
        this.f74239a = i2;
        this.f74242e = q1Var;
        this.b = str;
        this.f74240c = d2;
        this.f74241d = variation;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String itemId;
        Map<String, String> extraData;
        String itemId2;
        Map<String, String> extraData2;
        int i2 = this.f74239a;
        Variation variation = this.f74241d;
        q1 q1Var = this.f74242e;
        switch (i2) {
            case 0:
                l0 l0Var = (l0) q1Var;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                l0Var.w2.f(zBooleanValue);
                l0Var.u2.b(l0Var.v2, this.b, this.f74240c, zBooleanValue);
                in.swiggy.android.widget.instamart.item.kit.b bVar = l0Var.f74183i;
                AnalyticsData analyticsData = l0Var.s2;
                if (variation != null && (itemId = variation.getItemId()) != null) {
                    String str = zBooleanValue ? "click-item-select" : "click-item-deselect";
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (analyticsData != null && (extraData = analyticsData.getExtraData()) != null) {
                        linkedHashMap.putAll(extraData);
                    }
                    Map map = l0Var.I;
                    BusinessLine businessLine = BusinessLine.Instamart;
                    int i3 = bVar.f74366c;
                    int i4 = bVar.b;
                    int i5 = bVar.f74365a;
                    GridItemOrdering gridItemOrdering = bVar.f74368e;
                    Function0 function0 = l0Var.t2;
                    businessLine.getClass();
                    gridItemOrdering.getClass();
                    in.swiggy.android.dovoucher.di.a.C(linkedHashMap, map, businessLine, i3, i4, i5, gridItemOrdering, function0);
                    linkedHashMap.put("itemId", itemId);
                    String strValueOf = (String) linkedHashMap.get("vposw");
                    if (strValueOf == null) {
                        strValueOf = String.valueOf(bVar.f74366c);
                    }
                    l0Var.G.d(l0Var.G.i(l0Var.H, str, analyticsData != null ? analyticsData.getValue() : null, strValueOf, analyticsData != null ? analyticsData.getContext() : null, linkedHashMap));
                }
                break;
            default:
                m0 m0Var = (m0) q1Var;
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                m0Var.r2.f(zBooleanValue2);
                m0Var.n2.b(m0Var.q2, this.b, this.f74240c, zBooleanValue2);
                in.swiggy.android.widget.instamart.item.kit.b bVar2 = m0Var.f74183i;
                AnalyticsData analyticsData2 = m0Var.l2;
                if (variation != null && (itemId2 = variation.getItemId()) != null) {
                    String str2 = zBooleanValue2 ? "click-item-select" : "click-item-deselect";
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    if (analyticsData2 != null && (extraData2 = analyticsData2.getExtraData()) != null) {
                        linkedHashMap2.putAll(extraData2);
                    }
                    in.swiggy.android.widget.instamart.item.kit.a.d(linkedHashMap2, m0Var.I, BusinessLine.Instamart, bVar2.f74366c, bVar2.f74367d, bVar2.f74365a, bVar2.b, m0Var.m2);
                    linkedHashMap2.put("itemId", itemId2);
                    String strValueOf2 = (String) linkedHashMap2.get("vposw");
                    if (strValueOf2 == null) {
                        strValueOf2 = String.valueOf(bVar2.f74366c);
                    }
                    m0Var.G.d(m0Var.G.i(m0Var.H, str2, analyticsData2 != null ? analyticsData2.getValue() : null, strValueOf2, analyticsData2 != null ? analyticsData2.getContext() : null, linkedHashMap2));
                }
                break;
        }
        return Unit.f87273a;
    }
}
