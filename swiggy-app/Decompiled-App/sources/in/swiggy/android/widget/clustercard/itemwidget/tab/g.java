package in.swiggy.android.widget.clustercard.itemwidget.tab;

import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f69409a;
    public final CTA b;

    public g(List list, CTA cta) {
        list.getClass();
        this.f69409a = list;
        this.b = cta;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f69409a, gVar.f69409a) && Intrinsics.e(this.b, gVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f69409a.hashCode() * 31;
        CTA cta = this.b;
        return iHashCode + (cta == null ? 0 : cta.hashCode());
    }

    public final String toString() {
        return "LoadedItems(items=" + this.f69409a + ", fetchedFooterCta=" + this.b + ")";
    }
}
