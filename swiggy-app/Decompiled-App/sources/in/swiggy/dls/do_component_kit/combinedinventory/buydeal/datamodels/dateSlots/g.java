package in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots;

import in.swiggy.dls.do_component_kit.offerwidget.model.k;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82558a;
    public final k b;

    public g(String str, k kVar) {
        str.getClass();
        this.f82558a = str;
        this.b = kVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f82558a, gVar.f82558a) && this.b.equals(gVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f82558a.hashCode() * 31);
    }

    public final String toString() {
        return "SlotTabStyling(title=" + this.f82558a + ", tabStyle=" + this.b + ")";
    }
}
