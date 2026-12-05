package in.swiggy.android.commonsui.ui.view.quickfilter;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends in.swiggy.android.widget.list.expandable.cta.di.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.searchresults.shimmer.a f32545d;

    public j(in.swiggy.android.searchresults.shimmer.a aVar) {
        this.f32545d = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && this.f32545d == ((j) obj).f32545d;
    }

    public final int hashCode() {
        return this.f32545d.hashCode();
    }

    public final String toString() {
        return "UnSelected(onClick=" + this.f32545d + ")";
    }
}
