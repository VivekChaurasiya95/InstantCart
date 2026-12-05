package in.swiggy.android.instamart.discovery.landing.compose.screen;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class w1 implements x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.l f53911a;
    public final in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.widget.compose.kit.h0 f53912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f53913d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f53914e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f53915f;

    public w1(in.swiggy.android.tejas.feature.listing.l lVar, in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.b bVar, in.swiggy.android.widget.compose.kit.h0 h0Var, boolean z, boolean z2, d dVar) {
        this.f53911a = lVar;
        this.b = bVar;
        this.f53912c = h0Var;
        this.f53913d = z;
        this.f53914e = z2;
        this.f53915f = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof w1) {
            w1 w1Var = (w1) obj;
            if (this.f53911a == w1Var.f53911a && this.b.equals(w1Var.b) && Intrinsics.e(this.f53912c, w1Var.f53912c) && this.f53913d == w1Var.f53913d && this.f53914e == w1Var.f53914e && Intrinsics.e(this.f53915f, w1Var.f53915f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f53911a.hashCode() * 31)) * 31;
        in.swiggy.android.widget.compose.kit.h0 h0Var = this.f53912c;
        int iC = defpackage.w.c(defpackage.w.c((iHashCode + (h0Var == null ? 0 : h0Var.hashCode())) * 31, 31, this.f53913d), 31, this.f53914e);
        d dVar = this.f53915f;
        return iC + (dVar != null ? dVar.hashCode() : 0);
    }

    public final String toString() {
        return "Success(response=" + this.f53911a + ", pageConfig=" + this.b + ", mastheadSlot=" + this.f53912c + ", listingPaneLoading=" + this.f53913d + ", listingPaneShowFilters=" + this.f53914e + ", categoryListingNav=" + this.f53915f + ")";
    }
}
