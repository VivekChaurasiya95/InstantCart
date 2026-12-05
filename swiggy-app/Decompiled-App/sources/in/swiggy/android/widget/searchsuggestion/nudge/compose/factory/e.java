package in.swiggy.android.widget.searchsuggestion.nudge.compose.factory;

import defpackage.w;
import in.swiggy.android.commonapp.search.compose.suggestion.y;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.searchutils.SearchEntryPoint;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BusinessLine f78282a;
    public final SearchEntryPoint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y f78283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y f78284d;

    public e(BusinessLine businessLine, SearchEntryPoint searchEntryPoint, y yVar, y yVar2) {
        businessLine.getClass();
        searchEntryPoint.getClass();
        this.f78282a = businessLine;
        this.b = searchEntryPoint;
        this.f78283c = yVar;
        this.f78284d = yVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f78282a == eVar.f78282a && this.b == eVar.b && Intrinsics.e(this.f78283c, eVar.f78283c) && Intrinsics.e(this.f78284d, eVar.f78284d);
    }

    public final int hashCode() {
        int iC = w.c((this.b.hashCode() + (this.f78282a.hashCode() * 31)) * 31, 31, false);
        y yVar = this.f78283c;
        int iHashCode = (iC + (yVar == null ? 0 : yVar.hashCode())) * 31;
        y yVar2 = this.f78284d;
        return iHashCode + (yVar2 != null ? yVar2.hashCode() : 0);
    }

    public final String toString() {
        return "SearchSuggestionNudgeRuntimeConfig(businessLine=" + this.f78282a + ", searchEntryPoint=" + this.b + ", isIrctcFlow=false, onSearchSuggestionNudgeSelected=" + this.f78283c + ", onSearchSuggestionNudgeImpressed=" + this.f78284d + ")";
    }
}
