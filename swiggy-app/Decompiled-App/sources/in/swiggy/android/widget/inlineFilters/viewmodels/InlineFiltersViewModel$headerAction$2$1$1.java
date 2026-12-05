package in.swiggy.android.widget.inlineFilters.viewmodels;

import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class InlineFiltersViewModel$headerAction$2$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str;
        String value;
        String screenName;
        Object next;
        String strK;
        g gVar = (g) this.receiver;
        HashMap map = gVar.v;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        in.swiggy.android.tejas.instamart.inlineFilters.data.b bVar = gVar.f73604a;
        HashMap mapC = bVar.c();
        Set<String> setKeySet = mapC.keySet();
        setKeySet.getClass();
        for (String str2 : setKeySet) {
            List listB = bVar.b().b();
            if (listB != null) {
                Iterator it = listB.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    in.swiggy.android.tejas.feature.listing.facets.model.e eVar = (in.swiggy.android.tejas.feature.listing.facets.model.e) next;
                    if (map.get(eVar.j()) == null && Intrinsics.e(eVar.j(), str2)) {
                        break;
                    }
                }
                in.swiggy.android.tejas.feature.listing.facets.model.e eVar2 = (in.swiggy.android.tejas.feature.listing.facets.model.e) next;
                if (eVar2 != null && (strK = eVar2.k()) != null) {
                    arrayList2.add(strK);
                }
            }
        }
        Collection<List> collectionValues = mapC.values();
        collectionValues.getClass();
        for (List list : collectionValues) {
            ArrayList arrayList3 = new ArrayList();
            Collection collectionValues2 = map.values();
            collectionValues2.getClass();
            Collection<List> collection = collectionValues2;
            ArrayList arrayList4 = new ArrayList(b0.q(collection, 10));
            for (List list2 : collection) {
                list2.getClass();
                List list3 = list2;
                ArrayList arrayList5 = new ArrayList(b0.q(list3, 10));
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    arrayList5.add(Boolean.valueOf(arrayList3.add(((Facet) it2.next()).getId())));
                }
                arrayList4.add(arrayList5);
            }
            list.getClass();
            ArrayList arrayList6 = new ArrayList();
            for (Object obj : list) {
                if (!arrayList3.contains(((Facet) obj).getId())) {
                    arrayList6.add(obj);
                }
            }
            ArrayList arrayList7 = new ArrayList(b0.q(arrayList6, 10));
            Iterator it3 = arrayList6.iterator();
            while (it3.hasNext()) {
                arrayList7.add(((Facet) it3.next()).getTitle());
            }
            arrayList.addAll(arrayList7);
        }
        Map mapG = p0.g(new Pair("attributeName", arrayList2.toString()), new Pair("filtersApplied", arrayList.toString()));
        try {
            Gson gson = m.t().f31976a;
            String json = gson == null ? gson.toJson(mapG) : GsonInstrumentation.toJson(gson, mapG);
            if (json == null) {
                json = "-";
            }
            str = json;
        } catch (Exception e2) {
            w.l("InlineFiltersViewModel", e2);
            str = "-";
        }
        in.swiggy.android.facets.a aVar = gVar.O;
        if (aVar != null) {
            in.swiggy.android.facets.a.Y(aVar, bVar.c(), gVar.x, gVar.w, false, 24);
        }
        in.swiggy.android.analytics.interfaces.a aVarK = gVar.k();
        in.swiggy.android.analytics.interfaces.a aVarK2 = gVar.k();
        AnalyticsData analyticsDataL = gVar.l();
        String str3 = (analyticsDataL == null || (screenName = analyticsDataL.getScreenName()) == null) ? "-" : screenName;
        AnalyticsData analyticsDataL2 = gVar.l();
        String str4 = (analyticsDataL2 == null || (value = analyticsDataL2.getValue()) == null) ? "-" : value;
        HashMap mapF0 = gVar.F0();
        mapF0.put("vposw", String.valueOf(gVar.f73607e));
        mapF0.put("widgetId", bVar.getWidgetId());
        aVarK.d(aVarK2.s(str3, "click-apply-filter", str4, 9999, str, mapF0));
        return Unit.f87273a;
    }
}
