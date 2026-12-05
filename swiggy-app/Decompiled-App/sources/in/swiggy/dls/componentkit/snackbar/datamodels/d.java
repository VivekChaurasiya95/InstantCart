package in.swiggy.dls.componentkit.snackbar.datamodels;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f82054a;
    public final c b;

    public d(b bVar, c cVar) {
        this.f82054a = bVar;
        this.b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f82054a.equals(dVar.f82054a) && this.b.equals(dVar.b);
    }

    public final int hashCode() {
        return Integer.hashCode(this.b.f82053a) + (this.f82054a.hashCode() * 31);
    }

    public final String toString() {
        return "ModifiedElement(ctaData=" + this.f82054a + ", modifiedData=" + this.b + ")";
    }
}
