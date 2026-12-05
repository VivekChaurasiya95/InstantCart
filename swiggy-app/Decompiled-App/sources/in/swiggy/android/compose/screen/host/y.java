package in.swiggy.android.compose.screen.host;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class y extends in.swiggy.android.widget.compose.kit.c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f35919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f35920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f35921e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f35922f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f35923g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f35924h;

    public y(int i2, String str, String str2) {
        in.swiggy.android.widget.compose.kit.k2 k2Var = new in.swiggy.android.widget.compose.kit.k2(1.0f);
        str.getClass();
        str2.getClass();
        this.f35919c = i2;
        this.f35920d = str;
        this.f35921e = str2;
        this.f35922f = "collection-facet-no-results";
        this.f35923g = k2Var;
        this.f35924h = in.swiggy.android.widget.compose.kit.l2.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return this.f35919c == yVar.f35919c && Intrinsics.e(this.f35920d, yVar.f35920d) && Intrinsics.e(this.f35921e, yVar.f35921e) && Intrinsics.e(this.f35922f, yVar.f35922f) && Intrinsics.e(this.f35923g, yVar.f35923g) && Intrinsics.e(this.f35924h, yVar.f35924h);
    }

    public final int hashCode() {
        return this.f35924h.hashCode() + com.swiggy.gandalf.widgets.v2.h.c(this.f35923g, defpackage.w.b(defpackage.w.b(defpackage.w.b(Integer.hashCode(this.f35919c) * 31, 31, this.f35920d), 31, this.f35921e), 31, this.f35922f), 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f35924h;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f35922f;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f35923g;
    }

    public final String toString() {
        StringBuilder sbN = androidx.compose.ui.unit.a.n(this.f35919c, "CollectionFacetNoResultsUiItem(imageRes=", ", title=", this.f35920d, ", description=");
        androidx.compose.ui.unit.a.z(sbN, this.f35921e, ", id=", this.f35922f, ", widthDimension=");
        sbN.append(this.f35923g);
        sbN.append(", heightDimension=");
        sbN.append(this.f35924h);
        sbN.append(")");
        return sbN.toString();
    }
}
