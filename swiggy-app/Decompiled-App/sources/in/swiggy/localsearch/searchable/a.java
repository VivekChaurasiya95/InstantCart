package in.swiggy.localsearch.searchable;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends g {
    public final f b;

    public a(f fVar) {
        super(fVar.f85072a);
        this.b = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.b.equals(((a) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Exact(weights=" + this.b + ')';
    }
}
