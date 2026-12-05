package in.swiggy.android.swiggylynx.ui.fragment;

/* JADX INFO: loaded from: classes7.dex */
public final class p extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f65983a;

    public p(r rVar) {
        this.f65983a = rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p) && this.f65983a.equals(((p) obj).f65983a);
    }

    public final int hashCode() {
        return this.f65983a.hashCode();
    }

    public final String toString() {
        return "Push(config=" + this.f65983a + ")";
    }
}
