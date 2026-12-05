package in.swiggy.dls.componentkit.highlights.datamodels;

import in.swiggy.android.widget_item_dinersone_restaurant.l;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f80907a;
    public final l b;

    public b(List list, l lVar) {
        list.getClass();
        this.f80907a = list;
        this.b = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            return Intrinsics.e(this.f80907a, bVar.f80907a) && this.b == bVar.b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f80907a.hashCode() * 31);
    }

    public final String toString() {
        return "HighlightsDataModel(highlightsList=" + this.f80907a + ", onClick=" + this.b + ")";
    }
}
