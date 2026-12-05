package in.swiggy.android.widget.list.paging;

/* JADX INFO: loaded from: classes8.dex */
public final class t implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.g f74704a;

    public t(in.swiggy.android.tejas.g gVar) {
        this.f74704a = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t) && this.f74704a.equals(((t) obj).f74704a);
    }

    public final int hashCode() {
        return this.f74704a.hashCode();
    }

    public final String toString() {
        return "Error(failure=" + this.f74704a + ")";
    }
}
