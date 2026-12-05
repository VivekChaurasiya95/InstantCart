package in.swiggy.android.tejas.feature.home.model.stackedwidget;

import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @NotNull
    private final Padding padding;
    private final d selectedBar;
    private final d trackBar;

    public c(d dVar, d dVar2, Padding padding) {
        this.selectedBar = dVar;
        this.trackBar = dVar2;
        this.padding = padding;
    }

    public final Padding a() {
        return this.padding;
    }

    public final d b() {
        return this.selectedBar;
    }

    public final d c() {
        return this.trackBar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.selectedBar, cVar.selectedBar) && Intrinsics.e(this.trackBar, cVar.trackBar) && Intrinsics.e(this.padding, cVar.padding);
    }

    public final int hashCode() {
        d dVar = this.selectedBar;
        int iHashCode = (dVar == null ? 0 : dVar.hashCode()) * 31;
        d dVar2 = this.trackBar;
        return this.padding.hashCode() + ((iHashCode + (dVar2 != null ? dVar2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "SelectionIndicator(selectedBar=" + this.selectedBar + ", trackBar=" + this.trackBar + ", padding=" + this.padding + ")";
    }
}
