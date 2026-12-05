package in.swiggy.android.compose.search.contract;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SearchAnalyticsScreen f36048a;

    public d(SearchAnalyticsScreen searchAnalyticsScreen) {
        searchAnalyticsScreen.getClass();
        this.f36048a = searchAnalyticsScreen;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.f36048a == ((d) obj).f36048a;
    }

    public final int hashCode() {
        return this.f36048a.hashCode();
    }

    public final String toString() {
        return "QueryFieldClicked(screen=" + this.f36048a + ")";
    }
}
