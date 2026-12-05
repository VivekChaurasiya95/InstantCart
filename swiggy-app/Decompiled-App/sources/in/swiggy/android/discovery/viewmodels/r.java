package in.swiggy.android.discovery.viewmodels;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.feature.listing.facets.model.FacetSelectionRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.d0;

/* JADX INFO: loaded from: classes6.dex */
public final class r extends e {
    public final in.swiggy.android.tejas.feature.listing.facets.model.b X2;
    public in.swiggy.android.listingkit.handlers.c Y2;
    public final String Z2;
    public AnalyticsData a3;
    public String b3;
    public ArrayList c3;
    public final ObservableField d3;
    public Function0 e3;
    public final ObservableBoolean f3;
    public final ObservableField g3;
    public final HashMap h3;
    public boolean i3;
    public final ObservableBoolean j3;
    public final ObservableBoolean k3;
    public final ObservableBoolean l3;
    public in.swiggy.android.analytics.interfaces.a m3;
    public final ObservableField n3;
    public in.swiggy.android.dinersone.dataModels.a o3;
    public final String p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(in.swiggy.android.tejas.feature.listing.facets.model.b bVar, in.swiggy.android.listingkit.handlers.c cVar, String str, in.swiggy.android.listingkit.handlers.a aVar) {
        String strJ;
        super(bVar, BusinessLine.Events, FilterUiType.Old, str, aVar, 388);
        bVar.getClass();
        str.getClass();
        this.X2 = bVar;
        this.Y2 = cVar;
        this.Z2 = str;
        this.a3 = null;
        this.b3 = "";
        this.d3 = new ObservableField("");
        this.f3 = new ObservableBoolean(false);
        this.g3 = new ObservableField();
        this.h3 = new HashMap();
        this.j3 = new ObservableBoolean(false);
        this.k3 = new ObservableBoolean(false);
        this.l3 = new ObservableBoolean(false);
        this.n3 = new ObservableField();
        in.swiggy.android.tejas.feature.listing.facets.model.e eVar = (in.swiggy.android.tejas.feature.listing.facets.model.e) CollectionsKt.firstOrNull(bVar.a().d());
        this.p3 = (eVar == null || (strJ = eVar.j()) == null) ? "allScenes" : strJ;
    }

    @Override // in.swiggy.android.feature.search.facets.f
    public final void D1(in.swiggy.android.listingkit.handlers.c cVar) {
        this.Y2 = cVar;
    }

    @Override // in.swiggy.android.feature.search.facets.f
    public final in.swiggy.android.listingkit.handlers.c f1() {
        return this.Y2;
    }

    @Override // in.swiggy.android.discovery.viewmodels.e, in.swiggy.android.feature.search.facets.f, in.swiggy.android.mvvm.base.a
    public final void init() {
        String screenName;
        String value;
        String impressionObjectName;
        ObservableArrayList observableArrayList = this.U;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar = this.X2;
        this.g3.f(new Pair(bVar, observableArrayList));
        try {
            String strC = in.swiggy.android.tejas.commons.utils.a.a().c(p0.e(new Pair("Scenes_count", Integer.valueOf(bVar.a().c()))));
            AnalyticsData analyticsDataK = bVar.a().k();
            if (analyticsDataK == null || (screenName = analyticsDataK.getScreenName()) == null) {
                screenName = "Do-Event-Home";
            }
            String str = screenName;
            AnalyticsData analyticsDataK2 = bVar.a().k();
            if (analyticsDataK2 == null || (value = analyticsDataK2.getValue()) == null) {
                value = "event-list-dropdown";
            }
            String str2 = value;
            AnalyticsData analyticsDataK3 = bVar.a().k();
            if (analyticsDataK3 == null || (impressionObjectName = analyticsDataK3.getImpressionObjectName()) == null) {
                impressionObjectName = "all-event-impression";
            }
            u2().a(u2().f(9999, str, impressionObjectName, str2, strC));
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("EventsDropDownFilterViewModel", e2);
        }
    }

    @Override // in.swiggy.android.discovery.viewmodels.e
    public final String j() {
        return this.Z2;
    }

    @Override // in.swiggy.android.discovery.viewmodels.e, in.swiggy.android.feature.search.facets.f
    public final AnalyticsData l() {
        return this.a3;
    }

