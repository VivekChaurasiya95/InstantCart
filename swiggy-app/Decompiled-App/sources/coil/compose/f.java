package coil.compose;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.graphics.painter.c f13088a;
    public final coil.request.s b;

    public f(androidx.compose.ui.graphics.painter.c cVar, coil.request.s sVar) {
        this.f13088a = cVar;
        this.b = sVar;
    }

    @Override // coil.compose.g
    public final androidx.compose.ui.graphics.painter.c a() {
        return this.f13088a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f13088a.equals(fVar.f13088a) && this.b.equals(fVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f13088a.hashCode() * 31);
    }

    public final String toString() {
        return "Success(painter=" + this.f13088a + ", result=" + this.b + ')';
    }
}
