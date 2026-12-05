package in.swiggy.android.commonapp.search.compose.result;

import in.swiggy.android.searchutils.SearchEntryPoint;

/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SearchEntryPoint f31554a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f31555c;

    public g(SearchEntryPoint searchEntryPoint) {
        searchEntryPoint.getClass();
        this.f31554a = searchEntryPoint;
        this.f31555c = true;
    }

    public final void a(in.swiggy.android.compose.search.result.b0 b0Var, r0 r0Var) {
        r0Var.getClass();
        in.swiggy.android.tejas.feature.listing.l lVar = r0Var.f31690a;
        if (lVar == null) {
            return;
        }
        if (this.f31555c || lVar.e()) {
            this.b = coil3.network.g.T(lVar, this.b, this.f31554a == SearchEntryPoint.AIP_SEARCH);
            if (this.f31555c) {
                this.f31555c = false;
            }
        }
    }
}
