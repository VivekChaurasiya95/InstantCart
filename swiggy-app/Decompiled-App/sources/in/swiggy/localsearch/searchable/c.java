package in.swiggy.localsearch.searchable;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends g {
    public final f b;

    public c(f fVar) {
        super(fVar.b);
        this.b = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.b.equals(((c) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Prefix(weights=" + this.b + ')';
    }
}
