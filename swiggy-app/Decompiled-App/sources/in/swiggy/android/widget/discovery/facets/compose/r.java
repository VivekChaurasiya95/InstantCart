package in.swiggy.android.widget.discovery.facets.compose;

/* JADX INFO: loaded from: classes8.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f70723a;
    public final in.swiggy.android.widget.discovery.facets.compose.kit.i b;

    public r(boolean z, in.swiggy.android.widget.discovery.facets.compose.kit.i iVar) {
        this.f70723a = z;
        this.b = iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f70723a == rVar.f70723a && this.b.equals(rVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.f70723a) * 31);
    }

    public final String toString() {
        return "HorizontalScrollSnapshot(isScrollInProgress=" + this.f70723a + ", position=" + this.b + ")";
    }
}
