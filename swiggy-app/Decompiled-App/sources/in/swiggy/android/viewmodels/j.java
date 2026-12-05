package in.swiggy.android.viewmodels;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.facets.model.UIType;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.x;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final class j extends h implements in.swiggy.localsearch.searchable.h {
    public final in.swiggy.android.feature.search.facets.a q;

    public j(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, in.swiggy.android.tejas.feature.listing.facets.model.d dVar, int i2, AnalyticsData analyticsData, boolean z, Function0 function0, UIType uIType, in.swiggy.android.feature.search.facets.a aVar) {
        super(eVar, dVar, i2, analyticsData, z, function0, false, uIType);
        this.q = aVar;
    }

    @Override // in.swiggy.localsearch.searchable.h
    public final List getNestedProperties() {
        return EmptyList.f87280a;
    }

    @Override // in.swiggy.localsearch.searchable.h
    public final List getProperties() {
        in.swiggy.localsearch.searchable.f fVar = new in.swiggy.localsearch.searchable.f(1.0f, 0.5f, 0.25f);
        return z.c(new in.swiggy.localsearch.text.b(this.f68497j.getTitle(), 1.0f, x.U(new in.swiggy.localsearch.searchable.g[]{new in.swiggy.localsearch.searchable.a(fVar), new in.swiggy.localsearch.searchable.c(fVar), new in.swiggy.localsearch.searchable.b(fVar)})));
    }

    @Override // in.swiggy.localsearch.searchable.h
    public final float getWeight() {
        return 1.0f;
    }
}
