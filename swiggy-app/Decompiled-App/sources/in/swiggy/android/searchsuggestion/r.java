package in.swiggy.android.searchsuggestion;

/* JADX INFO: loaded from: classes7.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f64212a;

    public r(String str) {
        this.f64212a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r) && this.f64212a.equals(((r) obj).f64212a);
    }

    public final int hashCode() {
        return this.f64212a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("SecondaryHighlight(text=", this.f64212a, ")");
    }
}
