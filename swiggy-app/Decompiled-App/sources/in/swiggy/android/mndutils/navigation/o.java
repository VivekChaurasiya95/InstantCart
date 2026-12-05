package in.swiggy.android.mndutils.navigation;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57343a;

    public o(String str) {
        this.f57343a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o) && this.f57343a.equals(((o) obj).f57343a);
    }

    public final int hashCode() {
        return this.f57343a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("ClearRecentSearches(businessLineId=", this.f57343a, ")");
    }
}
