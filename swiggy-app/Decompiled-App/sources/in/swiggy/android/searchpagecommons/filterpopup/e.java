package in.swiggy.android.searchpagecommons.filterpopup;

import androidx.databinding.ObservableArrayList;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.feature.listing.facets.model.n;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f63834a;
    public final in.swiggy.android.tejas.feature.listing.facets.model.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f63835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AnalyticsData f63836d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlin.jvm.functions.d f63837e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableArrayList f63838f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f63839g;

    public e(List list, in.swiggy.android.tejas.feature.listing.facets.model.e eVar, HashMap map, AnalyticsData analyticsData, kotlin.jvm.functions.d dVar, int i2) {
        list = (i2 & 1) != 0 ? null : list;
        eVar = (i2 & 2) != 0 ? null : eVar;
        analyticsData = (i2 & 8) != 0 ? null : analyticsData;
        map.getClass();
        this.f63834a = list;
        this.b = eVar;
        this.f63835c = map;
        this.f63836d = analyticsData;
        this.f63837e = dVar;
        this.f63838f = new ObservableArrayList();
    }

    public final void a() {
        String screenName;
        in.swiggy.android.tejas.feature.listing.facets.model.e eVar = this.b;
        if (eVar != null) {
            String strJ = eVar.j();
            HashMap map = this.f63835c;
            if (map.containsKey(strJ)) {
                u.k(map).remove(eVar.j());
            }
        }
        AnalyticsData analyticsData = this.f63836d;
        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
            screenName = "";
        }
        AnalyticsData analyticsData2 = new AnalyticsData(screenName, null, null, null, null, null, null, null, 254, null);
        b().d(b().f(9999, analyticsData2.getScreenName(), "click-clear-all-filter", analyticsData2.getValue(), analyticsData2.getContext()));
    }

    public final in.swiggy.android.analytics.interfaces.a b() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f63839g;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        String screenName;
        String title;
        List listE;
        String screenName2;
        List listE2;
        ObservableArrayList observableArrayList = this.f63838f;
        List list = this.f63834a;
        if (list != null) {
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    a0.p();
                    throw null;
                }
                observableArrayList.add(new b((n) obj, null, i3, new d(this), 2));
                i2 = i3;
            }
        }
        in.swiggy.android.tejas.feature.listing.facets.model.e eVar = this.b;
        if (((eVar == null || (listE2 = eVar.e()) == null) ? 0 : listE2.size()) > 0) {
            AnalyticsData analyticsData = this.f63836d;
            if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
                screenName = "";
            }
            AnalyticsData analyticsData2 = new AnalyticsData(screenName, null, null, null, null, null, null, null, 254, null);
            b().a(b().f(9999, analyticsData2.getScreenName(), "impression-one-benefit-drop-down", analyticsData2.getValue(), analyticsData2.getContext()));
            if (eVar == null || (listE = eVar.e()) == null) {
                title = "";
            } else {
                int i4 = 0;
                title = "";
                for (Object obj2 : listE) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        a0.p();
                        throw null;
                    }
                    in.swiggy.android.tejas.feature.listing.facets.model.d dVar = (in.swiggy.android.tejas.feature.listing.facets.model.d) obj2;
                    if (dVar.a().getTitle().length() > title.length()) {
                        title = dVar.a().getTitle();
                    }
                    Facet facetA = dVar.a();
                    if (facetA != null) {
                        AnalyticsData analyticsData3 = new AnalyticsData((analyticsData == null || (screenName2 = analyticsData.getScreenName()) == null) ? "" : screenName2, facetA.getId(), String.valueOf(facetA.getSelected()), null, null, null, null, null, 248, null);
                        b().a(b().f(9999, analyticsData3.getScreenName(), "impression-one-benefit-drop-down-item", analyticsData3.getValue(), analyticsData3.getContext()));
                    }
                    observableArrayList.add(new b(null, dVar.a(), i5, new d(this, i4), 1));
                    i4 = i5;
                }
            }
            observableArrayList.add(0, new a(title, new in.swiggy.android.nux.loginsignup.ui.otp.a(this, 27)));
        }
    }
}
