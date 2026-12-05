package in.swiggy.android.feature.offers.newsortfilter.viewmodel;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.feature.offers.newsortfilter.FilterBottomSheetDiscoveryFragment;
import in.swiggy.android.filters.h;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.u;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49636a;
    public final /* synthetic */ c b;

    public /* synthetic */ a(c cVar, int i2) {
        this.f49636a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws JSONException {
        AnalyticsData analyticsData;
        int i2 = this.f49636a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.tejas.feature.listing.facets.model.e eVar = cVar.D;
                HashMap map = cVar.R;
                if (eVar != null && map.containsKey(eVar.j())) {
                    u.k(map).remove(eVar.j());
                }
                ArrayList arrayList = cVar.T;
                for (in.swiggy.android.tejas.feature.listing.facets.model.d dVar : eVar.e()) {
                    if (dVar.a().getSelected() && !arrayList.contains(dVar.a())) {
                        arrayList.add(dVar.a());
                    }
                }
                cVar.v4();
                cVar.u4();
                cVar.s4(" click-facet-half-card-clearall");
                ((FilterBottomSheetDiscoveryFragment) cVar.E.f49635e).c(cVar.f4().getString(h.sort_filter_clear_all_click_toast));
                break;
            case 1:
                HashMap map2 = cVar.R;
                HashMap map3 = cVar.S;
                in.swiggy.android.tejas.feature.listing.facets.model.e eVar2 = cVar.D;
                List list = (List) map2.get(eVar2.j());
                if (list != null) {
                    String strK = eVar2.k();
                    strK.getClass();
                    JSONArray jSONArray = new JSONArray();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        jSONArray.put(((Facet) it.next()).getTitle());
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("facetName", strK);
                    jSONObject.put("selectedFacetValues", jSONArray);
                    String string = JSONObjectInstrumentation.toString(jSONObject);
                    AnalyticsData analyticsDataCopyWithModifiedValue = null;
                    if (string != null && (analyticsData = cVar.G) != null) {
                        analyticsDataCopyWithModifiedValue = analyticsData.copyWithModifiedValue(string);
                    }
                    if (analyticsDataCopyWithModifiedValue != null) {
                        cVar.b4().d(cVar.b4().i(analyticsDataCopyWithModifiedValue.getScreenName(), "click-facet-half-card-apply", analyticsDataCopyWithModifiedValue.getValue(), null, analyticsDataCopyWithModifiedValue.getContext(), analyticsDataCopyWithModifiedValue.getExtraData()));
                    }
                }
                map3.put(eVar2.j(), cVar.T);
                cVar.H.invoke(cVar.F, map2, map3);
                FilterBottomSheetDiscoveryFragment filterBottomSheetDiscoveryFragment = (FilterBottomSheetDiscoveryFragment) cVar.E.f49635e;
                if (filterBottomSheetDiscoveryFragment != null) {
                    filterBottomSheetDiscoveryFragment.dismiss();
                }
                break;
            default:
                FilterBottomSheetDiscoveryFragment filterBottomSheetDiscoveryFragment2 = (FilterBottomSheetDiscoveryFragment) cVar.E.f49635e;
                if (filterBottomSheetDiscoveryFragment2 != null) {
                    filterBottomSheetDiscoveryFragment2.dismiss();
                }
                break;
        }
        return Unit.f87273a;
    }
}
