package in.swiggy.android.commonsui.ui.view.quickfilter;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends in.swiggy.android.widget.list.expandable.cta.di.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dls.filterchip.dropdown.g f32543d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a f32544e;

    public i(in.swiggy.android.dls.filterchip.dropdown.g gVar, in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar) {
        this.f32543d = gVar;
        this.f32544e = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            return this.f32543d.equals(iVar.f32543d) && this.f32544e == iVar.f32544e;
        }
        return false;
    }

    public final int hashCode() {
        return this.f32544e.hashCode() + (this.f32543d.hashCode() * 31);
    }

    public final String toString() {
        return "Selected(state=" + this.f32543d + ", delegate=" + this.f32544e + ")";
    }
}
