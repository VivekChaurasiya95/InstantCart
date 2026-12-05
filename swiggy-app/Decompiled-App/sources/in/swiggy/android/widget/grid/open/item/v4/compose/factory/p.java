package in.swiggy.android.widget.grid.open.item.v4.compose.factory;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f72555a;
    public final ArrayList b;

    public p(ArrayList arrayList, ArrayList arrayList2) {
        this.f72555a = arrayList;
        this.b = arrayList2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f72555a.equals(pVar.f72555a) && this.b.equals(pVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f72555a.hashCode() * 31);
    }

    public final String toString() {
        return "RowInfo(uniqueItemIds=" + this.f72555a + ", childViewModels=" + this.b + ")";
    }
}
