package in.swiggy.android.compose.search.contract;

/* JADX INFO: loaded from: classes5.dex */
public final class l implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SearchAnalyticsScreen f36072a;

    public l(SearchAnalyticsScreen searchAnalyticsScreen) {
        searchAnalyticsScreen.getClass();
        this.f36072a = searchAnalyticsScreen;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && this.f36072a == ((l) obj).f36072a;
    }

    public final int hashCode() {
        return this.f36072a.hashCode();
    }

    public final String toString() {
        return "VoiceMicImpressed(screen=" + this.f36072a + ")";
    }
}
