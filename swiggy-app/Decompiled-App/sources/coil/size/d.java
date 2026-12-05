package coil.size;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements g {
    public final f b;

    public d(f fVar) {
        this.b = fVar;
    }

    @Override // coil.size.g
    public final Object a(kotlin.coroutines.d dVar) {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            return this.b.equals(((d) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
