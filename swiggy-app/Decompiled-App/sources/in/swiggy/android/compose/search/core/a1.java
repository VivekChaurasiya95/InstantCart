package in.swiggy.android.compose.search.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36076a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SearchSubmitSource f36077c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f36078d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f36079e;

    public a1(String str, String str2, SearchSubmitSource searchSubmitSource, String str3, boolean z) {
        str.getClass();
        str2.getClass();
        searchSubmitSource.getClass();
        this.f36076a = str;
        this.b = str2;
        this.f36077c = searchSubmitSource;
        this.f36078d = str3;
        this.f36079e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a1)) {
            return false;
        }
        a1 a1Var = (a1) obj;
        return Intrinsics.e(this.f36076a, a1Var.f36076a) && Intrinsics.e(this.b, a1Var.b) && this.f36077c == a1Var.f36077c && Intrinsics.e(this.f36078d, a1Var.f36078d) && this.f36079e == a1Var.f36079e;
    }

    public final int hashCode() {
        int iHashCode = (this.f36077c.hashCode() + defpackage.w.b(this.f36076a.hashCode() * 31, 31, this.b)) * 31;
        String str = this.f36078d;
        return Boolean.hashCode(this.f36079e) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("SearchSubmitCommand(displayQuery=", this.f36076a, ", normalizedQuery=", this.b, ", source=");
        sbW.append(this.f36077c);
        sbW.append(", trackingId=");
        sbW.append(this.f36078d);
        sbW.append(", aiSearch=");
        return defpackage.w.q(sbW, this.f36079e, ")");
    }
}
