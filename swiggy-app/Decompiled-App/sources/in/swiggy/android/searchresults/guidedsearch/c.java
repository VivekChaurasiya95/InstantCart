package in.swiggy.android.searchresults.guidedsearch;

import in.swiggy.android.tejas.feature.home.model.primaryfilter.e;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget.primaryfilters.b f64027a;
    public final Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f64028c;

    public c(in.swiggy.android.widget.primaryfilters.b bVar, Map map, e eVar) {
        this.f64027a = bVar;
        this.b = map;
        this.f64028c = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f64027a, cVar.f64027a) && this.b.equals(cVar.b) && Intrinsics.e(this.f64028c, cVar.f64028c);
    }

    public final int hashCode() {
        in.swiggy.android.widget.primaryfilters.b bVar = this.f64027a;
        int iD = androidx.activity.a.d(this.b, (bVar == null ? 0 : bVar.hashCode()) * 31, 31);
        e eVar = this.f64028c;
        return iD + (eVar != null ? eVar.hashCode() : 0);
    }

    public final String toString() {
        return "SyncedRequestState(primaryWidget=" + this.f64027a + ", guidedFacets=" + this.b + ", selectedPrimaryFacet=" + this.f64028c + ")";
    }
}
