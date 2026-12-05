package in.swiggy.android.discovery.viewmodels;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.feature.listing.facets.model.FacetSelectionRequest;
import in.swiggy.android.tejas.feature.listing.facets.model.FacetSelectionType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.d0;

/* JADX INFO: loaded from: classes6.dex */
public final class y extends e {
    public final in.swiggy.android.tejas.feature.listing.facets.model.b X2;
    public in.swiggy.android.listingkit.handlers.c Y2;
    public final String Z2;
    public AnalyticsData a3;
    public ArrayList b3;
    public final HashMap c3;
    public final HashMap d3;
    public final HashMap e3;
    public final ObservableField f3;
    public final ObservableBoolean g3;
    public final ObservableBoolean h3;
    public Function0 i3;
    public in.swiggy.android.analytics.interfaces.a j3;
    public in.swiggy.dls.common_component_kit.model.n k3;
    public ArrayList l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(in.swiggy.android.tejas.feature.listing.facets.model.b bVar, in.swiggy.android.listingkit.handlers.c cVar, String str, in.swiggy.android.listingkit.handlers.a aVar) {
        super(bVar, BusinessLine.Events, FilterUiType.Old, str, aVar, 388);
        bVar.getClass();
        str.getClass();
        this.X2 = bVar;
        this.Y2 = cVar;
        this.Z2 = str;
        this.a3 = null;
        this.c3 = new HashMap();
        this.d3 = new HashMap();
        this.e3 = new HashMap();
        this.f3 = new ObservableField();
        this.g3 = new ObservableBoolean(false);
        this.h3 = new ObservableBoolean();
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
        t2();
        try {
            String strS2 = s2();
            in.swiggy.android.analytics.interfaces.a aVar = this.j3;
            if (aVar == null) {
                Intrinsics.l("swiggyEventHandler");
                throw null;
            }
            in.swiggy.android.analytics.gtm.c cVarQ = aVar.q(this.Z2, "event-list-impression", "event-list-filter", "", strS2);
            in.swiggy.android.analytics.interfaces.a aVar2 = this.j3;
            if (aVar2 != null) {
                aVar2.a(cVarQ);
            } else {
                Intrinsics.l("swiggyEventHandler");
                throw null;
            }
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("RadialFilterViewModel", e2);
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

    public final in.swiggy.dls.common_component_kit.model.n r2() {
        in.swiggy.dls.common_component_kit.model.n nVar = this.k3;
        if (nVar != null) {
            return nVar;
        }
        ArrayList arrayList = this.b3;
        if (arrayList == null || arrayList.isEmpty()) {
            this.b3 = t2();
        }
        ArrayList arrayList2 = this.b3;
        ArrayList arrayList3 = new ArrayList();
        if (arrayList2 != null) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                Facet facetA = ((in.swiggy.android.tejas.feature.listing.facets.model.d) it.next()).a();
                arrayList3.add(new in.swiggy.dls.common_component_kit.model.m(facetA.getId(), facetA.getTitle()));
                this.c3.put(facetA.getId(), facetA);
            }
        }
        in.swiggy.dls.common_component_kit.model.n nVar2 = new in.swiggy.dls.common_component_kit.model.n(arrayList3, new in.swiggy.android.dinersone.ui.scenes.a(this, 12));
        this.k3 = nVar2;
        return nVar2;
    }

    public final String s2() {
        ArrayList arrayList = this.b3;
        String strB0 = arrayList != null ? CollectionsKt.b0(arrayList, ",", null, null, null, 62) : null;
        try {
            int iC = this.X2.a().c();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            d0 d0VarB = kotlinx.serialization.json.m.b(Integer.valueOf(iC));
            d0VarB.getClass();
            d0 d0VarC = kotlinx.serialization.json.m.c(strB0);
            d0VarC.getClass();
            return new kotlinx.serialization.json.z(linkedHashMap).toString();
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l(y.class.getSimpleName(), e2);
            return "";
        }
    }

    public final ArrayList t2() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap map = this.e3;
        map.clear();
        int i2 = 0;
        for (Object obj : this.X2.a().d()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.android.tejas.feature.listing.facets.model.e eVar = (in.swiggy.android.tejas.feature.listing.facets.model.e) obj;
            FacetSelectionType facetSelectionTypeR = eVar.r();
            FacetSelectionType facetSelectionType = FacetSelectionType.MULTI_SELECT;
            if (facetSelectionTypeR != facetSelectionType) {
                facetSelectionType = FacetSelectionType.SINGLE_SELECT;
            }
            map.put(eVar.j(), facetSelectionType);
            int i4 = 0;
            for (Object obj2 : eVar.e()) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    a0.p();
                    throw null;
                }
                in.swiggy.android.tejas.feature.listing.facets.model.d dVar = (in.swiggy.android.tejas.feature.listing.facets.model.d) obj2;
                arrayList.add(dVar);
                arrayList2.add(new in.swiggy.android.tejas.feature.listing.facets.model.f(dVar, eVar.j()));
                i4 = i5;
            }
            i2 = i3;
        }
        this.l3 = arrayList2;
        return arrayList;
    }

    @Override // in.swiggy.android.discovery.viewmodels.e, in.swiggy.android.searchresults.interfaces.a
    public final void u0(AnalyticsData analyticsData) {
        this.a3 = analyticsData;
    }

    public final void u2(boolean z) {
        Function0 function0;
        ArrayList arrayList = new ArrayList();
        Collection<List> collectionValues = this.d3.values();
        collectionValues.getClass();
        for (List list : collectionValues) {
            list.getClass();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((FacetSelectionRequest) it.next()).getValue());
            }
        }
        ObservableField observableField = this.f3;
        observableField.f(arrayList);
        observableField.b();
        if (!z || (function0 = this.i3) == null) {
            return;
        }
        function0.invoke();
    }
}
