package in.swiggy.dls.common_component_kit.model;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f79675a;
    public final in.swiggy.android.dinersone.ui.scenes.a b;

    public n(ArrayList arrayList, in.swiggy.android.dinersone.ui.scenes.a aVar) {
        this.f79675a = arrayList;
        this.b = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n) {
            n nVar = (n) obj;
            return this.f79675a.equals(nVar.f79675a) && this.b == nVar.b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f79675a.hashCode() * 31);
    }

    public final String toString() {
        return "RadialFiltersDataModel(facetList=" + this.f79675a + ", onFacetSelected=" + this.b + ")";
    }
}
