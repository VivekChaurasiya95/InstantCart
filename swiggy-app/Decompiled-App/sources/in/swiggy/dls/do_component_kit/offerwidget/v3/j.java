package in.swiggy.dls.do_component_kit.offerwidget.v3;

import in.swiggy.android.commonsui.bindingadapters.g0;
import in.swiggy.android.commonsui.bindingadapters.h0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.viewpager2.widget.j f83186a;
    public final g0 b;

    public j(h0 h0Var, g0 g0Var) {
        this.f83186a = h0Var;
        this.b = g0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            return Intrinsics.e(this.f83186a, jVar.f83186a) && this.b == jVar.b;
        }
        return false;
    }

    public final int hashCode() {
        androidx.viewpager2.widget.j jVar = this.f83186a;
        return this.b.hashCode() + ((jVar == null ? 0 : jVar.hashCode()) * 31);
    }

    public final String toString() {
        return "AddonPagerCallbacks(dotIndicatorCallback=" + this.f83186a + ", impressionCallback=" + this.b + ")";
    }
}