    public final in.swiggy.android.dinersone.dataModels.a r2() {
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA;
        List listD;
        in.swiggy.android.tejas.feature.listing.facets.model.e eVar;
        in.swiggy.android.dinersone.dataModels.a aVar = this.o3;
        if (aVar != null) {
            return aVar;
        }
        Pair pair = (Pair) this.g3.b;
        this.d3.f((pair == null || (bVar = (in.swiggy.android.tejas.feature.listing.facets.model.b) pair.f87263a) == null || (aVarA = bVar.a()) == null || (listD = aVarA.d()) == null || (eVar = (in.swiggy.android.tejas.feature.listing.facets.model.e) CollectionsKt.firstOrNull(listD)) == null) ? null : eVar.k());
        ArrayList arrayList = this.c3;
        int i2 = 1;
        if (arrayList == null || arrayList.isEmpty()) {
            this.c3 = t2();
        }
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar2 = this.X2;
        in.swiggy.android.dinersone.dataModels.a aVar2 = new in.swiggy.android.dinersone.dataModels.a(bVar2.a().c(), bVar2.a().f(), this.c3, new q(this, 0), new q(this, i2), new q(this, 2), new q(this, 3), this.f3, new ObservableBoolean(false), new q(this, 4));
        this.o3 = aVar2;
        return aVar2;
    }

    public final void s2(String str) {
        Object next;
        str.getClass();
        this.b3 = str;
        if (this.o3 == null) {
            this.i3 = true;
            return;
        }
        ArrayList arrayList = this.c3;
        if (arrayList == null || (arrayList != null && arrayList.isEmpty())) {
            this.c3 = t2();
        }
        ArrayList arrayList2 = this.c3;
        Facet facetA = null;
        if (arrayList2 != null) {
            Iterator it = arrayList2.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.e(((in.swiggy.android.tejas.feature.listing.facets.model.d) next).a().getValue(), str));
            in.swiggy.android.tejas.feature.listing.facets.model.d dVar = (in.swiggy.android.tejas.feature.listing.facets.model.d) next;
            if (dVar != null) {
                facetA = dVar.a();
            }
        }
        if (facetA != null) {
            v2(facetA);
        }
    }

    public final ArrayList t2() {
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA;
        List listD;
        in.swiggy.android.tejas.feature.listing.facets.model.e eVar;
        ArrayList arrayList = new ArrayList();
        Pair pair = (Pair) this.g3.b;
        List listE = (pair == null || (bVar = (in.swiggy.android.tejas.feature.listing.facets.model.b) pair.f87263a) == null || (aVarA = bVar.a()) == null || (listD = aVarA.d()) == null || (eVar = (in.swiggy.android.tejas.feature.listing.facets.model.e) CollectionsKt.firstOrNull(listD)) == null) ? null : eVar.e();
        if (listE != null) {
            int i2 = 0;
            for (Object obj : listE) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    a0.p();
                    throw null;
                }
                arrayList.add(listE.get(i2));
                i2 = i3;
            }
        }
        return arrayList;
    }

    @Override // in.swiggy.android.discovery.viewmodels.e, in.swiggy.android.searchresults.interfaces.a
    public final void u0(AnalyticsData analyticsData) {
        this.a3 = analyticsData;
    }

    public final in.swiggy.android.analytics.interfaces.a u2() {
        in.swiggy.android.analytics.interfaces.a aVar = this.m3;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("swiggyEventHandler");
        throw null;
    }

    public final void v2(Facet facet) {
        String screenName;
        String value;
        String string;
        HashMap map = this.h3;
        map.clear();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new FacetSelectionRequest(facet.getValue(), facet.getTitle()));
        map.put(this.p3, arrayList);
        String title = facet.getTitle();
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar = this.X2;
        AnalyticsData analyticsDataK = bVar.a().k();
        if (analyticsDataK == null || (screenName = analyticsDataK.getScreenName()) == null) {
            screenName = "Do-Event-Home";
        }
        String str = screenName;
        AnalyticsData analyticsDataK2 = bVar.a().k();
        if (analyticsDataK2 == null || (value = analyticsDataK2.getValue()) == null) {
            value = "event-list-dropdown";
        }
        String str2 = value;
        in.swiggy.android.analytics.interfaces.a aVarU2 = u2();
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            d0 d0VarC = kotlinx.serialization.json.m.c(title);
            d0VarC.getClass();
            string = new kotlinx.serialization.json.z(linkedHashMap).toString();
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l(r.class.getSimpleName(), e2);
            string = "";
        }
        u2().d(aVarU2.q(str, "all-event-click-L2", str2, "", string));
        String title2 = facet.getTitle();
        ObservableField observableField = this.d3;
        observableField.f(title2);
        observableField.b();
        Function0 function0 = this.e3;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
