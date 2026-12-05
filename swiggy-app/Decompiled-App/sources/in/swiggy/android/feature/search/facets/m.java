package in.swiggy.android.feature.search.facets;

import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class m implements in.swiggy.android.mvvm.base.a, in.swiggy.android.listingkit.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f50319a;
    public in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f50320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f50321d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f50322e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f50323f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Font f50324g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f50325h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f50326i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AnalyticsData f50327j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f50328k;

    public m(in.swiggy.android.tejas.feature.listing.facets.model.d dVar, int i2, AnalyticsData analyticsData, c cVar) {
        this.f50319a = cVar;
        Facet facetA = dVar.a();
        final int i3 = 0;
        Facet.b(facetA, false, 2015).toString();
        this.f50320c = facetA.getTitle();
        String subtitle = facetA.getSubtitle();
        this.f50321d = subtitle;
        final int i4 = 1;
        this.f50322e = subtitle != null;
        boolean selected = facetA.getSelected();
        this.f50323f = selected;
        this.f50324g = selected ? Font.Bold : Font.Medium;
        this.f50325h = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.search.facets.l
            public final /* synthetic */ m b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iA;
                int iA2;
                int i5 = i3;
                m mVar = this.b;
                switch (i5) {
                    case 0:
                        return Integer.valueOf(mVar.f50323f ? mVar.a().a(in.swiggy.android.filters.c.search_facet_selected_border) : mVar.a().a(in.swiggy.android.filters.c.blackGrape100_90));
                    default:
                        int iN = mVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_1dp);
                        float fN = mVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_8dp);
                        if (mVar.f50323f) {
                            iA = mVar.a().a(in.swiggy.android.filters.c.search_facet_selected_bg);
                            iA2 = mVar.a().a(in.swiggy.android.filters.c.search_facet_selected_border);
                        } else {
                            iA = mVar.a().a(in.swiggy.android.filters.c.search_facet_unselected_bg);
                            iA2 = mVar.a().a(in.swiggy.android.filters.c.search_facet_unselected_border);
                        }
                        return new in.swiggy.android.listingkit.model.a(fN, iA, iA2, iN);
                }
            }
        });
        this.f50326i = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.search.facets.l
            public final /* synthetic */ m b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iA;
                int iA2;
                int i5 = i4;
                m mVar = this.b;
                switch (i5) {
                    case 0:
                        return Integer.valueOf(mVar.f50323f ? mVar.a().a(in.swiggy.android.filters.c.search_facet_selected_border) : mVar.a().a(in.swiggy.android.filters.c.blackGrape100_90));
                    default:
                        int iN = mVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_1dp);
                        float fN = mVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_8dp);
                        if (mVar.f50323f) {
                            iA = mVar.a().a(in.swiggy.android.filters.c.search_facet_selected_bg);
                            iA2 = mVar.a().a(in.swiggy.android.filters.c.search_facet_selected_border);
                        } else {
                            iA = mVar.a().a(in.swiggy.android.filters.c.search_facet_unselected_bg);
                            iA2 = mVar.a().a(in.swiggy.android.filters.c.search_facet_unselected_border);
                        }
                        return new in.swiggy.android.listingkit.model.a(fN, iA, iA2, iN);
                }
            }
        });
        AnalyticsData analyticsData2 = dVar.getAnalyticsData();
        if (analyticsData2 != null) {
            analyticsData2.setPosition(Integer.valueOf(i2));
        }
        if (analyticsData != null) {
            analyticsData.setPosition(Integer.valueOf(i2));
        }
        this.f50327j = analyticsData == null ? dVar.getAnalyticsData() : analyticsData;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.gtm.c G1(in.swiggy.android.analytics.gtm.c cVar) {
        cVar.getClass();
        AnalyticsData analyticsData = this.f50327j;
        cVar.f30022h = analyticsData != null ? analyticsData.getValue() : null;
        return cVar;
    }

    public final in.swiggy.android.mvvm.services.k a() {
        in.swiggy.android.mvvm.services.k kVar = this.b;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f50328k;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f50327j;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.d
    public final void onClick() {
        super.onClick();
        this.f50319a.invoke();
    }
}
