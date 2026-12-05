package in.swiggy.android.commonapp.search.compose.suggestion;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.searchutils.SearchEntryPoint;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BusinessLine f31749a;
    public final SearchEntryPoint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f31750c;

    public a0(BusinessLine businessLine, SearchEntryPoint searchEntryPoint, String str) {
        businessLine.getClass();
        searchEntryPoint.getClass();
        str.getClass();
        this.f31749a = businessLine;
        this.b = searchEntryPoint;
        this.f31750c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return this.f31749a == a0Var.f31749a && this.b == a0Var.b && Intrinsics.e(this.f31750c, a0Var.f31750c);
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + defpackage.w.b((this.b.hashCode() + (this.f31749a.hashCode() * 31)) * 31, 31, this.f31750c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchSuggestionRuntimeProfile(businessLine=");
        sb.append(this.f31749a);
        sb.append(", searchEntryPoint=");
        sb.append(this.b);
        sb.append(", screenName=");
        return androidx.camera.camera2.internal.l.v(sb, this.f31750c, ", isIrctcFlow=false)");
    }
}
