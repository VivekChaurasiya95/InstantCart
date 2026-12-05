package in.swiggy.android.feature.search.facets;

import android.graphics.drawable.Drawable;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class t implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f50365a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f50366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f50367d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f50368e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f50369f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f50370g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f50372i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Integer f50373j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Drawable f50374k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.listingkit.model.a f50376m;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableBoolean f50371h = new ObservableBoolean(true);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Font f50375l = Font.Medium;

    public t(List list, AnalyticsData analyticsData, Map map, b bVar) {
        this.f50365a = list;
        this.b = analyticsData;
        this.f50366c = map;
        this.f50367d = bVar;
    }

    public final in.swiggy.android.mvvm.services.k a() {
        in.swiggy.android.mvvm.services.k kVar = this.f50368e;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        Object next;
        int iA;
        int iA2;
        String string;
        Iterator it = this.f50365a.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            in.swiggy.android.tejas.feature.listing.facets.model.n nVar = (in.swiggy.android.tejas.feature.listing.facets.model.n) next;
            if (nVar.h()) {
                List listJ = a0.j("none", "relevance");
                String strE = nVar.e();
                Locale locale = Locale.getDefault();
                locale.getClass();
                String lowerCase = strE.toLowerCase(locale);
                lowerCase.getClass();
                if (!listJ.contains(lowerCase)) {
                    break;
                }
            }
        }
        in.swiggy.android.tejas.feature.listing.facets.model.n nVar2 = (in.swiggy.android.tejas.feature.listing.facets.model.n) next;
        boolean z = nVar2 != null;
        this.f50370g = z;
        if (z) {
            if (nVar2 == null || (string = nVar2.i()) == null) {
                string = a().getString(in.swiggy.android.filters.h.sort_by_search);
            }
            this.f50372i = string;
            this.f50375l = Font.Bold;
            this.f50373j = Integer.valueOf(a().a(in.swiggy.android.filters.c.search_facet_selected_border));
            this.f50374k = a().f(in.swiggy.android.filters.e.ic_sort_selected);
        } else {
            this.f50372i = a().getString(in.swiggy.android.filters.h.sort_by_search);
            this.f50375l = Font.Medium;
            this.f50373j = Integer.valueOf(a().a(in.swiggy.android.filters.c.blackGrape100_90));
            this.f50374k = a().f(in.swiggy.android.filters.e.ic_sort_un_selected);
        }
        int iN = a().n(in.swiggy.android.commonsui.ui.g.dimen_1dp);
        float fN = a().n(in.swiggy.android.commonsui.ui.g.dimen_8dp);
        if (this.f50370g) {
            iA = a().a(in.swiggy.android.filters.c.search_facet_selected_bg);
            iA2 = a().a(in.swiggy.android.filters.c.search_facet_selected_border);
        } else {
            iA = a().a(in.swiggy.android.filters.c.search_facet_unselected_bg);
            iA2 = a().a(in.swiggy.android.filters.c.search_facet_unselected_border);
        }
        this.f50376m = new in.swiggy.android.listingkit.model.a(fN, iA, iA2, iN);
        AnalyticsData analyticsData = this.b;
        if (analyticsData != null) {
            in.swiggy.android.analytics.interfaces.a aVar = this.f50369f;
            if (aVar == null) {
                Intrinsics.l("eventHandler");
                throw null;
            }
            in.swiggy.android.analytics.gtm.c cVarI = aVar.i(analyticsData.getScreenName(), analyticsData.getImpressionObjectName(), analyticsData.getValue(), "-", analyticsData.getContext(), this.f50366c);
            in.swiggy.android.analytics.interfaces.a aVar2 = this.f50369f;
            if (aVar2 != null) {
                aVar2.a(cVarI);
            } else {
                Intrinsics.l("eventHandler");
                throw null;
            }
        }
    }
}
