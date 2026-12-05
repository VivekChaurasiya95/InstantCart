package in.swiggy.android.compose.search.contract;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class k implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SearchAnalyticsScreen f36071a;
    public final String b;

    public k(SearchAnalyticsScreen searchAnalyticsScreen, String str) {
        searchAnalyticsScreen.getClass();
        str.getClass();
        this.f36071a = searchAnalyticsScreen;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f36071a == kVar.f36071a && Intrinsics.e(this.b, kVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f36071a.hashCode() * 31);
    }

    public final String toString() {
        return "VoiceMicClicked(screen=" + this.f36071a + ", query=" + this.b + ")";
    }
}
