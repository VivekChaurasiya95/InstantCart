package in.swiggy.android.searchresults.guidedsearch;

import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f64023a;
    public final Map b;

    public a(ArrayList arrayList, Map map) {
        this.f64023a = arrayList;
        this.b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f64023a.equals(aVar.f64023a) && this.b.equals(aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f64023a.hashCode() * 31);
    }

    public final String toString() {
        return "FailureResult(items=" + this.f64023a + ", previousGuidedFacets=" + this.b + ")";
    }
}
