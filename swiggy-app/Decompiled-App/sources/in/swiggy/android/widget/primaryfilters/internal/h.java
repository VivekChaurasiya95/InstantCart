package in.swiggy.android.widget.primaryfilters.internal;

/* JADX INFO: loaded from: classes8.dex */
public final class h implements in.swiggy.android.listingkit.actions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.model.primaryfilter.h f76440a;

    public h(in.swiggy.android.tejas.feature.home.model.primaryfilter.h hVar) {
        this.f76440a = hVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && this.f76440a.equals(((h) obj).f76440a);
    }

    public final int hashCode() {
        return this.f76440a.hashCode();
    }

    public final String toString() {
        return "OnVegToggleFacetClicked(primaryFilterItem=" + this.f76440a + ")";
    }
}
