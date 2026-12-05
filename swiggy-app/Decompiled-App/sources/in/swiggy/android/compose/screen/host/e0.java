package in.swiggy.android.compose.screen.host;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class e0 extends in.swiggy.android.widget.compose.kit.c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f34834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f34835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f34836e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f34837f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f34838g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f34839h;

    public e0(boolean z, int i2) {
        boolean z2 = (i2 & 2) != 0;
        float f2 = (i2 & 4) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 14.0f;
        in.swiggy.android.widget.compose.kit.k2 k2Var = new in.swiggy.android.widget.compose.kit.k2(1.0f);
        this.f34834c = z;
        this.f34835d = z2;
        this.f34836e = f2;
        this.f34837f = "collection-filter-loading-shimmer";
        this.f34838g = k2Var;
        this.f34839h = in.swiggy.android.widget.compose.kit.l2.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return this.f34834c == e0Var.f34834c && this.f34835d == e0Var.f34835d && androidx.compose.ui.unit.g.c(this.f34836e, e0Var.f34836e) && Intrinsics.e(this.f34837f, e0Var.f34837f) && Intrinsics.e(this.f34838g, e0Var.f34838g) && Intrinsics.e(this.f34839h, e0Var.f34839h);
    }

    public final int hashCode() {
        return this.f34839h.hashCode() + com.swiggy.gandalf.widgets.v2.h.c(this.f34838g, defpackage.w.b(androidx.appcompat.widget.a1.c(this.f34836e, defpackage.w.c(Boolean.hashCode(this.f34834c) * 31, 31, this.f34835d), 31), 31, this.f34837f), 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f34839h;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f34837f;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f34838g;
    }

    public final String toString() {
        String strD = androidx.compose.ui.unit.g.d(this.f34836e);
        StringBuilder sbQ = com.swiggy.assure.v1.x0.q("CollectionFilterLoadingUiItem(showPrimaryFilterShimmer=", ", showDiscoveryFacetShimmer=", ", restaurantTopPadding=", this.f34834c, this.f34835d);
        androidx.compose.ui.unit.a.z(sbQ, strD, ", id=", this.f34837f, ", widthDimension=");
        sbQ.append(this.f34838g);
        sbQ.append(", heightDimension=");
        sbQ.append(this.f34839h);
        sbQ.append(")");
        return sbQ.toString();
    }
}
