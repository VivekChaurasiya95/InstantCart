package in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f82568a;
    public final List b;

    public e(c cVar, ArrayList arrayList) {
        this.f82568a = cVar;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f82568a.equals(eVar.f82568a) && Intrinsics.e(this.b, eVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f82568a.hashCode() * 31;
        List list = this.b;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        return "Popup(header=" + this.f82568a + ", ctaList=" + this.b + ")";
    }
}
