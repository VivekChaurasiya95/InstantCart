package in.swiggy.android.widget.stackedDiscovery.viewmodels;

import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f78652a;
    public final CTA b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final GridLayout f78653c;

    public j(List list, CTA cta, GridLayout gridLayout) {
        list.getClass();
        this.f78652a = list;
        this.b = cta;
        this.f78653c = gridLayout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f78652a, jVar.f78652a) && Intrinsics.e(this.b, jVar.b) && Intrinsics.e(this.f78653c, jVar.f78653c);
    }

    public final int hashCode() {
        int iHashCode = this.f78652a.hashCode() * 31;
        CTA cta = this.b;
        int iHashCode2 = (iHashCode + (cta == null ? 0 : cta.hashCode())) * 31;
        GridLayout gridLayout = this.f78653c;
        return iHashCode2 + (gridLayout != null ? gridLayout.hashCode() : 0);
    }

    public final String toString() {
        return "CategoryItemsData(items=" + this.f78652a + ", cta=" + this.b + ", layout=" + this.f78653c + ")";
    }
}
