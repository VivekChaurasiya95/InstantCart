package in.swiggy.android.feature.explicitSignals.viewmodels;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.menu.explicitsignals.d f48701a;

    public g(in.swiggy.android.tejas.feature.menu.explicitsignals.d dVar) {
        this.f48701a = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && this.f48701a.equals(((g) obj).f48701a);
    }

    public final int hashCode() {
        return this.f48701a.hashCode();
    }

    public final String toString() {
        return "Undo(postableMarkDislike=" + this.f48701a + ")";
    }
}
