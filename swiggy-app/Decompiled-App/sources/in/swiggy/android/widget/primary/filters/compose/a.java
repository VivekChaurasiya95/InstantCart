package in.swiggy.android.widget.primary.filters.compose;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f76282a;
    public final in.swiggy.android.widget.primary.filters.compose.kit.j b;

    public a(boolean z, in.swiggy.android.widget.primary.filters.compose.kit.j jVar) {
        this.f76282a = z;
        this.b = jVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f76282a == aVar.f76282a && this.b.equals(aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.f76282a) * 31);
    }

    public final String toString() {
        return "HorizontalScrollSnapshot(isScrollInProgress=" + this.f76282a + ", position=" + this.b + ")";
    }
}
