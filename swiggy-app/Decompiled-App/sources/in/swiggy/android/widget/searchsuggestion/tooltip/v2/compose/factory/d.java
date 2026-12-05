package in.swiggy.android.widget.searchsuggestion.tooltip.v2.compose.factory;

import defpackage.w;
import in.swiggy.android.commonapp.search.compose.suggestion.d0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.searchutils.SearchEntryPoint;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BusinessLine f78320a;
    public final SearchEntryPoint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d0 f78321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d0 f78322d;

    public d(BusinessLine businessLine, SearchEntryPoint searchEntryPoint, d0 d0Var, d0 d0Var2) {
        businessLine.getClass();
        searchEntryPoint.getClass();
        this.f78320a = businessLine;
        this.b = searchEntryPoint;
        this.f78321c = d0Var;
        this.f78322d = d0Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f78320a == dVar.f78320a && this.b == dVar.b && Intrinsics.e(this.f78321c, dVar.f78321c) && Intrinsics.e(this.f78322d, dVar.f78322d);
    }

    public final int hashCode() {
        int iC = w.c((this.b.hashCode() + (this.f78320a.hashCode() * 31)) * 31, 31, false);
        d0 d0Var = this.f78321c;
        int iHashCode = (iC + (d0Var == null ? 0 : d0Var.hashCode())) * 31;
        d0 d0Var2 = this.f78322d;
        return iHashCode + (d0Var2 != null ? d0Var2.hashCode() : 0);
    }

    public final String toString() {
        return "SuggestionTooltipV2RuntimeConfig(businessLine=" + this.f78320a + ", searchEntryPoint=" + this.b + ", isIrctcFlow=false, onSuggestionTooltipSelected=" + this.f78321c + ", onSuggestionTooltipBound=" + this.f78322d + ")";
    }
}
