package in.swiggy.android.widget.inlineFilters.viewmodels;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.listingkit.interfaces.w;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.feature.listing.facets.model.FacetSelectionType;
import in.swiggy.android.tejas.feature.listing.facets.model.l;
import in.swiggy.android.tejas.feature.listing.facets.model.n;
import in.swiggy.android.widget.dish.compose.factory.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends in.swiggy.android.listingkit.widgets.d implements in.swiggy.android.feature.home.stackedwidget.d, in.swiggy.android.listingkit.interfaces.a, w {
    public final ObservableArrayList A;
    public final ObservableBoolean B;
    public final ObservableInt C;
    public final FilterUiType D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public final Lazy I;
    public final Lazy J;
    public final Lazy K;
    public final Lazy L;
    public final Lazy M;
    public final Lazy N;
    public in.swiggy.android.facets.a O;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.instamart.inlineFilters.data.b f73604a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f73605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f73606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f73607e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f73608f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final BusinessLine f73609g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f73610h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public dagger.a f73611i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public dagger.a f73612j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public dagger.a f73613k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public dagger.a f73614l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public dagger.a f73615m;
    public dagger.a n;
    public in.swiggy.android.commonsui.lifecycle.a o;
    public dagger.b p;
    public dagger.b q;
    public IFeatureFlags r;
    public final ObservableBoolean s;
    public boolean t;
    public final LinkedHashMap u;
    public final HashMap v;
    public Pair w;
    public String x;
    public final ObservableInt y;
    public final ObservableField z;

    public g(in.swiggy.android.tejas.instamart.inlineFilters.data.b bVar, String str, in.swiggy.android.commons.utils.contextservice.c cVar, k kVar, int i2, Function0 function0, BusinessLine businessLine) {
        str.getClass();
        cVar.getClass();
        kVar.getClass();
        businessLine.getClass();
        this.f73604a = bVar;
        this.b = str;
        this.f73605c = cVar;
        this.f73606d = kVar;
        this.f73607e = i2;
        this.f73608f = function0;
        this.f73609g = businessLine;
        this.s = new ObservableBoolean(true);
        this.u = new LinkedHashMap();
        this.v = new HashMap();
        this.y = new ObservableInt(0);
        this.z = new ObservableField();
        this.A = new ObservableArrayList();
        this.B = new ObservableBoolean(false);
        this.C = new ObservableInt();
        this.D = FilterUiType.New;
        this.E = LazyKt.lazy(new f(this, 4));
        this.F = LazyKt.lazy(new f(this, 5));
        this.G = LazyKt.lazy(new f(this, 6));
        this.H = LazyKt.lazy(new f(this, 7));
        this.I = LazyKt.lazy(new f(this, 8));
        this.J = LazyKt.lazy(new f(this, 9));
        this.K = LazyKt.lazy(new f(this, 10));
        this.L = LazyKt.lazy(new f(this, 0));
        this.M = LazyKt.lazy(new f(this, 1));
        this.N = LazyKt.lazy(new f(this, 2));
    }

    public final HashMap F0() {
        ArrayList arrayList;
        HashMap mapP = androidx.compose.ui.unit.a.p("bl", "IM");
        dagger.a aVar = this.n;
        if (aVar == null) {
            Intrinsics.l("storeIdRepository");
            throw null;
        }
        in.swiggy.android.instamart.repository.k kVar = (in.swiggy.android.instamart.repository.k) aVar.get();
        kVar.getClass();
        String strF = kVar.f(StoreType.PRIMARY);
        if (strF == null) {
            strF = "-";
        }
        mapP.put("storeId", strF);
        Function0 function0 = this.f73608f;
        if (function0 != null && (arrayList = (ArrayList) function0.invoke()) != null) {
            x0.w(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, arrayList, mapP, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY);
        }
        return mapP;
    }

    public final AnalyticsData I0(Facet facet, in.swiggy.android.tejas.feature.listing.facets.model.e eVar, int i2) {
        String str;
        String value;
        String screenName;
        facet.getClass();
        String str2 = Q0(eVar.j(), facet.getId()) ? "selected" : "not_selected";
        Pair pair = new Pair("filterName", facet.getTitle());
        Pair pair2 = new Pair("filterType", "filter button");
        int i3 = i2 + 1;
        Pair pair3 = new Pair("hPosPill", String.valueOf(i3));
        String strJ = eVar.j();
        strJ.getClass();
        Map mapG = p0.g(pair, pair2, pair3, new Pair("smartFilter", StringsKt.K(strJ, "#RTB", false) ? "T" : "F"), new Pair("inlineFilter", "true"), new Pair("state", str2));
        try {
            Gson gson = m.t().f31976a;
            String json = gson == null ? gson.toJson(mapG) : GsonInstrumentation.toJson(gson, mapG);
            if (json == null) {
                json = "-";
            }
            str = json;
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("InlineFiltersViewModel", e2);
            str = "-";
        }
        AnalyticsData analyticsDataL = l();
        String str3 = (analyticsDataL == null || (screenName = analyticsDataL.getScreenName()) == null) ? "-" : screenName;
        AnalyticsData analyticsDataL2 = l();
        String str4 = (analyticsDataL2 == null || (value = analyticsDataL2.getValue()) == null) ? "-" : value;
        Integer numValueOf = Integer.valueOf(i3);
        HashMap mapF0 = F0();
        mapF0.put("vposw", String.valueOf(this.f73607e));
        mapF0.put("widgetId", this.f73604a.getWidgetId());
        return new AnalyticsData(str3, str4, str, "impression-filters-pill", "click-filter-pill", numValueOf, null, mapF0, 64, null);
    }

    public final in.swiggy.android.widget.inlineFilters.models.c K0() {
        return (in.swiggy.android.widget.inlineFilters.models.c) this.F.getF87262a();
    }

    public final in.swiggy.android.mxn.grid.nativemxn.c M0() {
        return (in.swiggy.android.mxn.grid.nativemxn.c) this.I.getF87262a();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00ad  */
    public final boolean P0() {
        List listR0;
        HashMap map = this.v;
        int size = map.size();
        in.swiggy.android.tejas.instamart.inlineFilters.data.b bVar = this.f73604a;
        if (size != bVar.c().size() || !Intrinsics.e(bVar.c().keySet(), map.keySet())) {
            return true;
        }
        Iterator it = bVar.c().entrySet().iterator();
        while (true) {
            int i2 = 0;
            if (!it.hasNext()) {
                return false;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (map.get(entry.getKey()) == null) {
                return true;
            }
            Iterable iterable = (Iterable) entry.getValue();
            ArrayList arrayList = new ArrayList(b0.q(iterable, 10));
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                arrayList.add(((Facet) it2.next()).getId());
            }
            List listR1 = CollectionsKt.r0(arrayList);
            List list = (List) map.get(entry.getKey());
            if (list != null) {
                List list2 = list;
                ArrayList arrayList2 = new ArrayList(b0.q(list2, 10));
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    arrayList2.add(((Facet) it3.next()).getId());
                }
                listR0 = CollectionsKt.r0(arrayList2);
                if (listR0 == null) {
                    listR0 = EmptyList.f87280a;
                }
            } else {
                listR0 = EmptyList.f87280a;
            }
            if (listR0.size() != listR1.size()) {
                return true;
            }
            for (Object obj : listR0) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    a0.p();
                    throw null;
                }
                if (!Intrinsics.e((String) obj, listR1.get(i2))) {
                    return true;
                }
                i2 = i3;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0032 A[RETURN] */
    public final boolean Q0(String str, String str2) {
        List list = (List) this.f73604a.c().get(str);
        if (list != null) {
            Iterator it = list.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                if (!Intrinsics.e(((Facet) it.next()).getId(), str2)) {
                    i2++;
                } else if (i2 != -1) {
                    return true;
                }
            }
            i2 = -1;
            if (i2 != -1) {
                return true;
            }
        }
        return false;
    }

    @Override // in.swiggy.android.feature.home.stackedwidget.d
    public final int c1(int i2) {
        return ((i2 % M0().f59448m) * M0().f59444i) / M0().f59448m;
    }

    @Override // in.swiggy.android.feature.home.stackedwidget.d
    public final int e1(int i2) {
        int size = this.A.size() - M0().f59448m;
        Lazy lazy = this.G;
        return i2 >= size ? M0().f59446k - ((Number) lazy.getF87262a()).intValue() : (M0().f59447l - ((Number) lazy.getF87262a()).intValue()) / 2;
    }

    @Override // in.swiggy.android.feature.home.stackedwidget.d
    public final int i0(int i2) {
        return i2 < M0().f59448m ? M0().f59445j : (M0().f59447l - ((Number) this.G.getF87262a()).intValue()) / 2;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0069  */
    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        List list;
        String str;
        String value;
        String screenName;
        Object next;
        l lVarN;
        in.swiggy.android.tejas.instamart.inlineFilters.data.b bVar = this.f73604a;
        List listB = bVar.b().b();
        ObservableField observableField = this.z;
        Object obj = observableField.b;
        ObservableBoolean observableBoolean = this.s;
        if (obj == null && (list = listB) != null && !list.isEmpty()) {
            List listB2 = bVar.b().b();
            if (listB2 != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listB2) {
                    if (((in.swiggy.android.tejas.feature.listing.facets.model.e) obj2).r() == FacetSelectionType.RANGE) {
                        arrayList.add(obj2);
                    }
                }
                in.swiggy.android.tejas.feature.listing.facets.model.e eVar = (in.swiggy.android.tejas.feature.listing.facets.model.e) CollectionsKt.W(0, arrayList);
                if (eVar != null) {
                    Pair pair = this.w;
                    if (pair == null) {
                        lVarN = eVar.n();
                    } else {
                        Object obj3 = pair.b;
                        lVarN = obj3 != null ? (l) obj3 : eVar.n();
                        if (lVarN == null) {
                            lVarN = eVar.n();
                        }
                    }
                    this.w = new Pair(eVar.j(), lVarN);
                }
            }
            List<n> listE = bVar.b().e();
            if (listE != null) {
                for (n nVar : listE) {
                    if (nVar.c()) {
                        nVar.k();
                    }
                }
            }
            List listE2 = bVar.b().e();
            if (listE2 != null) {
                Iterator it = listE2.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!((n) next).h());
                n nVar2 = (n) next;
                if (nVar2 != null) {
                    this.x = nVar2.e();
                }
            }
            listB.getClass();
            List<in.swiggy.android.tejas.feature.listing.facets.model.e> list2 = listB;
            for (in.swiggy.android.tejas.feature.listing.facets.model.e eVar2 : list2) {
                List listE3 = eVar2.e();
                ArrayList<in.swiggy.android.tejas.feature.listing.facets.model.d> arrayList2 = new ArrayList();
                for (Object obj4 : listE3) {
                    if (((in.swiggy.android.tejas.feature.listing.facets.model.d) obj4).a().getSelected()) {
                        arrayList2.add(obj4);
                    }
                }
                for (in.swiggy.android.tejas.feature.listing.facets.model.d dVar : arrayList2) {
                    Object obj5 = bVar.c().get(eVar2.j());
                    HashMap map = this.v;
                    if (obj5 == null) {
                        bVar.c().put(eVar2.j(), new ArrayList());
                        map.put(eVar2.j(), new ArrayList());
                    }
                    if (!Q0(eVar2.j(), dVar.a().getId())) {
                        List list3 = (List) bVar.c().get(eVar2.j());
                        if (list3 != null) {
                            list3.add(dVar.a());
                        }
                        List list4 = (List) map.get(eVar2.j());
                        if (list4 != null) {
                            list4.add(dVar.a());
                        }
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj6 : list2) {
                in.swiggy.android.tejas.feature.listing.facets.model.e eVar3 = (in.swiggy.android.tejas.feature.listing.facets.model.e) obj6;
                if (eVar3.m() && !eVar3.e().isEmpty()) {
                    arrayList3.add(obj6);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            c cVar = new c(arrayList4, this.o, K0().b);
            j jVar = new j(6, arrayList3, this, arrayList4);
            ObservableInt observableInt = cVar.f73590f;
            p.b(observableInt, jVar);
            dagger.b bVar2 = this.p;
            if (bVar2 == null) {
                Intrinsics.l("facetTabGridMemberInjector");
                throw null;
            }
            bVar2.injectMembers(cVar);
            ArrayList arrayList5 = new ArrayList(b0.q(arrayList3, 10));
            Iterator it2 = arrayList3.iterator();
            int i2 = 0;
            while (it2.hasNext()) {
                Object next2 = it2.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    a0.p();
                    throw null;
                }
                in.swiggy.android.tejas.feature.listing.facets.model.e eVar4 = (in.swiggy.android.tejas.feature.listing.facets.model.e) next2;
                String strK = eVar4.k();
                String strJ = eVar4.j();
                boolean z = K0().b;
                List list5 = (List) bVar.c().get(eVar4.j());
                int size = list5 != null ? list5.size() : 0;
                e eVar5 = new e(cVar);
                in.swiggy.android.tejas.instamart.inlineFilters.data.b bVar3 = bVar;
                Iterator it3 = it2;
                Pair pair2 = new Pair("filterName", eVar4.k());
                Pair pair3 = new Pair("filterType", "open filter");
                Pair pair4 = new Pair("hPosPill", String.valueOf(i3));
                String strJ2 = eVar4.j();
                strJ2.getClass();
                Map mapG = p0.g(pair2, pair3, pair4, new Pair("smartFilter", StringsKt.K(strJ2, "#RTB", false) ? "T" : "F"), new Pair("inlineFilter", "true"));
                try {
                    Gson gson = m.t().f31976a;
                    String json = gson == null ? gson.toJson(mapG) : GsonInstrumentation.toJson(gson, mapG);
                    if (json == null) {
                        json = "-";
                    }
                    str = json;
                } catch (Exception e2) {
                    in.swiggy.android.commons.utils.w.l("InlineFiltersViewModel", e2);
                    str = "-";
                }
                AnalyticsData analyticsDataL = l();
                String str2 = (analyticsDataL == null || (screenName = analyticsDataL.getScreenName()) == null) ? "-" : screenName;
                AnalyticsData analyticsDataL2 = l();
                String str3 = (analyticsDataL2 == null || (value = analyticsDataL2.getValue()) == null) ? "-" : value;
                Integer numValueOf = Integer.valueOf(i3);
                HashMap mapF0 = F0();
                mapF0.put("vposw", String.valueOf(this.f73607e));
                mapF0.put("widgetId", bVar3.getWidgetId());
                a aVar = new a(strK, strJ, observableInt, i2, z, size, eVar5, new AnalyticsData(str2, str3, str, "impression-filter-attribute", "click-filter-attribute", numValueOf, null, mapF0, 64, null));
                dagger.b bVar4 = this.q;
                if (bVar4 == null) {
                    Intrinsics.l("facetTabGridItemsMemberInjector");
                    throw null;
                }
                bVar4.injectMembers(aVar);
                aVar.init();
                arrayList5.add(aVar);
                i2 = i3;
                bVar = bVar3;
                it2 = it3;
            }
            in.swiggy.android.tejas.instamart.inlineFilters.data.b bVar5 = bVar;
            arrayList4.addAll(arrayList5);
            observableField.f(cVar);
            c cVar2 = (c) observableField.b;
            if (cVar2 != null) {
                cVar2.f73590f.f(0);
            }
            c cVar3 = (c) observableField.b;
            if (cVar3 != null) {
                cVar3.init();
            }
            observableBoolean.f(!bVar5.c().isEmpty());
        }
        observableBoolean.f(P0());
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f73610h;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        Map<String, String> extraData;
        in.swiggy.android.tejas.instamart.inlineFilters.data.b bVar = this.f73604a;
        AnalyticsData analyticsDataA = bVar.b().a();
        if (analyticsDataA == null) {
            return null;
        }
        Integer numValueOf = Integer.valueOf(this.f73607e + 1);
        HashMap mapF0 = F0();
        AnalyticsData analyticsDataA2 = bVar.b().a();
        if (analyticsDataA2 != null && (extraData = analyticsDataA2.getExtraData()) != null) {
            mapF0.putAll(extraData);
        }
        return AnalyticsData.copy$default(analyticsDataA, null, null, null, null, null, numValueOf, null, mapF0, 95, null);
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        if (!((Boolean) this.J.getF87262a()).booleanValue()) {
            super.n();
            return;
        }
        in.swiggy.android.commonsui.lifecycle.a aVar = this.o;
        if (!(aVar != null ? aVar.f32296a : true) || this.t) {
            return;
        }
        this.t = true;
        super.n();
        ObservableInt observableInt = this.y;
        observableInt.f(observableInt.b + 1);
    }

    @Override // in.swiggy.android.mvvm.lifecycle.a, in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        ObservableField observableField = this.z;
        c cVar = (c) observableField.b;
        if (cVar != null) {
            cVar.onRelease();
        }
        observableField.f(null);
        ObservableArrayList observableArrayList = this.A;
        Iterator<T> it = observableArrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.mvvm.base.a) it.next()).onRelease();
        }
        observableArrayList.clear();
        LinkedHashMap linkedHashMap = this.u;
        Iterator it2 = linkedHashMap.entrySet().iterator();
        while (it2.hasNext()) {
            Iterator it3 = ((Iterable) ((Map.Entry) it2.next()).getValue()).iterator();
            while (it3.hasNext()) {
                ((in.swiggy.android.mvvm.base.a) it3.next()).onRelease();
            }
        }
        linkedHashMap.clear();
        super.onRelease();
    }

    @Override // in.swiggy.android.feature.home.stackedwidget.d
    public final int t1(int i2) {
        return (((M0().f59448m - 1) - (i2 % M0().f59448m)) * M0().f59444i) / M0().f59448m;
    }

    @Override // in.swiggy.android.listingkit.interfaces.w
    public final void w1() {
        n();
        c cVar = (c) this.z.b;
        if (cVar != null) {
            cVar.w1();
        }
    }
}
