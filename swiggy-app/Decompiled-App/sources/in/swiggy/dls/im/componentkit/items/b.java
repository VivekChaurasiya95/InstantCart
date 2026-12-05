package in.swiggy.dls.im.componentkit.items;

import androidx.databinding.ObservableBoolean;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f83761a;
    public final ObservableBoolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.widget.instamart.item.grid.viewModel.e f83762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f83763d;

    public b(boolean z, ObservableBoolean observableBoolean, in.swiggy.android.widget.instamart.item.grid.viewModel.e eVar, boolean z2) {
        observableBoolean.getClass();
        this.f83761a = z;
        this.b = observableBoolean;
        this.f83762c = eVar;
        this.f83763d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f83761a == bVar.f83761a && this.b.equals(bVar.b) && this.f83762c == bVar.f83762c && this.f83763d == bVar.f83763d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f83763d) + ((this.f83762c.hashCode() + ((this.b.hashCode() + (Boolean.hashCode(this.f83761a) * 31)) * 31)) * 961);
    }

    public final String toString() {
        return "BxGySelectionDataModel(isSelected=" + this.f83761a + ", selectionDisabled=" + this.b + ", onSelectionChanged=" + this.f83762c + ", onDisabledButtonClick=null, isAvailable=" + this.f83763d + ")";
    }
}
