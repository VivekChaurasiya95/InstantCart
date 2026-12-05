package in.swiggy.android.widget.compose.kit;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class q1 extends a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f69944a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f69945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f69946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f69947e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f69948f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f69949g;

    public q1(LinkedHashMap linkedHashMap, boolean z, boolean z2, boolean z3, boolean z4, String str, boolean z5) {
        str.getClass();
        this.f69944a = linkedHashMap;
        this.b = z;
        this.f69945c = z2;
        this.f69946d = z3;
        this.f69947e = z4;
        this.f69948f = str;
        this.f69949g = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q1)) {
            return false;
        }
        q1 q1Var = (q1) obj;
        return this.f69944a.equals(q1Var.f69944a) && this.b == q1Var.b && this.f69945c == q1Var.f69945c && this.f69946d == q1Var.f69946d && this.f69947e == q1Var.f69947e && Intrinsics.e(this.f69948f, q1Var.f69948f) && this.f69949g == q1Var.f69949g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f69949g) + defpackage.w.b(defpackage.w.c(defpackage.w.c(defpackage.w.c(defpackage.w.c(this.f69944a.hashCode() * 31, 31, this.b), 31, this.f69945c), 31, this.f69946d), 31, this.f69947e), 31, this.f69948f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PrimaryFiltersChanged(selectedFacets=");
        sb.append(this.f69944a);
        sb.append(", defaultPrimaryFacetSelected=");
        sb.append(this.b);
        sb.append(", hideShimmer=");
        com.airbnb.lottie.compose.a.A(sb, this.f69945c, ", animateFacetToCenter=", this.f69946d, ", scrollToTop=");
        androidx.compose.ui.unit.a.B(sb, this.f69947e, ", selectedFacetId=", this.f69948f, ", isPrimaryFilterSticky=");
        return defpackage.w.q(sb, this.f69949g, ")");
    }
}
