package in.swiggy.android.commonapp.search.compose.result.overlays;

/* JADX INFO: loaded from: classes4.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.model.b f31664a;

    public p(in.swiggy.android.tejas.feature.home.model.b bVar) {
        this.f31664a = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p) && this.f31664a.equals(((p) obj).f31664a);
    }

    public final int hashCode() {
        return this.f31664a.hashCode();
    }

    public final String toString() {
        return "TejasSearchBackToTopConfig(config=" + this.f31664a + ")";
    }
}
