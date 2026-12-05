package in.swiggy.android.imPdp.viewmodels;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class h0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52876a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h0(Object obj, int i2) {
        this.f52876a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Map<String, String> mapC;
        int i2 = this.f52876a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                i0 i0Var = (i0) obj;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String str = i0Var.f52882f;
                CTA cta = i0Var.b;
                if (str == null) {
                    str = "";
                }
                linkedHashMap.put("item_id", str);
                String str2 = i0Var.f52883g;
                linkedHashMap.put("store_id", str2 != null ? str2 : "");
                linkedHashMap.put("bl", "IM");
                AnalyticsData analytics = cta.getAnalytics();
                if (analytics == null || (mapC = analytics.getExtraData()) == null) {
                    mapC = p0.c();
                }
                linkedHashMap.putAll(mapC);
                AnalyticsData analytics2 = cta.getAnalytics();
                if (analytics2 != null) {
                    return AnalyticsData.copy$default(analytics2, null, null, null, null, null, null, null, linkedHashMap, 127, null);
                }
                return null;
            default:
                in.swiggy.android.mvvm.services.k kVar = ((l0) obj).p;
                if (kVar != null) {
                    return Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_240dp));
                }
                Intrinsics.l("resourcesService");
                throw null;
        }
    }
}
