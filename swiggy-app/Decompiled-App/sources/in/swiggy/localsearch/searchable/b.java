package in.swiggy.localsearch.searchable;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends g {
    public final f b;

    public b(f fVar) {
        super(fVar.f85073c);
        this.b = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.b.equals(((b) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Fuzzy(weights=" + this.b + ')';
    }
}
