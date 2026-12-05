package in.swiggy.android.widget.list.paging;

/* JADX INFO: loaded from: classes8.dex */
public final class w implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.g f74709a;

    public w(in.swiggy.android.tejas.g gVar) {
        this.f74709a = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w) && this.f74709a.equals(((w) obj).f74709a);
    }

    public final int hashCode() {
        return this.f74709a.hashCode();
    }

    public final String toString() {
        return "Error(failure=" + this.f74709a + ")";
    }
}
