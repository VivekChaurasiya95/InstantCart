package in.swiggy.android.feature.search.facets;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class o implements in.swiggy.android.mvvm.base.a, in.swiggy.android.listingkit.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.feature.collection.compose.b f50330a;
    public in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f50331c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f50332d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f50333e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableBoolean f50334f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Font f50335g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f50336h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f50337i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f50338j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AnalyticsData f50339k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f50340l;

    public o(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, int i2, boolean z, int i3, String str, AnalyticsData analyticsData, in.swiggy.android.feature.collection.compose.b bVar) {
        str.getClass();
        this.f50330a = bVar;
        this.f50331c = str;
        this.f50332d = String.valueOf(i3);
        this.f50333e = z;
        final int i4 = 0;
        ObservableBoolean observableBoolean = new ObservableBoolean(false);
        this.f50334f = observableBoolean;
        this.f50335g = z ? Font.Bold : Font.Medium;
        this.f50336h = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.search.facets.n
            public final /* synthetic */ o b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iA;
                int iA2;
                int i5 = i4;
                o oVar = this.b;
                switch (i5) {
                    case 0:
                        return Integer.valueOf(oVar.f50333e ? oVar.a().a(in.swiggy.android.filters.c.search_facet_selected_border) : oVar.a().a(in.swiggy.android.filters.c.blackGrape100_90));
                    case 1:
                        return Integer.valueOf(oVar.f50333e ? oVar.a().a(in.swiggy.android.filters.c.dark_peach) : oVar.a().a(in.swiggy.android.commonsui.ui.f.blackGrape100_70));
                    default:
                        int iN = oVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_1dp);
                        float fN = oVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_8dp);
                        if (oVar.f50333e) {
                            iA = oVar.a().a(in.swiggy.android.filters.c.search_facet_selected_bg);
                            iA2 = oVar.a().a(in.swiggy.android.filters.c.search_facet_selected_border);
                        } else {
                            iA = oVar.a().a(in.swiggy.android.filters.c.search_facet_unselected_bg);
                            iA2 = oVar.a().a(in.swiggy.android.filters.c.search_facet_unselected_border);
                        }
                        return new in.swiggy.android.listingkit.model.a(fN, iA, iA2, iN);
                }
            }
        });
        final int i5 = 1;
        this.f50337i = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.search.facets.n
            public final /* synthetic */ o b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iA;
                int iA2;
                int i6 = i5;
                o oVar = this.b;
                switch (i6) {
                    case 0:
                        return Integer.valueOf(oVar.f50333e ? oVar.a().a(in.swiggy.android.filters.c.search_facet_selected_border) : oVar.a().a(in.swiggy.android.filters.c.blackGrape100_90));
                    case 1:
                        return Integer.valueOf(oVar.f50333e ? oVar.a().a(in.swiggy.android.filters.c.dark_peach) : oVar.a().a(in.swiggy.android.commonsui.ui.f.blackGrape100_70));
                    default:
                        int iN = oVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_1dp);
                        float fN = oVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_8dp);
                        if (oVar.f50333e) {
                            iA = oVar.a().a(in.swiggy.android.filters.c.search_facet_selected_bg);
                            iA2 = oVar.a().a(in.swiggy.android.filters.c.search_facet_selected_border);
                        } else {
                            iA = oVar.a().a(in.swiggy.android.filters.c.search_facet_unselected_bg);
                            iA2 = oVar.a().a(in.swiggy.android.filters.c.search_facet_unselected_border);
                        }
                        return new in.swiggy.android.listingkit.model.a(fN, iA, iA2, iN);
                }
            }
        });
        final int i6 = 2;
        this.f50338j = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.search.facets.n
            public final /* synthetic */ o b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iA;
                int iA2;
                int i7 = i6;
                o oVar = this.b;
                switch (i7) {
                    case 0:
                        return Integer.valueOf(oVar.f50333e ? oVar.a().a(in.swiggy.android.filters.c.search_facet_selected_border) : oVar.a().a(in.swiggy.android.filters.c.blackGrape100_90));
                    case 1:
                        return Integer.valueOf(oVar.f50333e ? oVar.a().a(in.swiggy.android.filters.c.dark_peach) : oVar.a().a(in.swiggy.android.commonsui.ui.f.blackGrape100_70));
                    default:
                        int iN = oVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_1dp);
                        float fN = oVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_8dp);
                        if (oVar.f50333e) {
                            iA = oVar.a().a(in.swiggy.android.filters.c.search_facet_selected_bg);
                            iA2 = oVar.a().a(in.swiggy.android.filters.c.search_facet_selected_border);
                        } else {
                            iA = oVar.a().a(in.swiggy.android.filters.c.search_facet_unselected_bg);
                            iA2 = oVar.a().a(in.swiggy.android.filters.c.search_facet_unselected_border);
                        }
                        return new in.swiggy.android.listingkit.model.a(fN, iA, iA2, iN);
                }
            }
        });
        if (analyticsData != null) {
            analyticsData.setPosition(Integer.valueOf(i2));
        }
        if (i3 > 1) {
            observableBoolean.f(true);
        } else {
            observableBoolean.f(false);
        }
        this.f50339k = analyticsData;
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
        in.swiggy.android.analytics.interfaces.a aVar = this.f50340l;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f50339k;
    }
}
