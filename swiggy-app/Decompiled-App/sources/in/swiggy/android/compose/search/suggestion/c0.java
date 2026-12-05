package in.swiggy.android.compose.search.suggestion;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37565a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.compose.search.contract.n f37566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f37567d;

    public c0(String str, String str2, in.swiggy.android.compose.search.contract.n nVar, String str3) {
        str.getClass();
        str2.getClass();
        nVar.getClass();
        this.f37565a = str;
        this.b = str2;
        this.f37566c = nVar;
        this.f37567d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return Intrinsics.e(this.f37565a, c0Var.f37565a) && Intrinsics.e(this.b, c0Var.b) && Intrinsics.e(this.f37566c, c0Var.f37566c) && Intrinsics.e(this.f37567d, c0Var.f37567d);
    }

    public final int hashCode() {
        int iHashCode = (this.f37566c.hashCode() + defpackage.w.b(this.f37565a.hashCode() * 31, 31, this.b)) * 31;
        String str = this.f37567d;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("SearchSuggestionRequest(query=", this.f37565a, ", trackingId=", this.b, ", location=");
        sbW.append(this.f37566c);
        sbW.append(", autoSuggestLimit=");
        sbW.append(this.f37567d);
        sbW.append(")");
        return sbW.toString();
    }
}
