package in.swiggy.android.widget.searchsuggestion.showall.v2.compose.factory;

import defpackage.w;
import in.swiggy.android.commonapp.search.compose.suggestion.b0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.searchutils.SearchEntryPoint;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BusinessLine f78304a;
    public final SearchEntryPoint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b0 f78305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b0 f78306d;

    public d(BusinessLine businessLine, SearchEntryPoint searchEntryPoint, b0 b0Var, b0 b0Var2) {
        businessLine.getClass();
        searchEntryPoint.getClass();
        this.f78304a = businessLine;
        this.b = searchEntryPoint;
        this.f78305c = b0Var;
        this.f78306d = b0Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f78304a == dVar.f78304a && this.b == dVar.b && Intrinsics.e(this.f78305c, dVar.f78305c) && Intrinsics.e(this.f78306d, dVar.f78306d);
    }

    public final int hashCode() {
        int iC = w.c((this.b.hashCode() + (this.f78304a.hashCode() * 31)) * 31, 31, false);
        b0 b0Var = this.f78305c;
        int iHashCode = (iC + (b0Var == null ? 0 : b0Var.hashCode())) * 31;
        b0 b0Var2 = this.f78306d;
        return iHashCode + (b0Var2 != null ? b0Var2.hashCode() : 0);
    }

    public final String toString() {
        return "ShowAllSuggestionV2RuntimeConfig(businessLine=" + this.f78304a + ", searchEntryPoint=" + this.b + ", isIrctcFlow=false, onShowAllSuggestionSelected=" + this.f78305c + ", onShowAllSuggestionImpressed=" + this.f78306d + ")";
    }
}
