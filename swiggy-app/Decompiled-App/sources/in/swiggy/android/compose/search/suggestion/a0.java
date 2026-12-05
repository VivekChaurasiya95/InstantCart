package in.swiggy.android.compose.search.suggestion;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f37555a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f37556c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f37557d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f37558e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f37559f;

    public a0(List list, boolean z, String str, String str2, Function0 function0, boolean z2) {
        this.f37555a = list;
        this.b = z;
        this.f37556c = str;
        this.f37557d = str2;
        this.f37558e = function0;
        this.f37559f = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return this.f37555a.equals(a0Var.f37555a) && this.b == a0Var.b && this.f37556c.equals(a0Var.f37556c) && this.f37557d.equals(a0Var.f37557d) && Intrinsics.e(this.f37558e, a0Var.f37558e) && this.f37559f == a0Var.f37559f;
    }

    public final int hashCode() {
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.c(this.f37555a.hashCode() * 31, 31, this.b), 31, this.f37556c), 31, this.f37557d);
        Function0 function0 = this.f37558e;
        return Boolean.hashCode(this.f37559f) + ((iB + (function0 == null ? 0 : function0.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchSuggestionMappedContent(slots=");
        sb.append(this.f37555a);
        sb.append(", shouldApplyTopPadding=");
        sb.append(this.b);
        sb.append(", aggregateImpressionValue=");
        androidx.compose.ui.unit.a.z(sb, this.f37556c, ", effectiveTabId=", this.f37557d, ", firstSuggestionAction=");
        sb.append(this.f37558e);
        sb.append(", hasAiSearchSuggestionsWidget=");
        sb.append(this.f37559f);
        sb.append(")");
        return sb.toString();
    }
}
