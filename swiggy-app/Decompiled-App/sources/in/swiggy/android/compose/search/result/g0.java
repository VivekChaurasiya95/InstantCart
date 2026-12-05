package in.swiggy.android.compose.search.result;

import in.swiggy.android.compose.screen.host.SearchResultDeeplinkData;
import in.swiggy.android.compose.screen.host.ih;
import in.swiggy.android.compose.search.core.SearchSubmitSource;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36864a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f36865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SearchSubmitSource f36866d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SearchResultDeeplinkData f36867e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f36868f;

    static {
        ih ihVar = SearchResultDeeplinkData.Companion;
    }

    public g0(String str, String str2, String str3, SearchSubmitSource searchSubmitSource, SearchResultDeeplinkData searchResultDeeplinkData, boolean z, int i2) {
        searchResultDeeplinkData = (i2 & 16) != 0 ? null : searchResultDeeplinkData;
        z = (i2 & 32) != 0 ? false : z;
        str.getClass();
        str2.getClass();
        searchSubmitSource.getClass();
        this.f36864a = str;
        this.b = str2;
        this.f36865c = str3;
        this.f36866d = searchSubmitSource;
        this.f36867e = searchResultDeeplinkData;
        this.f36868f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return Intrinsics.e(this.f36864a, g0Var.f36864a) && Intrinsics.e(this.b, g0Var.b) && Intrinsics.e(this.f36865c, g0Var.f36865c) && this.f36866d == g0Var.f36866d && Intrinsics.e(this.f36867e, g0Var.f36867e) && this.f36868f == g0Var.f36868f;
    }

    public final int hashCode() {
        int iB = defpackage.w.b(this.f36864a.hashCode() * 31, 31, this.b);
        String str = this.f36865c;
        int iHashCode = (this.f36866d.hashCode() + ((iB + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        SearchResultDeeplinkData searchResultDeeplinkData = this.f36867e;
        return Boolean.hashCode(this.f36868f) + ((iHashCode + (searchResultDeeplinkData != null ? searchResultDeeplinkData.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("SearchResultSubmission(displayQuery=", this.f36864a, ", normalizedQuery=", this.b, ", trackingId=");
        sbW.append(this.f36865c);
        sbW.append(", source=");
        sbW.append(this.f36866d);
        sbW.append(", deeplinkData=");
        sbW.append(this.f36867e);
        sbW.append(", aiSearch=");
        sbW.append(this.f36868f);
        sbW.append(")");
        return sbW.toString();
    }
}
