package in.swiggy.android.searchresults.guidedsearch;

import in.swiggy.android.tejas.feature.home.model.primaryfilter.e;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget.primaryfilters.b f64024a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f64025c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f64026d;

    public b(in.swiggy.android.widget.primaryfilters.b bVar, String str, Map map, e eVar) {
        bVar.getClass();
        this.f64024a = bVar;
        this.b = str;
        this.f64025c = map;
        this.f64026d = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f64024a, bVar.f64024a) && Intrinsics.e(this.b, bVar.b) && this.f64025c.equals(bVar.f64025c) && Intrinsics.e(this.f64026d, bVar.f64026d);
    }

    public final int hashCode() {
        int iHashCode = this.f64024a.hashCode() * 31;
        String str = this.b;
        int iD = androidx.activity.a.d(this.f64025c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
        e eVar = this.f64026d;
        return iD + (eVar != null ? eVar.hashCode() : 0);
    }

    public final String toString() {
        return "RequestState(primaryWidgetViewModel=" + this.f64024a + ", previousSelectedItemId=" + this.b + ", previousGuidedFacets=" + this.f64025c + ", selectedPrimaryFacet=" + this.f64026d + ")";
    }
}
