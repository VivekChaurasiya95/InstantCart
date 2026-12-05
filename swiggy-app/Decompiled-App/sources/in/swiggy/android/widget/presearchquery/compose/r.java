package in.swiggy.android.widget.presearchquery.compose;

/* JADX INFO: loaded from: classes8.dex */
public final class r implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76233a;

    public r(String str) {
        this.f76233a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r) && this.f76233a.equals(((r) obj).f76233a);
    }

    public final int hashCode() {
        return this.f76233a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("QueryTapped(itemId=", this.f76233a, ")");
    }
}
