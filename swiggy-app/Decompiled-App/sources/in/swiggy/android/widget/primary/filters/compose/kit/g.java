package in.swiggy.android.widget.primary.filters.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76378a;

    public g(String str) {
        str.getClass();
        this.f76378a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && Intrinsics.e(this.f76378a, ((g) obj).f76378a);
    }

    public final int hashCode() {
        return this.f76378a.hashCode();
    }

    public final String toString() {
        return w.D("FacetVisible(facetId=", this.f76378a, ")");
    }
}
