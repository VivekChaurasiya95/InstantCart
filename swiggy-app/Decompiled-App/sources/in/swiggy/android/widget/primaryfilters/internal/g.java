package in.swiggy.android.widget.primaryfilters.internal;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements in.swiggy.android.listingkit.actions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.model.primaryfilter.e f76439a;

    public g(in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVar) {
        eVar.getClass();
        this.f76439a = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && Intrinsics.e(this.f76439a, ((g) obj).f76439a);
    }

    public final int hashCode() {
        return this.f76439a.hashCode();
    }

    public final String toString() {
        return "OnPrimaryFilterClicked(primaryFilterItem=" + this.f76439a + ")";
    }
}
