package in.swiggy.android.commonsui.ui.view.quickfilter;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f32535a;
    public final in.swiggy.android.widget.list.expandable.cta.di.a b;

    public c(a aVar, in.swiggy.android.widget.list.expandable.cta.di.a aVar2) {
        this.f32535a = aVar;
        this.b = aVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f32535a.equals(cVar.f32535a) && this.b.equals(cVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f32535a.hashCode() * 31);
    }

    public final String toString() {
        return "QuickFilterChipDataModel(chipInfo=" + this.f32535a + ", quickFilterState=" + this.b + ")";
    }
}
