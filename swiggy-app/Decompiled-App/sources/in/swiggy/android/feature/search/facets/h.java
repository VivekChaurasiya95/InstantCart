package in.swiggy.android.feature.search.facets;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.feature.listing.facets.model.UIType;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends f {
    public final FilterUiType l2;
    public final boolean m2;
    public final String n2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(FilterUiType filterUiType, AnalyticsData analyticsData, boolean z) {
        super(analyticsData);
        filterUiType.getClass();
        this.l2 = filterUiType;
        this.m2 = z;
        this.n2 = "search_facet_tool_tip_shown";
    }

    @Override // in.swiggy.android.feature.search.facets.f
    public final void F0(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, int i2) {
        AnalyticsData analyticsData = this.f50292a;
        if (analyticsData != null) {
            analyticsData.setPosition(Integer.valueOf(i2));
        }
        for (in.swiggy.android.tejas.feature.listing.facets.model.d dVar : eVar.e()) {
            if (dVar.a().getSelected()) {
                I0(eVar, dVar.a());
            }
        }
        k kVar = new k(eVar, analyticsData != null ? analyticsData.copyWithModifiedValue(in.swiggy.android.utils.c.d(14, h1().getString(in.swiggy.android.filters.h.filter), null)) : null, BusinessLine.Food, new androidx.compose.foundation.contextmenu.i(21, this, eVar));
        dagger.b bVar = this.f50296f;
        if (bVar == null) {
            Intrinsics.l("itemFacetGroupViewModelMembersInjector");
            throw null;
        }
        bVar.injectMembers(kVar);
        kVar.init();
        this.U.add(kVar);
    }

    @Override // in.swiggy.android.feature.search.facets.f
    public final boolean K1() {
        String string = i1().getString("show_swiggy_one_benefits_filter_v4", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        if (string == null) {
            string = "";
        }
        return com.facebook.appevents.j.O(string, false);
    }

    @Override // in.swiggy.android.feature.search.facets.f
    public final FilterUiType T0() {
        return this.l2;
    }

    @Override // in.swiggy.android.feature.search.facets.f
    public final in.swiggy.android.mvvm.base.a U0(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, in.swiggy.android.tejas.feature.listing.facets.model.d dVar, int i2, AnalyticsData analyticsData, UIType uIType, c cVar) {
        in.swiggy.android.viewmodels.h hVar = new in.swiggy.android.viewmodels.h(eVar, dVar, i2, analyticsData, ((Boolean) this.i2.getF87262a()).booleanValue(), cVar, this.m2, uIType);
        dagger.b bVar = this.f50297g;
        if (bVar != null) {
            bVar.injectMembers(hVar);
            return hVar;
        }
        Intrinsics.l("itemFacetViewModelV2MembersInjector");
        throw null;
    }

    @Override // in.swiggy.android.feature.search.facets.f
    public final in.swiggy.android.mvvm.base.a X0(List list, AnalyticsData analyticsData, int i2, Map map) {
        in.swiggy.android.viewmodels.l lVar = new in.swiggy.android.viewmodels.l(list, analyticsData, map, false, this.l2, BusinessLine.Food, false, new g(this, 0), this.m2, 72);
        dagger.b bVar = this.f50299i;
        if (bVar == null) {
            Intrinsics.l("itemSortViewModelV2MembersInjector");
            throw null;
        }
        bVar.injectMembers(lVar);
        lVar.init();
        return lVar;
    }

    @Override // in.swiggy.android.feature.search.facets.f
    public final void z1(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, Facet facet, Map map) {
        eVar.getClass();
        facet.getClass();
        this.F = false;
        super.z1(eVar, facet, map);
    }
}
