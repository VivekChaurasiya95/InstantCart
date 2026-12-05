package coil3.compose;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.graphics.painter.c f13478a;
    public final coil3.request.n b;

    public g(androidx.compose.ui.graphics.painter.c cVar, coil3.request.n nVar) {
        this.f13478a = cVar;
        this.b = nVar;
    }

    @Override // coil3.compose.h
    public final androidx.compose.ui.graphics.painter.c a() {
        return this.f13478a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f13478a.equals(gVar.f13478a) && this.b.equals(gVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f13478a.hashCode() * 31);
    }

    public final String toString() {
        return "Success(painter=" + this.f13478a + ", result=" + this.b + ")";
    }
}
