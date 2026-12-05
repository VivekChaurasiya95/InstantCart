package in.swiggy.android.menucommons.datamodel;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.menupage.provider.a f56055a;

    public f(in.swiggy.android.menupage.provider.a aVar) {
        this.f56055a = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.f56055a == ((f) obj).f56055a;
    }

    public final int hashCode() {
        return this.f56055a.hashCode();
    }

    public final String toString() {
        return "GetSearchVisibility(getSearchVisibilityAction=" + this.f56055a + ")";
    }
}
