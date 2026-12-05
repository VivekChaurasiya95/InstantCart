package in.swiggy.android.compose.search.contract;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SearchAnalyticsScreen f36047a;
    public final String b;

    public c(SearchAnalyticsScreen searchAnalyticsScreen, String str) {
        searchAnalyticsScreen.getClass();
        str.getClass();
        this.f36047a = searchAnalyticsScreen;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f36047a == cVar.f36047a && Intrinsics.e(this.b, cVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f36047a.hashCode() * 31);
    }

    public final String toString() {
        return "QueryCleared(screen=" + this.f36047a + ", previousQuery=" + this.b + ")";
    }
}
