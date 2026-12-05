package in.swiggy.android.commonapp.search.compose.analytics;

import androidx.work.impl.model.p;
import in.swiggy.android.compose.search.core.b1;
import in.swiggy.android.compose.search.core.c1;
import in.swiggy.android.compose.search.core.d1;
import in.swiggy.android.compose.search.core.e1;
import in.swiggy.android.searchutils.SearchEntryPoint;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f31375a;
    public final in.swiggy.android.discovery.timetracker.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SearchEntryPoint f31376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f31377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f31378e;

    public a(in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.discovery.timetracker.a aVar2, SearchEntryPoint searchEntryPoint) {
        aVar.getClass();
        aVar2.getClass();
        searchEntryPoint.getClass();
        this.f31375a = aVar;
        this.b = aVar2;
        this.f31376c = searchEntryPoint;
    }

    public final void a(e1 e1Var) {
        e1Var.getClass();
        boolean zEquals = e1Var.equals(b1.f36082a);
        String str = "presearch";
        SearchEntryPoint searchEntryPoint = this.f31376c;
        if (zEquals) {
            searchEntryPoint.getClass();
            int i2 = in.swiggy.android.searchutils.b.b[searchEntryPoint.ordinal()];
            if (i2 == 1) {
                str = "DO-presearch";
            } else if (i2 == 2) {
                str = "DO-Event-presearch";
            } else if (i2 == 3) {
                str = "store-menu-pre-search-instamart";
            } else if (i2 == 4) {
                str = "irctc_food_screen";
            } else if (i2 == 5) {
                str = "presearch-gifting";
            }
        } else if (e1Var.equals(d1.f36088a)) {
            if (searchEntryPoint == SearchEntryPoint.INSTAMART) {
                str = "store-menu-search-suggestion-instamart";
            }
        } else if (!e1Var.equals(c1.f36085a)) {
            p.j();
            return;
        } else {
            searchEntryPoint.getClass();
            str = in.swiggy.android.searchutils.b.b[searchEntryPoint.ordinal()] == 3 ? "store-menu-search-instamart" : "explore";
        }
        this.f31378e = str;
        if (this.f31377d) {
            in.swiggy.android.analytics.gtm.b.d(str);
        }
    }
}
