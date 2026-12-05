package in.swiggy.android.feature.search;

import in.swiggy.android.searchutils.SearchEntryPoint;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f50508a;
    public final io.reactivex.disposables.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SearchEntryPoint f50509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f50510d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y f50511e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.searchkit.l f50512f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.feature.search.screenname.a f50513g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public io.reactivex.processors.c f50514h;

    public x(e0 e0Var, io.reactivex.disposables.a aVar, SearchEntryPoint searchEntryPoint, Function1 function1, y yVar) {
        aVar.getClass();
        this.f50508a = e0Var;
        this.b = aVar;
        this.f50509c = searchEntryPoint;
        this.f50510d = function1;
        this.f50511e = yVar;
    }

    public final void a(in.swiggy.android.searchkit.l lVar) {
        in.swiggy.android.feature.search.screenname.a aVar = this.f50513g;
        if (aVar == null) {
            Intrinsics.l("searchScreenDataProvider");
            throw null;
        }
        String str = aVar.b;
        if (aVar == null) {
            Intrinsics.l("searchScreenDataProvider");
            throw null;
        }
        lVar.getClass();
        String str2 = lVar.f63592a;
        aVar.f50488a = lVar;
        boolean zE = Intrinsics.e(lVar, in.swiggy.android.searchkit.j.f63590c);
        SearchEntryPoint searchEntryPoint = this.f50509c;
        if (zE) {
            int i2 = in.swiggy.android.searchutils.b.b[searchEntryPoint.ordinal()];
            if (i2 == 1) {
                str2 = "DO-presearch";
            } else if (i2 == 2) {
                str2 = "DO-Event-presearch";
            } else if (i2 == 3) {
                str2 = "store-menu-pre-search-instamart";
            } else if (i2 != 4) {
                str2 = i2 != 5 ? "presearch" : "presearch-gifting";
            } else {
                str2 = "irctc_food_screen";
            }
        } else if (Intrinsics.e(lVar, in.swiggy.android.searchkit.k.b)) {
            str2 = in.swiggy.android.searchutils.b.b[searchEntryPoint.ordinal()] == 3 ? "store-menu-search-instamart" : "explore";
        } else if (Intrinsics.e(lVar, in.swiggy.android.searchkit.i.b) && searchEntryPoint == SearchEntryPoint.INSTAMART) {
            str2 = "store-menu-search-suggestion-instamart";
        }
        aVar.b = str2;
        in.swiggy.android.feature.search.screenname.a aVar2 = this.f50513g;
        if (aVar2 == null) {
            Intrinsics.l("searchScreenDataProvider");
            throw null;
        }
        if (Intrinsics.e(str, aVar2.b)) {
            return;
        }
        this.f50511e.invoke();
    }

    public final void b(in.swiggy.android.searchkit.l lVar) {
        ((SearchItemsActionManager$searchHelper$1) this.f50510d).invoke(lVar);
        this.f50512f = lVar;
        if (lVar == null) {
            Intrinsics.l("currentState");
            throw null;
        }
        a(lVar);
        in.swiggy.android.feature.search.screenname.a aVar = this.f50513g;
        if (aVar != null) {
            in.swiggy.android.analytics.gtm.b.d(aVar.b);
        } else {
            Intrinsics.l("searchScreenDataProvider");
            throw null;
        }
    }
}
